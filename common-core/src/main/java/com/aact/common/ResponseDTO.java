package com.aact.common;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ResponseDTO<T> {
	private String errFlag;
	private String errMsg;
	private T data;

	public static ResponseDTO<Map<Integer, List<Map<String, Object>>>> setSuc(DbDto dto){
		return ResponseDTO.<Map<Integer, List<Map<String, Object>>>>builder().errFlag("N").errMsg(dto==null?"완료":dto.getErrMsg()).data(dto==null?null:dto.getResult()).build();
	}

	public static ResponseDTO<String> setError(String type, Object msg) {

		log.error(type, msg);
		return ResponseDTO.<String>builder().errFlag("Y").errMsg(msg.toString()).build();

	}

	public static <T> ResponseDTO<T> setError2(String type, Object msg) {

		log.error(type, msg);
		return ResponseDTO.<T>builder().errFlag("Y").errMsg(msg.toString()).build();

	}

}
