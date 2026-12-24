package com.lovish.tradingscanner.dto;

import java.util.*;

public class SearchScriptResponse {

	private boolean status;

	private String message;

	private List<ScriptSearchDto> data;

	public SearchScriptResponse() {
		super();
	}

	public SearchScriptResponse(boolean status, String message, List<ScriptSearchDto> data) {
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

	public List<ScriptSearchDto> getData() {
		return data;
	}

	public void setData(List<ScriptSearchDto> data) {
		this.data = data;
	}

}
