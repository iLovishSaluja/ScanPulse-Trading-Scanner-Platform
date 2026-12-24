package com.lovish.tradingscanner.dto;

import java.util.*;

public class MarketQuoteWrapperDto {

	private List<MarketQuoteDataDto> fetched;

	private List<Object> unfetched;

	public MarketQuoteWrapperDto() {
		super();
	}

	public MarketQuoteWrapperDto(List<MarketQuoteDataDto> fetched, List<Object> unfetched) {
		super();
		this.fetched = fetched;
		this.unfetched = unfetched;
	}

	public List<MarketQuoteDataDto> getFetched() {
		return fetched;
	}

	public void setFetched(List<MarketQuoteDataDto> fetched) {
		this.fetched = fetched;
	}

	public List<Object> getUnfetched() {
		return unfetched;
	}

	public void setUnfetched(List<Object> unfetched) {
		this.unfetched = unfetched;
	}
}
