package com.aact.common.secureBean;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JdkSerializationRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.context.NullSecurityContextRepository;
import org.springframework.security.web.csrf.CsrfException;
import org.springframework.security.web.csrf.CsrfTokenRepository;
import org.springframework.security.web.csrf.HttpSessionCsrfTokenRepository;
import org.springframework.session.data.redis.config.annotation.web.http.EnableRedisHttpSession;
import org.springframework.session.web.http.CookieSerializer;
import org.springframework.session.web.http.DefaultCookieSerializer;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.List;

@Slf4j
@Configuration
@RequiredArgsConstructor
@EnableRedisHttpSession
public class Beans {
    private final Environment env;

    @Bean
    public SecurityFilterChain security(
            HttpSecurity http,
            HttpFilter httpFilter,
            CsrfTokenRepository csrfTokenRepository
    ) throws Exception {

        http
                .csrf(csrf -> csrf
                        .csrfTokenRepository(csrfTokenRepository))

                // 세션 인증 전략을 직접 관리
                .sessionManagement(sm -> sm
                        .requireExplicitAuthenticationStrategy(true))

                // SecurityContext를 세션에 저장하지 않음
                .securityContext(sc -> sc
                        .securityContextRepository(
                                new NullSecurityContextRepository()))

                .cors(cors -> cors
                        .configurationSource(corsConfigurationSource()))

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers(httpFilter::isPublicRequest).permitAll()
                        .anyRequest().authenticated())

                .exceptionHandling(ex -> ex
                        .authenticationEntryPoint((req, res, e) ->
                                HttpFilter.writeError(
                                        res, 401, "재 로그인 필요"))

                        .accessDeniedHandler((req, res, e) -> {
                            if (e instanceof CsrfException) {
                                HttpFilter.writeError(
                                        res, 403, "CSRF_INVALID");
                            } else {
                                HttpFilter.writeError(
                                        res, 403, "ACCESS_DENIED");
                            }
                        }))

                .requestCache(cache -> cache.disable())
                .formLogin(f -> f.disable())
                .httpBasic(b -> b.disable())
                .logout(l -> l.disable())

                .addFilterBefore(
                        httpFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    @Bean
    public FilterRegistrationBean<HttpFilter> httpFilterRegistration(HttpFilter filter) {
        FilterRegistrationBean<HttpFilter> registration = new FilterRegistrationBean<>(filter);
        registration.setEnabled(false);
        return registration;
    }

    @Bean
    public CookieSerializer cookieSerializer() {
        String domain = env.getProperty("session.cookie.domain");
        DefaultCookieSerializer s = new DefaultCookieSerializer();
        s.setCookieName("WMSSESSION");
        s.setUseHttpOnlyCookie(true);
        log.info("session.cookie.domain = [{}]", domain);
        if(domain != null && !domain.isBlank()) {
            s.setUseSecureCookie(true);
            s.setDomainName(domain);
        }else{
            s.setUseSecureCookie(false);
        }

        s.setSameSite("Lax");
        s.setUseBase64Encoding(true);

        s.setCookiePath("/");
        return s;
    }
    @Bean
    public CsrfTokenRepository csrfTokenRepository() {
        HttpSessionCsrfTokenRepository repository =
                new HttpSessionCsrfTokenRepository();

        repository.setHeaderName("X-CSRF-TOKEN");
        repository.setSessionAttributeName("CSRF_TOKEN");

        return repository;
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        String url = env.getProperty("cli.cors.url");
        if(url==null||url.isEmpty()){
            log.error("corsConfigurationSource : {}","CORS origin 설정이 없습니다.");
            throw new IllegalStateException("CORS origin 설정이 없습니다.");
        }
        List<String> pattern = Arrays.stream(url.split(";"))
                .map(String::trim)           // 공백 제거
                .filter(s -> !s.isEmpty())   // 빈값 제거
                .toList();
        if (pattern.isEmpty()) {
            log.error("corsConfigurationSource : {}","유효한 CORS origin이 없습니다.");
            throw new IllegalStateException("유효한 CORS origin이 없습니다.");
        }
        CorsConfiguration config = new CorsConfiguration();

        // ★ 반드시 "정확한" 오리진을 지정 (와일드카드 * 금지)
        config.setAllowedOriginPatterns(pattern);

        // 사용할 메서드/헤더 지정
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(
                List.of(
                        "Content-Type",
                        "Authorization",
                        "X-Requested-With",
                        "Accept",
                        "PGMID",
                        "MENU-MODE",
                        "X-CSRF-TOKEN"
                )
        );

        // ★ credentials 허용 (Set-Cookie, 쿠키 전송)
        config.setAllowCredentials(true);
        // 프리플라이트 캐시 시간
        config.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public RedisTemplate<String, Object> redisTemplate(
            RedisConnectionFactory connectionFactory
    ) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);

        template.setKeySerializer(new StringRedisSerializer());
        template.setHashKeySerializer(new StringRedisSerializer());

        // Spring Session에 저장된 객체를 그대로 읽으려면 우선 JDK serializer가 안전함
        template.setValueSerializer(new JdkSerializationRedisSerializer());
        template.setHashValueSerializer(new JdkSerializationRedisSerializer());

        template.afterPropertiesSet();
        return template;
    }

}
