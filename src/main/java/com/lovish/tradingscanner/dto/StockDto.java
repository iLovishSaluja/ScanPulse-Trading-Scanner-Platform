package com.lovish.tradingscanner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class StockDto {

    @NotBlank(message = "Stock symbol is required")
    @Size(max = 20, message = "Stock symbol cannot exceed 20 characters")
    private String stockSymbol;

    @NotBlank(message = "Stock name is required")
    @Size(max = 100, message = "Stock name cannot exceed 100 characters")
    private String stockName;

    @NotBlank(message = "Exchange is required")
    @Pattern(
        regexp = "NSE|BSE",
        message = "Exchange must be NSE or BSE"
    )
    private String exchange;

    public StockDto() {
    }

    public StockDto(String stockSymbol, String stockName, String exchange) {
        this.stockSymbol = stockSymbol;
        this.stockName = stockName;
        this.exchange = exchange;
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public void setStockSymbol(String stockSymbol) {
        this.stockSymbol = stockSymbol;
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName) {
        this.stockName = stockName;
    }

    public String getExchange() {
        return exchange;
    }

    public void setExchange(String exchange) {
        this.exchange = exchange;
    }
}