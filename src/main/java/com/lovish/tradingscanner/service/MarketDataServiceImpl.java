package com.lovish.tradingscanner.service;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.broker.BrokerClient;
import com.lovish.tradingscanner.dto.AngelCandleDto;
import com.lovish.tradingscanner.dto.AngelCandleRequestDto;
import com.lovish.tradingscanner.dto.AngelCandleResponseDto;
import com.lovish.tradingscanner.dto.StockDataDto;
import com.lovish.tradingscanner.entity.StockMaster;
import com.lovish.tradingscanner.enums.Timeframe;
import com.lovish.tradingscanner.exception.HistoricalDataNotFoundException;
import com.lovish.tradingscanner.exception.InvalidIndicatorInputException;
import com.lovish.tradingscanner.repository.StockMasterRepository;
import com.lovish.tradingscanner.indicators.DateRangeCalculator;
import com.lovish.tradingscanner.dto.DateRangeDto;

@Service
public class MarketDataServiceImpl implements MarketDataService {

	private final BrokerClient brokerClient;
	private final StockMasterRepository stockMasterRepository;
	private final DateRangeCalculator dateRangeCalculator;

	public MarketDataServiceImpl(BrokerClient brokerClient, StockMasterRepository stockMasterRepository,
			DateRangeCalculator dateRangeCalculator) {

		this.brokerClient = brokerClient;
		this.stockMasterRepository = stockMasterRepository;
		this.dateRangeCalculator = dateRangeCalculator;
	}

	@Override
	public List<StockDataDto> getAllStocksData() {

		return brokerClient.fetchMarketData();
	}

	@Override
	public List<AngelCandleDto> getHistoricalCandles(String symbol, String timeframe, int candlesCount) {

		if (symbol == null || symbol.isBlank()) {

			throw new InvalidIndicatorInputException("Trading symbol is required.");
		}

		if (timeframe == null || timeframe.isBlank()) {

			throw new InvalidIndicatorInputException("Timeframe is required.");
		}

		if (candlesCount <= 0) {

			throw new InvalidIndicatorInputException("Candle count must be greater than zero.");
		}

		Timeframe tf;

		try {

			tf = Timeframe.valueOf(timeframe.trim().toUpperCase());

		} catch (IllegalArgumentException e) {

			throw new InvalidIndicatorInputException("Invalid timeframe: " + timeframe);
		}

		StockMaster stock = stockMasterRepository.findByExchangeAndTradingSymbolIgnoreCase("NSE", symbol.trim())
				.orElseGet(() -> stockMasterRepository.findByExchangeAndTradingSymbolIgnoreCase("BSE", symbol.trim())
						.orElse(null));

		if (stock == null) {

			throw new HistoricalDataNotFoundException("Stock not found: " + symbol);
		}

		if (stock.getSymbolToken() == null || stock.getSymbolToken().isBlank()) {

			throw new HistoricalDataNotFoundException(
					"Stock has no symbol token: " + stock.getExchange() + ":" + stock.getTradingSymbol());
		}

		DateRangeDto range = dateRangeCalculator.calculateDateRange(tf, candlesCount);

		AngelCandleRequestDto request = new AngelCandleRequestDto(stock.getExchange(), stock.getSymbolToken(),
				tf.name(), range.getFromDate(), range.getToDate());

		AngelCandleResponseDto response = brokerClient.getHistoricalCandles(request);

		if (response == null || response.getData() == null || response.getData().isEmpty()) {

			throw new HistoricalDataNotFoundException(
					"No candles found for " + stock.getExchange() + ":" + stock.getTradingSymbol());
		}

		return response.getData();
	}
}