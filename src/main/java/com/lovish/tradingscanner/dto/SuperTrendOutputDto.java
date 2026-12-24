package com.lovish.tradingscanner.dto;

public class SuperTrendOutputDto {

	private double superTrend;

	private String trend;

	public SuperTrendOutputDto() {
	}

	public SuperTrendOutputDto(double superTrend, String trend) {
		this.superTrend = superTrend;
		this.trend = trend;
	}

	public double getSuperTrend() {
		return superTrend;
	}

	public void setSuperTrend(double superTrend) {
		this.superTrend = superTrend;
	}

	public String getTrend() {
		return trend;
	}

	public void setTrend(String trend) {
		this.trend = trend;
	}
}
