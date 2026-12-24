package com.lovish.tradingscanner.dto;

public class LtpResponseDto {

	private boolean status;
	private String message;
	private LtpDataDto data;

	public LtpResponseDto() {
		super();
	}

	public LtpResponseDto(boolean status, String message, LtpDataDto data) {
		super();
		this.status = status;
		this.message = message;
		this.data = data;
	}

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

	public LtpDataDto getData() {
		return data;
	}

	public void setData(LtpDataDto data) {
		this.data = data;
	}

}