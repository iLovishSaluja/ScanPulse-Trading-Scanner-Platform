package com.lovish.tradingscanner.service;

import java.util.*;
import com.lovish.tradingscanner.dto.*;

public interface MarketDataService {

	public List<StockDataDto> getAllStocksData();

	List<AngelCandleDto> getHistoricalCandles(String symbol, String timeframe, int candlesCount);

}
