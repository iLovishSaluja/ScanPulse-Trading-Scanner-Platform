package com.lovish.tradingscanner.mapper;

import com.lovish.tradingscanner.dto.*;
import com.lovish.tradingscanner.entity.*;

public class StockMapper {

	public static Stock toEntity(StockDto dto) {
		Stock stock = new Stock();
		stock.setStockSymbol(dto.getStockSymbol());
		stock.setStockName(dto.getStockName());
		stock.setExchange(dto.getExchange());

		return stock;
	}

	public static StockDto toDto(Stock stock) {
		StockDto dto = new StockDto();
		dto.setStockSymbol(stock.getStockSymbol());
		dto.setStockName(stock.getStockName());
		dto.setExchange(stock.getExchange());

		return dto;
	}
}
