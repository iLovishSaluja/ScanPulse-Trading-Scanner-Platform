package com.lovish.tradingscanner.dto;

import jakarta.validation.constraints.NotNull;
import com.lovish.tradingscanner.enums.Timeframe;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class ConditionDto {

	@NotNull(message = "Timeframe is required")
	private Timeframe timeframe;

	@NotBlank(message = "Left indicator is required")
	private String leftIndicator;

	@Positive(message = "Left period must be greater than 0")
	private Integer leftPeriod;

	@NotBlank(message = "Operator is required")
	private String operator;

	@NotBlank(message = "Right type is required")
	private String rightType;

	private Double rightValue;

	private String rightIndicator;

	private Integer rightPeriod;

	private Integer atrPeriod;

	private Double multiplier;

	public ConditionDto() {
	}

	public ConditionDto(@NotNull(message = "Timeframe is required") Timeframe timeframe,
			@NotBlank(message = "Left indicator is required") String leftIndicator,
			@Positive(message = "Left period must be greater than 0") Integer leftPeriod,
			@NotBlank(message = "Operator is required") String operator,
			@NotBlank(message = "Right type is required") String rightType, Double rightValue, String rightIndicator,
			Integer rightPeriod, Integer atrPeriod, Double multiplier) {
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