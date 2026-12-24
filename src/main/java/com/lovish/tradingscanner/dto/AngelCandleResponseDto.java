package com.lovish.tradingscanner.dto;

import java.util.List;

public class AngelCandleResponseDto {

	private boolean status;

	private String message;

	private String errorcode;

	private List<AngelCandleDto> data;

	public boolean isStatus() {
		return status;
	}

	public void setStatus(boolean status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getErrorcode() {
		return errorcode;
	}

	public void setErrorcode(String errorcode) {
		this.errorcode = errorcode;
	}

	public List<AngelCandleDto> getData() {
		return data;
	}

	public void setData(List<AngelCandleDto> data) {
		this.data = data;
	}
}