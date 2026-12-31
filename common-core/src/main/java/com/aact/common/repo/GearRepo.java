package com.aact.common.repo;

import com.aact.common.BizBase;
import com.aact.common.DbDto;
import com.aact.common.DbTypeDTO;
import com.aact.common.DbTypeDTO.*;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class GearRepo extends BizBase {

    public GearRepo(){
        connect();
    }
    public DbDto getGearApplyL010_001(String issueBaseYear, String issueSeasonCode, String applyStatus, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_BASE_YEAR", issueBaseYear));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_SEASON_CODE", issueSeasonCode));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_APPLY_STATUS", applyStatus));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_DETAIL_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_DEPT_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_TYPE_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_L010.PHM_GEAR_APPLY_L010_001", input);
    }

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
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_TAB_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_001", input);
    }

    public DbDto getGearApplyM010_002(String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_002", input);
    }

    public DbDto getGearApplyM010_003(BigDecimal gearApplySid, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.DECIMAL, Inout.IN, "I_GEAR_APPLY_SID", gearApplySid));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_003", input);
    }

    public DbDto getGearApplyM010_004(String issueSeasonCode, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_SEASON_CODE", issueSeasonCode));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_REASON_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_004", input);
    }

    public DbDto getGearApplyM010_005(String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_005", input);
    }

    public DbDto getGearApplyM010_006(String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_006", input);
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

    public DbDto setGearApplyM010_013(String deptCode, String issueBaseYear, String issueSeasonCode, String targetUserId, String itemList,
                                      String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_DEPT_CODE", deptCode));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_BASE_YEAR", issueBaseYear));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ISSUE_SEASON_CODE", issueSeasonCode));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_TARGET_USER_ID", targetUserId));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ITEM_LIST", itemList));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_013", input);
    }

    public DbDto setGearApplyM010_014(BigDecimal gearApplySid, String itemList,
                                      String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.DECIMAL, Inout.IN, "I_GEAR_APPLY_SID", gearApplySid));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_ITEM_LIST", itemList));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCommonOut(input);
        return callProc("USR_GEAR_APPLY_M010.PHM_GEAR_APPLY_M010_014", input);
    }

    public DbDto getGearDeductM010_001(String targetUserId, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_TARGET_USER_ID", targetUserId));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_INFO_CURSOR", ""));
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_DEDUCT_M010.PHM_GEAR_DEDUCT_M010_001", input);
    }

    public DbDto getGearDeductM010_002(String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.CURSOR, Inout.OUT, "O_RESULT_CURSOR", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_DEDUCT_M010.PHM_GEAR_DEDUCT_M010_002", input);
    }

    public DbDto setGearDeductM010_010(String targetUserId, String visitDate, String visitTime, String returnList,
                                       String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_TARGET_USER_ID", targetUserId));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_VISIT_DATE", visitDate));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_VISIT_TIME", visitTime));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_RETURN_LIST", returnList));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.OUT, "O_GEAR_APPLY_SID", ""));
        addCommonOut(input);
        return callProc("USR_GEAR_DEDUCT_M010.PHM_GEAR_DEDUCT_M010_010", input);
    }

    public DbDto setGearDeductM010_012(BigDecimal gearApplySid, String reason, String langCode, String guid, String userId, String ipAddr, String pgmId) {
        List<DbTypeDTO> input = new ArrayList<DbTypeDTO>();
        input.add(new DbTypeDTO(Type.DECIMAL, Inout.IN, "I_GEAR_APPLY_SID", gearApplySid));
        input.add(new DbTypeDTO(Type.VARCHAR, Inout.IN, "I_REASON", reason));
        addCommonIn(input, langCode, guid, userId, ipAddr, pgmId);
        addCommonOut(input);
        return callProc("USR_GEAR_DEDUCT_M010.PHM_GEAR_DEDUCT_M010_012", input);
    }
}