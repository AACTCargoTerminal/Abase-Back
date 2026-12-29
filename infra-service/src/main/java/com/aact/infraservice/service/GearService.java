package com.aact.infraservice.service;

import com.aact.common.ResponseDTO;
import com.aact.infraservice.dto.GearDTO;

import java.math.BigDecimal;

public interface GearService {

    /**
     * 내 피복 신청 목록 조회 (0 신청 + 가능 여부 · 지급일 / 1 품목 / 2 정기 일괄 부서 / 3 신청 유형 탭)
     * @param issueBaseYear 지급 기준연도 YYYY
     * @param issueSeasonCode 공통코드 GRSEA 회차
     * @param applyStatus 신청 상태 (APPLY, PARTIAL, ISSUED, CANCEL)
     * @return
     */
    ResponseDTO<?> getGearApplyL010_001(String issueBaseYear, String issueSeasonCode, String applyStatus);

    /**
     * 정기 일괄 신청 엑셀 양식 추출 (팀장 · 부팀장 · 담당자, POSTN VALUE5_CHAR Y)
     * @param deptCode 공통코드 HRPAT 부서코드
     * @return
     */
    ResponseDTO<?> getGearApplyL010_002(String deptCode);

    /**
     * 신청 가능 품목 조회 (지급기준 GRINI / GRREG)
     * @param applyType 신청 유형 (INITIAL, REGULAR, REPLACE)
     * @param issueSeasonCode 공통코드 GRSEA 회차
     * @return
     */
    ResponseDTO<?> getGearApplyM010_001(String applyType, String issueSeasonCode);

    /**
     * 내 사이즈 조회 (지난 신청 사이즈)
     * @return
     */
    ResponseDTO<?> getGearApplyM010_002();

    /**
     * 신청 상세 조회 (품목 · 사이즈 · 수량)
     * @param gearApplySid 신청 키값
     * @return
     */
    ResponseDTO<?> getGearApplyM010_003(BigDecimal gearApplySid);

    /**
     * 신청 가능 유형 조회 (0 신규 · 정기 / 교체 가능 여부 · 서명 · 동의서 / 1 교체 사유 목록)
     * @param issueSeasonCode 공통코드 GRSEA 회차
     * @return
     */
    ResponseDTO<?> getGearApplyM010_004(String issueSeasonCode);

    /**
     * 방문 예약 가능 일시 조회 (날짜 · 시간 · 표시 이름 · 변경 여유 시간)
     * @return
     */
    ResponseDTO<?> getGearApplyM010_005();

    /**
     * 품목별 고를 수 있는 사이즈 조회
     * @return
     */
    ResponseDTO<?> getGearApplyM010_006();

    /**
     * 피복 신청 저장 (OUT 신청 키값 돌려줌)
     * @param dto 신청 정보 객체
     * @return
     */
    ResponseDTO<?> setGearApplyM010_010(GearDTO.ApplySaveDTO dto);

    /**
     * 수령 방문 예약 저장
     * @param dto 방문일 YYYYMMDD, 방문시간 HHMM 객체
     * @return
     */
    ResponseDTO<?> setGearApplyM010_011(GearDTO.PickupSaveDTO dto);

    /**
     * 신청 취소 (APPLY 상태만)
     * @param gearApplySid 신청 키값
     * @return
     */
    ResponseDTO<?> setGearApplyM010_012(BigDecimal gearApplySid);

    /**
     * 정기 일괄 신청 엑셀 업로드 (한 줄이라도 오류면 전체 롤백)
     * @param dto 엑셀 base64 객체
     * @return
     */
    ResponseDTO<?> setGearApplyM010_013(GearDTO.RegularUploadDTO dto);

    /**
     * 신청 사이즈 변경 (본인, 지급 전, 정기는 마감일까지 · 신규 · 교체는 방문 예약 시각 전까지)
     * @param dto 신청 키값 + 품목 · 사이즈 목록 객체
     * @return
     */
    ResponseDTO<?> setGearApplyM010_014(GearDTO.SizeChangeDTO dto);
}