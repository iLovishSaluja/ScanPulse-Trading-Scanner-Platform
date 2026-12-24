package com.lovish.tradingscanner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ScriptSearchDto {

	@JsonProperty("tradingsymbol")
	private String symbol;

	@JsonProperty("symboltoken")
	private String token;

	private String exchange;

	public ScriptSearchDto() {
		super();
	}

	public ScriptSearchDto(String symbol, String token, String exchange) {
		super();
		this.symbol = symbol;
		this.token = token;
		this.exchange = exchange;
	}

	public String getSymbol() {
		return symbol;
	}

	public void setSymbol(String symbol) {
		this.symbol = symbol;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

}
