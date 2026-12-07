package com.aact.infraservice.service;

import com.aact.common.*;
import com.aact.infraservice.dto.ApprDTO;
import com.aact.common.repo.ApprRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;


@Slf4j
@Service
@RequiredArgsConstructor
public class ApprService extends ServiceBase {

    public ResponseDTO<?> getApprM010_001(ApprDTO apprDTO) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();
        DbDto dbRet = repo.getApprM010_001(apprDTO.getTitle(), apprDTO.getReqDeptCode(), apprDTO.getStatusSid(),
                info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
        if(dbRet.getErrFlag().equals("Y")){
            throw new BizException("getApprM010_001", dbRet.getErrMsg());
        }

        return ResponseDTO.setSuc(dbRet);
    }

    public ResponseDTO<?> getApprM010_002(BigDecimal apprId) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();
        DbDto dbRet = repo.getApprM010_002(apprId, info.getUserLang(), Util.getGUID(),
                info.getUserId(), info.getUserIpAddress(), info.getPgmId());
        if(dbRet.getErrFlag().equals("Y")){
            throw new BizException("getApprM010_002", dbRet.getErrMsg());
        }

        return ResponseDTO.setSuc(dbRet);
    }

    public ResponseDTO<?> getApprM010_003(BigDecimal apprId) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();
        DbDto dbRet = repo.getApprM010_003(apprId, info.getUserLang(), Util.getGUID(),
                info.getUserId(), info.getUserIpAddress(), info.getPgmId());
        if(dbRet.getErrFlag().equals("Y")){
            throw new BizException("getApprM010_003", dbRet.getErrMsg());
        }

        return ResponseDTO.setSuc(dbRet);
    }

    public ResponseDTO<?> getApprM010_004(ApprDTO apprDTO) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();
        DbDto dbRet = repo.getApprM010_004(apprDTO.getFromDate(), apprDTO.getToDate(), apprDTO.getTitle(), apprDTO.getReqDeptCode(),
                apprDTO.getStatusSid(), info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
        if(dbRet.getErrFlag().equals("Y")){
            throw new BizException("getApprM010_004", dbRet.getErrMsg());
        }

        return ResponseDTO.setSuc(dbRet);
    }

    public ResponseDTO<?> getApprM010_005(ApprDTO apprDTO) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();
        DbDto dbRet = repo.getApprM010_005(apprDTO.getFromDate(), apprDTO.getToDate(), apprDTO.getTitle(), apprDTO.getReqDeptCode(),
                apprDTO.getStatusSid(), info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
        if(dbRet.getErrFlag().equals("Y")){
            throw new BizException("getApprM010_005", dbRet.getErrMsg());
        }

        return ResponseDTO.setSuc(dbRet);
    }

    public ResponseDTO<?> getApprM010_006(String deptCode) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();
        DbDto dbRet = repo.getApprM010_006(deptCode, info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
        if(dbRet.getErrFlag().equals("Y")){
            throw new BizException("getApprM010_006", dbRet.getErrMsg());
        }

        return ResponseDTO.setSuc(dbRet);
    }

    public ResponseDTO<?> getApprM010_007() {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();
        DbDto dbRet = repo.getApprM010_007(info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
        if(dbRet.getErrFlag().equals("Y")){
            throw new BizException("getApprM010_007", dbRet.getErrMsg());
        }

        return ResponseDTO.setSuc(dbRet);
    }

    public ResponseDTO<?> setApprM010_010(ApprDTO apprDTO) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();

        return execute(repo, () -> {
            String refDeptCodes = apprDTO.getRefDeptCodes() == null ? "" : String.join(",", apprDTO.getRefDeptCodes());
            DbDto dbRet = repo.setApprM010_010(apprDTO.getApprId(), apprDTO.getTitle(), apprDTO.getReqDeptCode(),
                    refDeptCodes, apprDTO.getStatusSid(), apprDTO.getStatusReason(), apprDTO.getCurrentApprSid(), apprDTO.getDrafterSid(),
                    apprDTO.getDraftTime(), apprDTO.getStatusChangeTime(), apprDTO.getRejectReason(), apprDTO.getRejectBySid(), info.getUserLang(),
                    Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setApprM010_010", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    public ResponseDTO<?> setApprM010_020(BigDecimal apprId) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.setApprM010_020(apprId, info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setApprM010_020", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }

    public ResponseDTO<?> setApprM010_021(BigDecimal apprId, String deptCode) {
        ClsUserInfo info = UserContext.get();
        ApprRepo repo = new ApprRepo();

        return execute(repo, () -> {
            DbDto dbRet = repo.setApprM010_021(apprId, deptCode, info.getUserLang(), Util.getGUID(), info.getUserId(), info.getUserIpAddress(), info.getPgmId());
            if(dbRet.getErrFlag().equals("Y")){
                throw new BizException("setApprM010_021", dbRet.getErrMsg());
            }

            return ResponseDTO.setSuc(dbRet);
        });
    }
}