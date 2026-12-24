package com.lovish.tradingscanner.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lovish.tradingscanner.dto.*;
import java.util.*;
import org.springframework.http.HttpStatus;
//import com.lovish.tradingscanner.entity.*;
import com.lovish.tradingscanner.service.*;

import jakarta.validation.Valid;

@RequestMapping("/stocks")
@RestController
public class StockController {
	private final StockService stockService;

	public StockController(StockService stockService) {
		super();
		this.stockService = stockService;
	}

	@PostMapping("/addStock")
	public ResponseEntity<StockDto> addStock(@Valid @RequestBody StockDto stockDto) {

		return ResponseEntity.status(HttpStatus.CREATED).body(stockService.addStock(stockDto));

	}

	@GetMapping("/getStockBySymbol/{symbol}")
	public ResponseEntity<StockDto> getStockBySymbol(@PathVariable("symbol") String symbol) {
		return ResponseEntity.status(HttpStatus.OK).body(stockService.getStockBySymbol(symbol));
	}

	@GetMapping("/getAllStocks")
	public ResponseEntity<List<StockDto>> getAllStocks() {
		return ResponseEntity.status(HttpStatus.OK).body(stockService.getAllStocks());
	}

	@DeleteMapping("/deleteStock/{symbol}")
	public ResponseEntity<StockDto> deteteStock(@Valid @PathVariable String symbol) {
		return ResponseEntity.status(HttpStatus.OK).body(stockService.deleteStock(symbol));
	}
}