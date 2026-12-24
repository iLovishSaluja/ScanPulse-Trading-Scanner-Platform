package com.lovish.tradingscanner.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import com.lovish.tradingscanner.enums.StockUniverse;

@Document(collection = "stock_universe")
public class StockUniverseMapping {

	@Id
	private String id;

	@Indexed
	private StockUniverse universe;

	@Indexed
	private String exchange;

	@Indexed
	private String tradingSymbol;

	public StockUniverseMapping() {
	}

	public StockUniverseMapping(StockUniverse universe, String exchange, String tradingSymbol) {
		this.universe = universe;
		this.exchange = exchange;
		this.tradingSymbol = tradingSymbol;
	}

	public String getId() {
		return id;
	}

	public StockUniverse getUniverse() {
		return universe;
	}

	public void setUniverse(StockUniverse universe) {
		this.universe = universe;
	}

	public String getExchange() {
		return exchange;
	}

	public void setExchange(String exchange) {
		this.exchange = exchange;
	}

	public String getTradingSymbol() {
		return tradingSymbol;
	}

	public void setTradingSymbol(String tradingSymbol) {
		this.tradingSymbol = tradingSymbol;
	}
}