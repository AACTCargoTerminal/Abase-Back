package com.aact.infraservice.dto;

import com.aact.common.EmptyAsSupport;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.math.BigDecimal;
import java.util.List;

public class GearDTO {

    // setGearApplyM010_010 신청 저장
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ApplySaveDTO(
            @JsonProperty("applyType") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String applyType,
            @JsonProperty("issueSeasonCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String issueSeasonCode,
            @JsonProperty("replaceReason") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String replaceReason,
            @JsonProperty("itemArray") List<ApplyItemDTO> itemArray) {
    }

    // 품목 한 줄
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ApplyItemDTO(
            @JsonProperty("itemCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "품목") String itemCode,
            @JsonProperty("sizeCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String sizeCode,
            @JsonProperty("qty") Integer qty) {
    }

    // setGearApplyM010_011 수령 방문 예약
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record PickupSaveDTO(
            @JsonProperty("gearApplySid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "신청번호") BigDecimal gearApplySid,
            @JsonProperty("pickupDate") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "방문일") String pickupDate,
            @JsonProperty("pickupTime") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "방문시간") String pickupTime) {
    }

    // setGearApplyM010_014 신청 사이즈 변경 (정기 · 신규 · 교체)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record SizeChangeDTO(
            @JsonProperty("gearApplySid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "신청번호") BigDecimal gearApplySid,
            @JsonProperty("itemArray") List<ApplyItemDTO> itemArray) {
    }

    // setGearApplyM010_013 정기 일괄 신청 (엑셀 base64)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record RegularUploadDTO(
            @JsonProperty("file") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "엑셀 파일") String file) {
    }

    // setGearDeductM010_010 반납 예약 저장
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ReturnSaveDTO(
            @JsonProperty("targetUserId") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String targetUserId,
            @JsonProperty("visitDate") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "방문일") String visitDate,
            @JsonProperty("visitTime") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "방문시간") String visitTime,
            @JsonProperty("itemArray") List<ReturnItemDTO> itemArray) {
    }

    // 반납 품목 한 줄 (tagQty 택 있는 수량)
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ReturnItemDTO(
            @JsonProperty("itemCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "품목") String itemCode,
            @JsonProperty("sizeCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "사이즈") String sizeCode,
            @JsonProperty("returnQty") Integer returnQty,
            @JsonProperty("tagQty") Integer tagQty) {
    }

    // setGearDeductM010_012 반납 예약 취소
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ReturnCancelDTO(
            @JsonProperty("gearApplySid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "신청번호") BigDecimal gearApplySid,
            @JsonProperty("reason") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*", label = "취소 사유") String reason) {
    }
}