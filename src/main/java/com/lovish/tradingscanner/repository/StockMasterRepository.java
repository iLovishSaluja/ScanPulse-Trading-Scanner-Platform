package com.lovish.tradingscanner.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.lovish.tradingscanner.entity.StockMaster;

public interface StockMasterRepository extends MongoRepository<StockMaster, String> {

	Optional<StockMaster> findByExchangeAndTradingSymbolIgnoreCase(String exchange, String tradingSymbol);

	Optional<StockMaster> findByExchangeAndCompanyNameIgnoreCase(String exchange, String companyName);

	List<StockMaster> findByExchangeAndTradingSymbolIn(String exchange, List<String> tradingSymbols);
}