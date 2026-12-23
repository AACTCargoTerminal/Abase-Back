package com.aact.authservice.dto;

import com.aact.common.EmptyAsSupport.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import java.math.BigDecimal;

public class LoginReq {

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record LoginDTO(
            @JsonProperty("username") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs("*") String username,
            @JsonProperty("password") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs("*") String password,
            @JsonProperty("terminal") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs("") String terminal,
            @JsonProperty("menuType") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs("*") String menuType
          ) {
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record MobileLoginDTO(
            @JsonProperty("username") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs(value = "*",label = "계정명") String username,
            @JsonProperty("password") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs(value = "*",label = "패스워드") String password,
            @JsonProperty("modelName") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs(value = "*",label = "모델명") String modelName,
            @JsonProperty("manufacturer") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs(value = "*",label = "제조사") String manufacturer,
            @JsonProperty("securityLevel") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs(value = "*",label = "보안레벨") String securityLevel,
            @JsonProperty("platform") @JsonDeserialize(using = EmptyAsDeserializer.class) @EmptyAs(value = "*",label = "플랫폼") String platform
    ) {
    }

}
