package com.aact.authservice.service;

import com.aact.common.*;
import com.aact.common.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
@Slf4j
public class RetiredUserCleanupService extends ServiceBase {

    private static final ZoneId KOREA = ZoneId.of("Asia/Seoul");
    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd");

    public ResponseDTO<?> deactivateRetiredUsers() {
        // 예: 2026-10-10 실행 시 20261001
        String cutoffDate = LocalDate.now(KOREA)
                .withDayOfMonth(1)
                .format(DATE_FORMAT);

        UserRepo repo = new UserRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.setUserM010_023(
                    cutoffDate,
                    "KOR",
                    Util.getGUID(),
                    "SYSTEM_SCHEDULER",
                    "127.0.0.1",
                    "RETIRE_USER_SCHEDULE"
            );

            log.info(
                    "퇴사 사용자 자동 비활성화 실행 완료. 기준일: {}",
                    cutoffDate
            );

            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("deactivateRetiredUsers", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }
}