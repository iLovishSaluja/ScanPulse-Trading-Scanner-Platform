package com.lovish.tradingscanner.service;

import java.util.*;
import com.lovish.tradingscanner.dto.*;

public interface StockService {

	StockDto addStock(StockDto stockDto);

	StockDto getStockBySymbol(String symbol);

	List<StockDto> getAllStocks();

	StockDto deleteStock(String symbol);
}
