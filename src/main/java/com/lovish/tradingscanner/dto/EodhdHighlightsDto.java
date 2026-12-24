package com.lovish.tradingscanner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EodhdHighlightsDto {

	@JsonProperty("MarketCapitalization")
	private double marketCapitalization;

	public double getMarketCapitalization() {
		return marketCapitalization;
	}

	public void setMarketCapitalization(double marketCapitalization) {
		this.marketCapitalization = marketCapitalization;
	}
}
