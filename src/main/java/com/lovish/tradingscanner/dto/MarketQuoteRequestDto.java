package com.lovish.tradingscanner.dto;

import java.util.*;

public class MarketQuoteRequestDto {

	private String mode;
	private Map<String, List<String>> exchangeTokens;

	public MarketQuoteRequestDto(String mode, Map<String, List<String>> exchangeTokens) {
		super();
		this.mode = mode;
		this.exchangeTokens = exchangeTokens;
	}

	public MarketQuoteRequestDto() {
		super();
	}

	public String getMode() {
		return mode;
	}

	public void setMode(String mode) {
		this.mode = mode;
	}

	public Map<String, List<String>> getExchangeTokens() {
		return exchangeTokens;
	}

	public void setExchangeTokens(Map<String, List<String>> exchangeTokens) {
		this.exchangeTokens = exchangeTokens;
	}
}
