package com.lovish.tradingscanner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import com.lovish.tradingscanner.service.*;
import com.lovish.tradingscanner.dto.*;
import java.util.*;
import org.springframework.http.ResponseEntity;

@RequestMapping("/allStocks")
public class MarketDataController {

	private final MarketDataService marketDataService;

	public MarketDataController(MarketDataService marketDataService) {
		super();
		this.marketDataService = marketDataService;
	}

	@GetMapping("/stocks")
	public ResponseEntity<List<StockDataDto>> getAllStocksData() {
		return ResponseEntity.ok(marketDataService.getAllStocksData());
	}

	@GetMapping("/getHistoryCandles/{symbol}/{timeframe}/{count}")
	public ResponseEntity<List<AngelCandleDto>> getHistoricalCandles(@PathVariable("symbol") String symbol,
			@PathVariable("timeframe") String timeframe, @PathVariable("count") int candleCount) {
		return ResponseEntity.ok(marketDataService.getHistoricalCandles(symbol, timeframe, candleCount));
	}
}
