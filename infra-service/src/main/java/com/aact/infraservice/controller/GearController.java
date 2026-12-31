package com.aact.infraservice.controller;

import com.aact.common.ResponseDTO;
import com.aact.infraservice.dto.GearDTO;
import com.aact.infraservice.service.GearService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("gear")
@RequiredArgsConstructor
public class GearController {

    private final GearService gearService;

    // APPLY 피복 신청 (사용자)

    // 내 신청 목록
    @GetMapping("/getGearApplyL010_001")
    public ResponseDTO<?> getGearApplyL010_001(@RequestParam(required = false) String issueBaseYear,
                                               @RequestParam(required = false) String issueSeasonCode,
                                               @RequestParam(required = false) String applyStatus) {
        return gearService.getGearApplyL010_001(issueBaseYear, issueSeasonCode, applyStatus);
    }

    // 정기 일괄 신청 양식 받기
    @GetMapping("/getGearApplyL010_002")
    public ResponseDTO<?> getGearApplyL010_002(@RequestParam(required = false) String deptCode) {
        return gearService.getGearApplyL010_002(deptCode);
    }

    // 신청 가능 정보
    @GetMapping("/getGearApplyM010_001")
    public ResponseDTO<?> getGearApplyM010_001(@RequestParam(required = false) String applyType,
                                               @RequestParam(required = false) String issueSeasonCode) {
        return gearService.getGearApplyM010_001(applyType, issueSeasonCode);
    }

    // 내 사이즈
    @GetMapping("/getGearApplyM010_002")
    public ResponseDTO<?> getGearApplyM010_002() {
        return gearService.getGearApplyM010_002();
    }

    // 신청 상세
    @GetMapping("/getGearApplyM010_003")
    public ResponseDTO<?> getGearApplyM010_003(@RequestParam BigDecimal gearApplySid) {
        return gearService.getGearApplyM010_003(gearApplySid);
    }

    // 신청 가능 유형 (신규·정기 / 교체 가능 여부)
    @GetMapping("/getGearApplyM010_004")
    public ResponseDTO<?> getGearApplyM010_004(@RequestParam(required = false) String issueSeasonCode) {
        return gearService.getGearApplyM010_004(issueSeasonCode);
    }

    // 방문 예약 가능 일시
    @GetMapping("/getGearApplyM010_005")
    public ResponseDTO<?> getGearApplyM010_005() {
        return gearService.getGearApplyM010_005();
    }

    // 품목별 사이즈
    @GetMapping("/getGearApplyM010_006")
    public ResponseDTO<?> getGearApplyM010_006() {
        return gearService.getGearApplyM010_006();
    }

    // 신청 저장
    @PostMapping("/setGearApplyM010_010")
    public ResponseDTO<?> setGearApplyM010_010(@RequestBody GearDTO.ApplySaveDTO dto) {
        return gearService.setGearApplyM010_010(dto);
    }

    // 수령 방문 예약
    @PostMapping("/setGearApplyM010_011")
    public ResponseDTO<?> setGearApplyM010_011(@RequestBody GearDTO.PickupSaveDTO dto) {
        return gearService.setGearApplyM010_011(dto);
    }

    // 신청 취소
    @PostMapping("/setGearApplyM010_012")
    public ResponseDTO<?> setGearApplyM010_012(@RequestParam BigDecimal gearApplySid) {
        return gearService.setGearApplyM010_012(gearApplySid);
    }

    // 정기 일괄 신청 양식 올리기
    @PostMapping("/setGearApplyM010_013")
    public ResponseDTO<?> setGearApplyM010_013(@RequestBody GearDTO.RegularUploadDTO dto) {
        return gearService.setGearApplyM010_013(dto);
    }

    // 신청 사이즈 변경
    @PostMapping("/setGearApplyM010_014")
    public ResponseDTO<?> setGearApplyM010_014(@RequestBody GearDTO.SizeChangeDTO dto) {
        return gearService.setGearApplyM010_014(dto);
    }

    // DEDUCT 퇴사 반납 예약

    // 반납 예약 정보
    @GetMapping("/getGearDeductM010_001")
    public ResponseDTO<?> getGearDeductM010_001(@RequestParam(required = false) String targetUserId) {
        return gearService.getGearDeductM010_001(targetUserId);
    }

    // 우리 부서 반납 대상자
    @GetMapping("/getGearDeductM010_002")
    public ResponseDTO<?> getGearDeductM010_002() {
        return gearService.getGearDeductM010_002();
    }

    // 반납 예약 저장
    @PostMapping("/setGearDeductM010_010")
    public ResponseDTO<?> setGearDeductM010_010(@RequestBody GearDTO.ReturnSaveDTO dto) {
        return gearService.setGearDeductM010_010(dto);
    }

    // 반납 예약 취소
    @PostMapping("/setGearDeductM010_012")
    public ResponseDTO<?> setGearDeductM010_012(@RequestBody GearDTO.ReturnCancelDTO dto) {
        return gearService.setGearDeductM010_012(dto);
    }
}