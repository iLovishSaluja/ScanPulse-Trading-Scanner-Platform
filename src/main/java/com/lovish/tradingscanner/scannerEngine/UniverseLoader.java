package com.lovish.tradingscanner.scannerEngine;

import java.util.List;

import com.lovish.tradingscanner.dto.StockInfo;
import com.lovish.tradingscanner.enums.StockUniverse;

public interface UniverseLoader {

	List<StockInfo> loadStocks(StockUniverse universe);

}