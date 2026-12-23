package com.aact.infraservice.dto;

import com.aact.common.EmptyAsSupport;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

public class WorkDTO {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record WorkDefaultDTO(
            @JsonProperty("year") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "년도") String year,
            @JsonProperty("mon") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "월") String mon,
            @JsonProperty("day") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "일") String day,
            @JsonProperty("seq") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "순번") BigDecimal seq,
            @JsonProperty("userSid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "신청자정보") BigDecimal userSid) {

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record SchDeleteDTO(
            @JsonProperty("date") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "날짜") String date,
            @JsonProperty("userArray") List<BigDecimal> userArray) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record SaveDTO(
            @JsonProperty("date") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String date,
            @JsonProperty("halfType") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String halfType,
            @JsonProperty("teamCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String teamCode,
            @JsonProperty("terminalCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String terminalCode,
            @JsonProperty("userArray") List<SaveUserDTO> userArray
    ) {

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record SaveUserDTO(
            @JsonProperty("USER_ID") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String userId,
            @JsonProperty("CLOSE_FLAG") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("N") String closeFlag,
            @JsonProperty("dayArray") List<SaveDayDTO> dayArray
    ) {

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record SaveDayDTO(
            @JsonProperty("DAY") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String day,
            @JsonProperty("DAY_STR") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String dayStr) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ApproveRowDTO(
            @JsonProperty("userSid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "근무자계정") BigDecimal userSid,
            @JsonProperty("dayArray") List<ApproveCellDTO> dayArray) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ApproveCellDTO(
            @JsonProperty("seq") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "스케줄순번") BigDecimal seq,
            @JsonProperty("day") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "스케줄날짜") String day) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ApproveDTO(
            @JsonProperty("date") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "날짜정보") String date,
            @JsonProperty("userArray") List<ApproveRowDTO> userArray) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record HrSearchDTO(
            @JsonProperty("type") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String type,
            @JsonProperty("reqFlag") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String reqFlag,
            @JsonProperty("deptCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String deptCode,
            @JsonProperty("terminalCode") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String terminalCode,
            @JsonProperty("toDate") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String toDate,
            @JsonProperty("date") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String date,
            @JsonProperty("fromDate") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String fromDate,
            @JsonProperty("userName") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String userName,
            @JsonProperty("otFlag") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String otFlag) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record HrReqSaveDTO(
            @JsonProperty("reqFlag") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String reqFlag,
            @JsonProperty("reqArray") List<HrReqSaveRowDTO> reqArray) {

    }


    @JsonIgnoreProperties(ignoreUnknown = true)
    public record HrReqSaveRowDTO(

            @JsonProperty("YEAR") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String year,
            @JsonProperty("MON") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String mon,
            @JsonProperty("DAY") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String day,
            @JsonProperty("SEQ") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") BigDecimal seq,
            @JsonProperty("USER_SID") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") BigDecimal userSid,
            @JsonProperty("DETAIL_STATUS") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String detailStatus) {

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record HrFileSaveDTO(

            @JsonProperty("year") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String year,
            @JsonProperty("mon") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String mon,
            @JsonProperty("day") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String day,
            @JsonProperty("seq") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") BigDecimal seq,
            @JsonProperty("userSid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") BigDecimal userSid,
            @JsonProperty("imgType") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String imgType,
            @JsonProperty("files") List<MultipartFile> files) {

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record HrFileSearchDTO(
            @JsonProperty("year") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String year,
            @JsonProperty("mon") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String mon,
            @JsonProperty("day") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String day,
            @JsonProperty("seq") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") BigDecimal seq,
            @JsonProperty("userSid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") BigDecimal userSid,
            @JsonProperty("imgType") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("*") String imgType) {

    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HrCapsSaveDTO {

        @JsonProperty("year")
        @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class)
        @EmptyAsSupport.EmptyAs("*")
        private String year;

        @JsonProperty("mon")
        @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class)
        @EmptyAsSupport.EmptyAs("*")
        private String mon;

        @JsonProperty("day")
        @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class)
        @EmptyAsSupport.EmptyAs("*")
        private String day;

        @JsonProperty("userSid")
        @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class)
        @EmptyAsSupport.EmptyAs("*")
        private BigDecimal userSid;

        @JsonProperty("seq")
        @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class)
        @EmptyAsSupport.EmptyAs("*")
        private BigDecimal seq;

        @JsonProperty("startTime")
        @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class)
        @EmptyAsSupport.EmptyAs("*")
        private String startTime;

        @JsonProperty("endTime")
        @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class)
        @EmptyAsSupport.EmptyAs("*")
        private String endTime;

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record NightTransSaveDTO(
            @JsonProperty("year") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "년도") String year,
            @JsonProperty("mon") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "월") String mon,
            @JsonProperty("day") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "일") String day,
            @JsonProperty("seq") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "순번") BigDecimal seq,
            @JsonProperty("userSid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "신청자정보") BigDecimal userSid,
            @JsonProperty("code") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "지역") String code,
            @JsonProperty("value1") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String value1,
            @JsonProperty("remark") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "사유") String remark,
            @JsonProperty("startTime") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "시작시간") String startTime,
            @JsonProperty("endTime") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "종료시간") String endTime,
            @JsonProperty("userId") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "신청자ID") String userId,
            @JsonProperty("addDay") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "추가날짜") int addDay,
            @JsonProperty("files") List<MultipartFile> files) {

    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record NightApprDTO(@JsonProperty("array") List<WorkDefaultDTO> array){}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ApprDTO(
            @JsonProperty("type") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "승인타입") String type,
            @JsonProperty("array") List<WorkDefaultDTO> array){}


    @JsonIgnoreProperties(ignoreUnknown = true)
    public record HrSchSave(
            @JsonProperty("year") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "년도") String year,
            @JsonProperty("mon") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "월") String mon,
            @JsonProperty("userSid") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "사용자정보") BigDecimal userSid,
            @JsonProperty("holiCount") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("0") BigDecimal holiCount) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record HrDetailSaveDTO(
            @JsonProperty("YEAR") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "년도") String yyyy,
            @JsonProperty("MON") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "월") String mon,
            @JsonProperty("DAY") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "일") String day,
            @JsonProperty("USER_SID") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "사용자정보") BigDecimal userSid,
            @JsonProperty("SEQ") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs(value = "*",label = "순번") BigDecimal seq,
            @JsonProperty("HOLIDAY") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") BigDecimal holiday,
            @JsonProperty("WORK_TYPE_CODE") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String workTypeCode,
            @JsonProperty("OT_WORK_TYPE_CODE") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String otWorkTypeCode,
            @JsonProperty("CAPS_START_TIME") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String capsStartTime,
            @JsonProperty("CAPS_END_TIME") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String capsEndTime,
            @JsonProperty("REQ_START_TIME") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String reqStartTime,
            @JsonProperty("REQ_END_TIME") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String reqEndTime,
            @JsonProperty("ADD_DAY") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") BigDecimal addDay,
            @JsonProperty("REMARK") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String remark,
            @JsonProperty("APPROVE_ID") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String approveId,
            @JsonProperty("OT_APPROVE_TIME") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") String otApproveTime,
            @JsonProperty("ADD_WORK_HOUR") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") BigDecimal addHour,
            @JsonProperty("NIGHT_WORK_HOUR") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") BigDecimal nightHour,
            @JsonProperty("HOLIDAY_WORK_HOUR") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") BigDecimal holiHour,
            @JsonProperty("HOLIDAY_ADD_HOUR") @JsonDeserialize(using = EmptyAsSupport.EmptyAsDeserializer.class) @EmptyAsSupport.EmptyAs("") BigDecimal holiDayAdd) {

    }

    public record AutoKey(String teamCode, String terminalCode) {}

}
