package com.lovish.tradingscanner.service;

import org.springframework.stereotype.Service;
import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.entity.*;
import com.lovish.tradingscanner.exception.StockNotFoundException;
import com.lovish.tradingscanner.mapper.StockMapper;
import com.lovish.tradingscanner.repository.StockRepository;
import java.util.*;

@Service
public class StockServiceImpl implements StockService{

	private final StockRepository stockRepository;

	public StockServiceImpl(StockRepository stockRepository) {
		this.stockRepository = stockRepository;
	}

	public StockDto addStock(StockDto stockDto) {

		Stock stock = StockMapper.toEntity(stockDto);
		Stock savedStock = stockRepository.save(stock);
		return StockMapper.toDto(savedStock);

	}

	public StockDto getStockBySymbol(String symbol) {

		Stock stock = stockRepository.findById(symbol).orElseThrow(() -> {
			return new StockNotFoundException(symbol);
		});

		return StockMapper.toDto(stock);
	}

	public List<StockDto> getAllStocks() {

		List<Stock> stocks = stockRepository.findAll();

		return stocks.stream().map(StockMapper::toDto).toList();
	}

	public StockDto deleteStock(String symbol) {

		Stock stock = stockRepository.findById(symbol).orElseThrow(() -> {
			return new StockNotFoundException(symbol);
		});

		stockRepository.delete(stock);

		return StockMapper.toDto(stock);
	}

}
