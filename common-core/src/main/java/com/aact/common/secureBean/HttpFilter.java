package com.aact.common.secureBean;

import com.aact.common.ClsUserInfo;
import com.aact.common.UserContext;
import com.aact.common.Util;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.core.env.Environment;
import org.springframework.dao.DataAccessException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
@RequiredArgsConstructor
public class HttpFilter extends OncePerRequestFilter {
    private final Environment env;
    private final StringRedisTemplate stringRedisTemplate;
    private final ObjectMapper objectMapper;

    // 값 비교, TTL 확인 및 연장을 원자적으로 실행한다.
    private static final DefaultRedisScript<Long> VERIFY_AND_REFRESH = new DefaultRedisScript<>("""
            local sid = redis.call('GET', KEYS[1])
            if sid ~= ARGV[1] then return 0 end
            if redis.call('TTL', KEYS[1]) < 0 then return 0 end
            return redis.call('EXPIRE', KEYS[1], tonumber(ARGV[2]))
            """, Long.class);

    public boolean isPublicRequest(HttpServletRequest req) {
        return isCsrfRequest(req) || matchesProperty("cli.valid.url", path(req));
    }

    private boolean isCsrfRequest(HttpServletRequest req) {
        return "GET".equals(req.getMethod()) && "/csrf".equals(path(req));
    }

    private String path(HttpServletRequest req) {
        return req.getRequestURI().substring(req.getContextPath().length());
    }

    private boolean matchesProperty(String key, String value) {
        if (value == null) return false;
        return Arrays.stream(env.getProperty(key, "").split(";"))
                .map(String::trim).filter(s -> !s.isEmpty()).anyMatch(value::equals);
    }
    private boolean isInternalRequest(HttpServletRequest req) {
        // IP만으로 모든 API를 허용하지 않는다. 내부 전용 경로도 일치해야 한다.
        return matchesProperty("cli.valid.ip", req.getRemoteAddr())
                && matchesProperty("cli.internal.url", path(req));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {
        try {
            if ("OPTIONS".equals(req.getMethod())) {
                chain.doFilter(req, res);
                return;
            }

            if (isCsrfRequest(req)) {
                CsrfToken token = (CsrfToken) req.getAttribute(CsrfToken.class.getName());
                if (token == null) {
                    writeError(res, 500, "CSRF 토큰을 발급할 수 없습니다.");
                    return;
                }
                res.setContentType("application/json;charset=UTF-8");
                res.setHeader("Cache-Control", "no-store");
                objectMapper.writeValue(res.getOutputStream(), Map.of(
                        "headerName", token.getHeaderName(), "token", token.getToken()));
                return;
            }

            if (isPublicRequest(req)) {
                // 기존 공개 API의 UserContext 호환성 유지. Spring 인증은 부여하지 않는다.
                UserContext.set(daemonProfile());
                chain.doFilter(req, res);
                return;
            }

            if (isInternalRequest(req)) {
                UserContext.set(daemonProfile());
                authenticate("DAEMON");
                chain.doFilter(req, res);
                return;
            }

            if (!verifySession(req, res)) return;
            chain.doFilter(req, res);
        } finally {
            UserContext.clear();
            SecurityContextHolder.clearContext();
        }
    }

    private boolean verifySession(HttpServletRequest req, HttpServletResponse res) throws IOException {
        HttpSession session = req.getSession(false);
        if (session == null) {
            log.debug("인증 없는 요청: {} {}", req.getMethod(), path(req));
            writeError(res, 401, "재 로그인 필요");
            return false;
        }
        String sid = session.getId();
        Object profile = session.getAttribute("USER_PROFILE");
        try {
            if (stringRedisTemplate.opsForValue().get("sess:kill-reason:" + sid) != null) {
                invalidate(session);
                writeError(res, 401, "로그인 한 유저가 있습니다.");
                return false;
            }
            if (!(profile instanceof ClsUserInfo dto) || dto.getUserSid() == null) {
                writeError(res, 401, "유저 정보 필요");
                return false;
            }
            String pgmId = req.getHeader("PGMID");
            if (pgmId == null || pgmId.isBlank()) {
                writeError(res, 400, "프로그램 ID 필요");
                return false;
            }
            String userKey = "sess:user:" + dto.getUserSid();
            int timeout = session.getMaxInactiveInterval();
            Long verified = timeout > 0 ? stringRedisTemplate.execute(VERIFY_AND_REFRESH,
                    List.of(userKey), sid, Integer.toString(timeout)) : 0L;
            if (!Long.valueOf(1).equals(verified)) {
                invalidate(session);
                writeError(res, 401, "재 로그인 필요");
                return false;
            }
            // 요청별 정보는 세션에 저장된 원본 DTO가 아니라 복사본에 기록한다.
            ClsUserInfo info = ClsUserInfo.builder().build();
            BeanUtils.copyProperties(dto, info);
            info.setSesId(Util.getCookie(req.getCookies()));
            info.setPgmId(pgmId);
            info.setMenuMode(req.getHeader("MENU-MODE"));
            info.setUserIpAddress(info.getUserTerminalCodeWork() + ":" + req.getRemoteAddr());
            UserContext.set(info);
            authenticate(dto.getUserSid().toString());
            return true;
        } catch (DataAccessException ex) {
            log.error("Redis 인증 확인 실패", ex);
            writeError(res, 503, "인증 서버 연결 실패");
            return false;
        }
    }

    private void authenticate(String principal) {
        SecurityContext context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(new UsernamePasswordAuthenticationToken(principal, null, List.of()));
        SecurityContextHolder.setContext(context);
    }

    private ClsUserInfo daemonProfile() {
        return ClsUserInfo.builder().pgmId("PGMID").userId("DAEMON")
                .userIpAddress("DAEMON").userLang("KOR").build();
    }

    private void invalidate(HttpSession session) {
        try { session.invalidate(); } catch (IllegalStateException ignored) { }
    }

    static void writeError(HttpServletResponse res, int status, String message) throws IOException {
        res.setStatus(status);
        res.setContentType("text/plain;charset=UTF-8");
        res.getWriter().write(message);
    }

}
