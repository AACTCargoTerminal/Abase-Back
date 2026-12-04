package com.aact.infraservice.repo;

import com.aact.common.BizBase;
import com.aact.common.DbDto;
import com.aact.common.DbTypeDTO;
import com.aact.common.DbTypeDTO.*;
import com.aact.common.SourcName;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Repository
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class GearRepo extends BizBase {
    @SuppressWarnings("SpringJavaInjectionPointsAutowiringInspection")
    public GearRepo(Map<SourcName, DataSource> multiDataSource, String mainSelect){
        super(multiDataSource, mainSelect);
        connect();
    }

    // 공통 입력 (I_LANGUAGE_CODE ~ I_REQUEST_PROGRAM_ID)
    private void addCommonIn(List<DbTypeDTO> input, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_LANGUAGE_CODE", langCode));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_PROGRESS_GUID", guid));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_REQUEST_USER_ID", userId));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_REQUEST_IP_ADDRESS", ipAddr));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_REQUEST_PROGRAM_ID", pgmId));
    }

    // 공통 출력 (O_ERROR_FLAG / O_RETURN_CODE / O_RETURN_MESSAGE)
    private void addCommonOut(List<DbTypeDTO> input) {
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.OUT, "O_ERROR_FLAG", ""));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.OUT, "O_RETURN_CODE", ""));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.OUT, "O_RETURN_MESSAGE", ""));
    }

    // 조회용 출력 (O_RESULT_CURSOR + 공통 출력)
    private void addCursorOut(List<DbTypeDTO> input) {
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        addCommonOut(input);
    }

    public DbDto getGearApplyL010_001(String issueBaseYear, String issueSeasonCode, String applyStatus, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_BASE_YEAR", issueBaseYear));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_SEASON_CODE", issueSeasonCode));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_APPLY_STATUS", applyStatus));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCursorOut(input);
        return callProc("USR_GEAR_APPLY_L010.PHM_GEAR_APPLY_L010_001", input);
    }

    // 정기 일괄 신청 양식 : 커서 4개 → getResult() 0 사람 × 품목 / 1 품목 / 2 사이즈 / 3 이미 신청한 사람
    public DbDto getGearApplyL010_002(String deptCode, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_DEPT_CODE", deptCode));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_ITEM_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_SIZE_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_APPLIED_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_L010.PHM_GEAR_APPLY_L010_002", input);
    }

    public DbDto getGearApplyM010_001(String applyType, String issueSeasonCode, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_APPLY_TYPE", applyType));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_SEASON_CODE", issueSeasonCode));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCursorOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_001", input);
    }

    public DbDto getGearApplyM010_002(String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCursorOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_002", input);
    }

    public DbDto getGearApplyM010_003(BigDecimal gearApplySid, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.DECIMAL, Inout.IN, "I_GEAR_APPLY_SID", gearApplySid));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCursorOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_003", input);
    }

    public DbDto getGearApplyM010_004(String issueSeasonCode, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_SEASON_CODE", issueSeasonCode));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCursorOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_004", input);
    }

    public DbDto setGearApplyM010_010(String applyType, String issueSeasonCode, String replaceReason, String itemList,
                                      String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_APPLY_TYPE", applyType));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_SEASON_CODE", issueSeasonCode));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_REPLACE_REASON", replaceReason));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ITEM_LIST", itemList));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.OUT, "O_GEAR_APPLY_SID", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_010", input);
    }

    // 정기 일괄 신청 한 사람 (itemList = '품목:사이즈이름,...')
    public DbDto setGearApplyM010_013(String deptCode, String targetUserId, String itemList,
                                      String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_DEPT_CODE", deptCode));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_TARGET_USER_ID", targetUserId));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ITEM_LIST", itemList));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_013", input);
    }

    // 신청 사이즈 변경 (itemList = '품목:사이즈코드,...')
    public DbDto setGearApplyM010_014(BigDecimal gearApplySid, String itemList,
                                      String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.DECIMAL, Inout.IN, "I_GEAR_APPLY_SID", gearApplySid));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ITEM_LIST", itemList));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_014", input);
    }

    // 방문 예약
    public DbDto setGearApplyM010_011(BigDecimal gearApplySid, String visitDate, String visitTime, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.DECIMAL, Inout.IN, "I_GEAR_APPLY_SID", gearApplySid));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_VISIT_DATE", visitDate));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_VISIT_TIME", visitTime));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_011", input);
    }

    public DbDto setGearApplyM010_012(BigDecimal gearApplySid, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.DECIMAL, Inout.IN, "I_GEAR_APPLY_SID", gearApplySid));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_012", input);
    }
}