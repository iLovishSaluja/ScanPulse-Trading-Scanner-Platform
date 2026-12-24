package com.lovish.tradingscanner.dto;

import java.util.*;

public class SearchScriptRequest {

	private String exchange;

	private String searchscrip;

	public SearchScriptRequest() {
		super();
	}

	public SearchScriptRequest(String exchange, String searchscrip) {
		super();
		this.exchange = exchange;
		this.searchscrip = searchscrip;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getSearchscrip() {
		return searchscrip;
	}

	public void setSearchscrip(String searchscrip) {
		this.searchscrip = searchscrip;
	}

}