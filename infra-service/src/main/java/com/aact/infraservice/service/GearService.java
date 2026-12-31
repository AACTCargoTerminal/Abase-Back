package com.aact.infraservice.service;

import com.aact.common.ResponseDTO;
import com.aact.infraservice.dto.GearDTO;

import java.math.BigDecimal;

public interface GearService {

    /**
     * 내 피복 신청 목록 조회 (0 신청 / 1 품목 / 2 정기 일괄 부서 / 3 신청 유형)
     * @param issueBaseYear 지급 기준연도 YYYY
     * @param issueSeasonCode 공통코드 GRSEA 회차
     * @param applyStatus 신청 상태
     * @return
     */
    ResponseDTO<?> getGearApplyL010_001(String issueBaseYear, String issueSeasonCode, String applyStatus);

    /**
     * 정기 일괄 신청 양식 조회 (0 사람 / 1 품목 / 2 사이즈 / 3 이미 신청)
     * @param deptCode 공통코드 HRPAT 부서
     * @return
     */
    ResponseDTO<?> getGearApplyL010_002(String deptCode);

    /**
     * 피복 신청 가능 정보 조회 (0 품목 / 1 회차 탭)
     * @param applyType 신청 유형 (INITIAL, REGULAR, REPLACE)
     * @param issueSeasonCode 공통코드 GRSEA 회차
     * @return
     */
    ResponseDTO<?> getGearApplyM010_001(String applyType, String issueSeasonCode);

    /**
     * 내 피복 사이즈 조회
     * @return
     */
    ResponseDTO<?> getGearApplyM010_002();

    /**
     * 피복 신청 상세 조회
     * @param gearApplySid 신청 키값
     * @return
     */
    ResponseDTO<?> getGearApplyM010_003(BigDecimal gearApplySid);

    /**
     * 피복 신청 가능 유형 조회 (0 유형 / 1 교체 사유)
     * @param issueSeasonCode 공통코드 GRSEA 회차
     * @return
     */
    ResponseDTO<?> getGearApplyM010_004(String issueSeasonCode);

    /**
     * 방문 예약 가능 일시 조회
     * @return
     */
    ResponseDTO<?> getGearApplyM010_005();

    /**
     * 품목별 사이즈 조회
     * @return
     */
    ResponseDTO<?> getGearApplyM010_006();

    /**
     * 피복 신청 저장
     * @param dto 신청 유형, 회차, 교체 사유, 품목 목록
     * @return
     */
    ResponseDTO<?> setGearApplyM010_010(GearDTO.ApplySaveDTO dto);

    /**
     * 피복 방문 예약 저장 (수령 · 반납)
     * @param dto 신청 키값, 방문일 YYYYMMDD, 방문시간 HH24MI
     * @return
     */
    ResponseDTO<?> setGearApplyM010_011(GearDTO.PickupSaveDTO dto);

    /**
     * 피복 신청 취소 (정기 제외)
     * @param gearApplySid 신청 키값
     * @return
     */
    ResponseDTO<?> setGearApplyM010_012(BigDecimal gearApplySid);

    /**
     * 정기 일괄 신청 저장 (한 줄이라도 오류면 전체 취소)
     * @param dto 양식 엑셀 base64
     * @return
     */
    ResponseDTO<?> setGearApplyM010_013(GearDTO.RegularUploadDTO dto);

    /**
     * 피복 신청 사이즈 변경
     * @param dto 신청 키값, 품목 · 사이즈 목록
     * @return
     */
    ResponseDTO<?> setGearApplyM010_014(GearDTO.SizeChangeDTO dto);

    /**
     * 피복 반납 예약 전 정보 조회 (0 반납자 / 1 받은 품목)
     * @param targetUserId 반납자 사번 (없으면 본인)
     * @return
     */
    ResponseDTO<?> getGearDeductM010_001(String targetUserId);

    /**
     * 우리 부서 반납 대상자 조회
     * @return
     */
    ResponseDTO<?> getGearDeductM010_002();

    /**
     * 피복 반납 예약 저장 (본인 · 같은 부서 대신)
     * @param dto 반납자 사번, 방문일 YYYYMMDD, 방문시간 HH24MI, 품목 목록
     * @return
     */
    ResponseDTO<?> setGearDeductM010_010(GearDTO.ReturnSaveDTO dto);

    /**
     * 피복 반납 예약 취소
     * @param dto 신청 키값, 취소 사유
     * @return
     */
    ResponseDTO<?> setGearDeductM010_012(GearDTO.ReturnCancelDTO dto);
}