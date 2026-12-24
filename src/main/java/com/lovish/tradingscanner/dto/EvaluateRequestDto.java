package com.lovish.tradingscanner.dto;

public class EvaluateRequestDto {

	private StockInfo stock;

	private ConditionDto condition;

	public EvaluateRequestDto() {
	}

	public StockInfo getStock() {
		return stock;
	}

	public void setStock(StockInfo stock) {
		this.stock = stock;
	}

	public ConditionDto getCondition() {
		return condition;
	}

	public void setCondition(ConditionDto condition) {
		this.condition = condition;
	}
}