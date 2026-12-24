package com.lovish.tradingscanner.entity;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import com.lovish.tradingscanner.dto.StockInfo;
import com.lovish.tradingscanner.enums.StockUniverse;

@Document(collection = "stock_universes")
public class StockUniverseEntity {

	@Id
	private String id;

	private StockUniverse universe;

	private List<StockInfo> stocks;

	public StockUniverseEntity() {
	}

	public StockUniverseEntity(StockUniverse universe, List<StockInfo> stocks) {

		this.universe = universe;
		this.stocks = stocks;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public StockUniverse getUniverse() {
		return universe;
	}

	public void setUniverse(StockUniverse universe) {
		this.universe = universe;
	}

	public List<StockInfo> getStocks() {
		return stocks;
	}

	public void setStocks(List<StockInfo> stocks) {
		this.stocks = stocks;
	}
}