package com.lovish.tradingscanner.dto;

import java.util.*;

public class MarketQuoteResponseDto {

	private boolean status;
	private String message;
	private String errorcode;
	private MarketQuoteWrapperDto data;

	public MarketQuoteResponseDto() {
		super();
	}

	public MarketQuoteResponseDto(boolean status, String message, String errorcode, MarketQuoteWrapperDto data) {
		super();
		this.status = status;
		this.message = message;
		this.errorcode = errorcode;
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

	public String getErrorcode() {
		return errorcode;
	}

	public void setErrorcode(String errorcode) {
		this.errorcode = errorcode;
	}

	public MarketQuoteWrapperDto getData() {
		return data;
	}

	public void setData(MarketQuoteWrapperDto data) {
		this.data = data;
	}

}
