package com.lovish.tradingscanner.scanner;

import com.lovish.tradingscanner.dto.*;
import java.util.List;

public class ScannerResultDto {

	private int totalStocksChecked;

	private int matchedStocks;

	private List<StockInfo> stocks;

	public int getTotalStocksChecked() {
		return totalStocksChecked;
	}

	public void setTotalStocksChecked(int totalStocksChecked) {
		this.totalStocksChecked = totalStocksChecked;
	}

	public int getMatchedStocks() {
		return matchedStocks;
	}

	public void setMatchedStocks(int matchedStocks) {
		this.matchedStocks = matchedStocks;
	}

	public List<StockInfo> getStocks() {
		return stocks;
	}

	public void setStocks(List<StockInfo> stocks) {
		this.stocks = stocks;
	}
}