package com.lovish.tradingscanner.dto;

public class MarketCapOutputDto {
	private double marketCap;

	public MarketCapOutputDto(double marketCap) {
		this.marketCap = marketCap;
	}

	public double getMarketCap() {
		return marketCap;
	}
}
