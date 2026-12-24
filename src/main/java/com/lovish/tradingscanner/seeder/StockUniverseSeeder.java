package com.lovish.tradingscanner.seeder;

import com.lovish.tradingscanner.service.StockUniverseTokenSyncService;
import java.util.List;
import com.lovish.tradingscanner.entity.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import com.lovish.tradingscanner.repository.StockMasterRepository;
import com.lovish.tradingscanner.dto.StockInfo;
import com.lovish.tradingscanner.entity.StockUniverseEntity;
import com.lovish.tradingscanner.enums.StockUniverse;
import com.lovish.tradingscanner.repository.StockUniverseRepository;
import com.lovish.tradingscanner.util.UniverseCsvReader;

@Component
public class StockUniverseSeeder implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(StockUniverseSeeder.class);

	private final StockUniverseRepository stockUniverseRepository;
	private final UniverseCsvReader universeCsvReader;
	private final StockMasterRepository stockMasterRepository;
	private final StockUniverseTokenSyncService tokenSyncService;

	public StockUniverseSeeder(StockUniverseRepository stockUniverseRepository, UniverseCsvReader universeCsvReader,
			StockMasterRepository stockMasterRepository, StockUniverseTokenSyncService tokenSyncService) {

		this.stockUniverseRepository = stockUniverseRepository;
		this.universeCsvReader = universeCsvReader;
		this.stockMasterRepository = stockMasterRepository;
		this.tokenSyncService = tokenSyncService;
	}

	@Override
	public void run(String... args) {

		log.info("Starting stock universe loading and token synchronization.");

		loadUniverse(StockUniverse.NIFTY_50, "nifty 50.csv", "NSE");
		loadUniverse(StockUniverse.NIFTY_100, "nifty 100.csv", "NSE");
		loadUniverse(StockUniverse.NIFTY_200, "nifty 200.csv", "NSE");
		loadUniverse(StockUniverse.NIFTY_500, "nifty 500.csv", "NSE");

		loadUniverse(StockUniverse.NIFTY_MIDCAP_50, "nifty midcap 50.csv", "NSE");
		loadUniverse(StockUniverse.NIFTY_MIDCAP_100, "nifty midcap 100.csv", "NSE");
		loadUniverse(StockUniverse.NIFTY_MIDCAP_150, "nifty midcap 150.csv", "NSE");

		loadUniverse(StockUniverse.NIFTY_SMALLCAP_250, "nifty smallcap 250.csv", "NSE");
		loadUniverse(StockUniverse.NIFTY_SMALLMIDCAP_400, "nifty smallmidcap 400.csv", "NSE");
		loadUniverse(StockUniverse.NIFTY_MULTICAP_500, "nifty multicap 500.csv", "NSE");

		loadUniverse(StockUniverse.BSE_100, "bse 100.csv", "BSE");
		loadUniverse(StockUniverse.BSE_200, "bse 200.csv", "BSE");
		loadUniverse(StockUniverse.BSE_500, "bse 500.csv", "BSE");

		loadUniverse(StockUniverse.BANKNIFTY, "banknifty.csv", "NSE");
		loadUniverse(StockUniverse.FINNIFTY, "finnifty.csv", "NSE");

		loadCashUniverse();

		log.info("Stock universe loading and token synchronization completed.");
	}

	/**
	 * Loads a universe from its CSV file.
	 *
	 * If the universe already exists in MongoDB, it is updated. If it does not
	 * exist, a new document is created.
	 */
	private void loadUniverse(StockUniverse universe, String fileName, String exchange) {

		log.info("Loading universe: {} from {} ({})", universe, fileName, exchange);

		try {

			List<StockInfo> stocks = universeCsvReader.readUniverse(fileName, exchange);

			log.info("Read {} stocks for universe {}", stocks.size(), universe);

			/*
			 * Never overwrite an existing MongoDB universe with an empty result.
			 */
			if (stocks.isEmpty()) {

				log.warn("No stocks found for universe {}. Existing MongoDB data will not be overwritten.", universe);

				return;
			}

			/*
			 * Find existing universe or create a new one.
			 */
			StockUniverseEntity entity = stockUniverseRepository.findByUniverse(universe)
					.orElseGet(StockUniverseEntity::new);

			entity.setUniverse(universe);
			entity.setStocks(stocks);

			/*
			 * First save the universe stocks.
			 */
			stockUniverseRepository.save(entity);

			log.info("Universe {} saved/updated successfully with {} stocks.", universe, stocks.size());

			/*
			 * Now synchronize symbol tokens from StockMaster.
			 *
			 * Example: NSE:POWERGRID -> 14977 NSE:TITAN -> 3506
			 */
			try {

				tokenSyncService.syncUniverse(universe);

			} catch (Exception e) {

				/*
				 * Token-sync failure should not stop other universes from being loaded.
				 */
				log.error("Token synchronization failed for universe {}: {}", universe, e.getMessage(), e);
			}

		} catch (Exception e) {

			/*
			 * One bad universe should not crash the complete application startup.
			 */
			log.error("Failed to load universe {}. Reason: {}", universe, e.getMessage(), e);
		}
	}

	private void loadCashUniverse() {

		log.info("Loading CASH universe.");

		List<StockMaster> masterStocks = stockMasterRepository.findAll();

		log.info("Found {} StockMaster records.", masterStocks.size());

		List<StockInfo> cashStocks = masterStocks.stream()

				.filter(stock -> stock != null)

				// Only NSE and BSE
				.filter(stock -> stock.getExchange() != null
						&& (stock.getExchange().equalsIgnoreCase("NSE") || stock.getExchange().equalsIgnoreCase("BSE")))

				// Valid trading symbol
				.filter(stock -> stock.getTradingSymbol() != null && !stock.getTradingSymbol().isBlank())

				// Valid Angel symbol token = active/usable instrument
				.filter(stock -> stock.getSymbolToken() != null && !stock.getSymbolToken().isBlank())

				.map(stock -> {

					StockInfo info = new StockInfo();

					info.setExchange(stock.getExchange());
					info.setTradingSymbol(stock.getTradingSymbol());
					info.setSymbolToken(stock.getSymbolToken());
					info.setCompanyName(stock.getCompanyName());

					return info;
				})

				.toList();

		log.info("Valid CASH stocks identified: {}", cashStocks.size());

		if (cashStocks.isEmpty()) {
//
//			throw new RuntimeException(
//			        "CASH universe could not be created because no valid NSE/BSE stocks were found.");
			log.warn("No stock tokens yet. Skipping CASH universe.");
			return;
		}

		StockUniverseEntity entity = stockUniverseRepository.findByUniverse(StockUniverse.CASH)
				.orElse(new StockUniverseEntity());

		entity.setUniverse(StockUniverse.CASH);
		entity.setStocks(cashStocks);

		stockUniverseRepository.save(entity);

		log.info("CASH universe saved successfully with {} stocks.", cashStocks.size());
	}
}