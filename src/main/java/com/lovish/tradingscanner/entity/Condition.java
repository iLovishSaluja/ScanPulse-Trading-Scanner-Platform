package com.lovish.tradingscanner.entity;

import com.lovish.tradingscanner.enums.Timeframe;

public class Condition {

	private Timeframe timeframe;

	private String leftIndicator;

	private Integer leftPeriod;

	private String operator;

	private String rightType;

	private Double rightValue;

	private String rightIndicator;

	private Integer rightPeriod;

	private Integer atrPeriod;

	private Double multiplier;

	public Condition() {
		super();
	}

	public Condition(Timeframe timeframe, String leftIndicator, Integer leftPeriod, String operator, String rightType,
			Double rightValue, String rightIndicator, Integer rightPeriod, Integer atrPeriod, Double multiplier) {
		super();
		this.timeframe = timeframe;
		this.leftIndicator = leftIndicator;
		this.leftPeriod = leftPeriod;
		this.operator = operator;
		this.rightType = rightType;
		this.rightValue = rightValue;
		this.rightIndicator = rightIndicator;
		this.rightPeriod = rightPeriod;
		this.atrPeriod = atrPeriod;
		this.multiplier = multiplier;
	}

	public Timeframe getTimeframe() {
		return timeframe;
	}

	public void setTimeframe(Timeframe timeframe) {
		this.timeframe = timeframe;
	}

	public String getLeftIndicator() {
		return leftIndicator;
	}

	public void setLeftIndicator(String leftIndicator) {
		this.leftIndicator = leftIndicator;
	}

	public Integer getLeftPeriod() {
		return leftPeriod;
	}

	public void setLeftPeriod(Integer leftPeriod) {
		this.leftPeriod = leftPeriod;
	}

	public String getOperator() {
		return operator;
	}

	public void setOperator(String operator) {
		this.operator = operator;
	}

	public String getRightType() {
		return rightType;
	}

	public void setRightType(String rightType) {
		this.rightType = rightType;
	}

	public Double getRightValue() {
		return rightValue;
	}

	public void setRightValue(Double rightValue) {
		this.rightValue = rightValue;
	}

	public String getRightIndicator() {
		return rightIndicator;
	}

	public void setRightIndicator(String rightIndicator) {
		this.rightIndicator = rightIndicator;
	}

	public Integer getRightPeriod() {
		return rightPeriod;
	}

	public void setRightPeriod(Integer rightPeriod) {
		this.rightPeriod = rightPeriod;
	}

	public Integer getAtrPeriod() {
		return atrPeriod;
	}

	public void setAtrPeriod(Integer atrPeriod) {
		this.atrPeriod = atrPeriod;
	}

	public Double getMultiplier() {
		return multiplier;
	}

	public void setMultiplier(Double multiplier) {
		this.multiplier = multiplier;
	}

}
