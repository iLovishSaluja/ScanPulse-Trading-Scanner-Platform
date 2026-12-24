package com.lovish.tradingscanner.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.dto.StockInfo;
import com.lovish.tradingscanner.entity.StockMaster;
import com.lovish.tradingscanner.entity.StockUniverseEntity;
import com.lovish.tradingscanner.enums.StockUniverse;
import com.lovish.tradingscanner.repository.StockMasterRepository;
import com.lovish.tradingscanner.repository.StockUniverseRepository;

@Service
public class StockUniverseTokenSyncService {

	private static final Logger log = LoggerFactory.getLogger(StockUniverseTokenSyncService.class);

	/*
	 * Angel One saves NSE symbols with a series suffix, for example RELIANCE-EQ.
	 * The universe CSV files only contain the plain name, for example RELIANCE.
	 */
	private static final String[] NSE_SUFFIXES = { "-EQ", "-BE", "-BZ", "-SM", "-ST" };

	private final StockMasterRepository stockMasterRepository;
	private final StockUniverseRepository universeRepository;

	public StockUniverseTokenSyncService(StockMasterRepository stockMasterRepository,
			StockUniverseRepository universeRepository) {

		this.stockMasterRepository = stockMasterRepository;

		this.universeRepository = universeRepository;
	}

	public void syncUniverse(StockUniverse universe) {

		StockUniverseEntity entity = universeRepository.findByUniverse(universe)
				.orElseThrow(() -> new IllegalArgumentException("Universe not found: " + universe));

		List<StockInfo> stocks = entity.getStocks();

		if (stocks == null || stocks.isEmpty()) {

			log.warn("Universe is empty: {}", universe);

			return;
		}

		int updated = 0;
		int skipped = 0;

		for (StockInfo stock : stocks) {

			try {

				if (stock == null || stock.getTradingSymbol() == null || stock.getTradingSymbol().isBlank()) {

					skipped++;
					continue;
				}

				String exchange = stock.getExchange() == null ? null : stock.getExchange().trim().toUpperCase();

				if (exchange == null || exchange.isBlank()) {

					skipped++;
					continue;
				}

				String tradingSymbol = stock.getTradingSymbol().trim();

				Optional<StockMaster> master = findMaster(exchange, tradingSymbol);

				if (master.isEmpty()) {

					skipped++;

					log.debug("Stock master record not found, skipping sync: {}:{}", exchange, tradingSymbol);

					continue;
				}

				StockMaster masterStock = master.get();

				if (masterStock.getSymbolToken() == null || masterStock.getSymbolToken().isBlank()) {

					skipped++;
					continue;
				}

				stock.setExchange(masterStock.getExchange());

				stock.setTradingSymbol(masterStock.getTradingSymbol());

				stock.setSymbolToken(masterStock.getSymbolToken());

				if (masterStock.getCompanyName() != null && !masterStock.getCompanyName().isBlank()) {

					stock.setCompanyName(masterStock.getCompanyName());
				}

				updated++;

			} catch (Exception e) {

				skipped++;

				log.warn("Failed to synchronize stock: {}", e.getMessage());
			}
		}

		universeRepository.save(entity);

		log.info("Universe token synchronization completed | universe={} total={} updated={} skipped={}", universe,
				stocks.size(), updated, skipped);
	}

	/**
	 * Finds the stock master record. First tries the exact symbol, then (for NSE)
	 * the same symbol with Angel's series suffix, because the token update stores
	 * names like RELIANCE-EQ.
	 */
	private Optional<StockMaster> findMaster(String exchange, String tradingSymbol) {

		Optional<StockMaster> master = stockMasterRepository.findByExchangeAndTradingSymbolIgnoreCase(exchange,
				tradingSymbol);

		if (master.isPresent() || !"NSE".equals(exchange)) {

			return master;
		}

		for (String suffix : NSE_SUFFIXES) {

			master = stockMasterRepository.findByExchangeAndTradingSymbolIgnoreCase(exchange, tradingSymbol + suffix);

			if (master.isPresent()) {

				return master;
			}
		}

		return Optional.empty();
	}
}