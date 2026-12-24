package com.lovish.tradingscanner.dto;

public class AngeloneLoginResponse {

	private boolean status;
	private String message;
	private LoginData data;

	public AngeloneLoginResponse() {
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

	public LoginData getData() {
		return data;
	}

	public void setData(LoginData data) {
		this.data = data;
	}

}
