package com.lovish.tradingscanner.dto;

public class DonchianChannelsOutputDto {

	private double upperBand;

	private double middleBand;

	private double lowerBand;

	public DonchianChannelsOutputDto() {
	}

	public DonchianChannelsOutputDto(double upperBand, double middleBand, double lowerBand) {

		this.upperBand = upperBand;
		this.middleBand = middleBand;
		this.lowerBand = lowerBand;
	}

	public double getUpperBand() {
		return upperBand;
	}

	public void setUpperBand(double upperBand) {
		this.upperBand = upperBand;
	}

	public double getMiddleBand() {
		return middleBand;
	}

	public void setMiddleBand(double middleBand) {
		this.middleBand = middleBand;
	}

	public double getLowerBand() {
		return lowerBand;
	}

	public void setLowerBand(double lowerBand) {
		this.lowerBand = lowerBand;
	}
}
