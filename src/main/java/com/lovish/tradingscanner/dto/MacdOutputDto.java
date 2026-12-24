package com.lovish.tradingscanner.dto;

public class MacdOutputDto {

	private double macLine;
	private double signalLine;
	private double histogram;

	public MacdOutputDto() {
		super();
	}

	public MacdOutputDto(double macLine, double signalLine, double histogram) {
		super();
		this.macLine = macLine;
		this.signalLine = signalLine;
		this.histogram = histogram;
	}

	public double getMacLine() {
		return macLine;
	}

	public void setMacLine(double macLine) {
		this.macLine = macLine;
	}

	public double getSignalLine() {
		return signalLine;
	}

	public void setSignalLine(double signalLine) {
		this.signalLine = signalLine;
	}

	public double getHistogram() {
		return histogram;
	}

	public void setHistogram(double histogram) {
		this.histogram = histogram;
	}

}
