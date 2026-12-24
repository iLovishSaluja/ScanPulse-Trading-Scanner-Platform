//
//package com.lovish.tradingscanner.service;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Service;
//
//import com.lovish.tradingscanner.broker.AngelBrokerClient;
//import com.lovish.tradingscanner.dto.AngelInstrumentDto;
//import com.lovish.tradingscanner.entity.StockMaster;
//import com.lovish.tradingscanner.repository.StockMasterRepository;
//
//@Service
//public class StockTokenUpdater {
//
//	private static final Logger log = LoggerFactory.getLogger(StockTokenUpdater.class);
//
//	private final StockMasterRepository repository;
//	private final AngelBrokerClient angelBrokerClient;
//
//	public StockTokenUpdater(StockMasterRepository repository, AngelBrokerClient angelBrokerClient) {
//
//		this.repository = repository;
//		this.angelBrokerClient = angelBrokerClient;
//	}
//
//	public void updateTokens() {
//
//		log.info("Starting stock token update.");
//
//		// ==================================================
//		// 1. DOWNLOAD ANGEL MASTER
//		// ==================================================
//
//		List<AngelInstrumentDto> instruments = angelBrokerClient.downloadScripMaster();
//
//		if (instruments == null || instruments.isEmpty()) {
//
//			log.error("Angel Scrip Master is empty. Stock token update aborted.");
//			return;
//		}
//
//		log.info("Angel Scrip Master downloaded successfully | instruments={}", instruments.size());
//
//		// ==================================================
//		// 2. BUILD NSE + BSE MAPS
//		// ==================================================
//
//		Map<String, AngelInstrumentDto> nseMap = new HashMap<>();
//		Map<String, AngelInstrumentDto> bseMap = new HashMap<>();
//
//		int nseCount = 0;
//		int bseCount = 0;
//
//		for (AngelInstrumentDto instrument : instruments) {
//
//			if (instrument == null) {
//				continue;
//			}
//
//			String exchange = clean(instrument.getExchange());
//			String symbol = clean(instrument.getSymbol());
//			String token = clean(instrument.getToken());
//
//			if (exchange.isEmpty() || symbol.isEmpty() || token.isEmpty()) {
//
//				continue;
//			}
//
//			/*
//			 * We intentionally DO NOT require "-EQ".
//			 *
//			 * We keep both NSE and BSE equity-like records.
//			 */
//
//			if ("NSE".equals(exchange)) {
//
//				String key = normalizeSymbol(symbol);
//
//				if (!key.isEmpty()) {
//
//					nseMap.putIfAbsent(key, instrument);
//					nseCount++;
//				}
//			}
//
//			else if ("BSE".equals(exchange)) {
//
//				String key = normalizeSymbol(symbol);
//
//				if (!key.isEmpty()) {
//
//					bseMap.putIfAbsent(key, instrument);
//					bseCount++;
//				}
//			}
//		}
//
//		log.info(
//				"Angel instrument maps built | NSE instruments={} | BSE instruments={} | unique NSE symbols={} | unique BSE symbols={}",
//				nseCount, bseCount, nseMap.size(), bseMap.size());
//
//		// ==================================================
//		// 3. LOAD MONGODB STOCKS
//		// ==================================================
//
//		List<StockMaster> stocks = repository.findAll();
//
//		log.info("Loaded StockMaster records from MongoDB | total={}", stocks.size());
//
//		// ==================================================
//		// TEST ONLY
//		// Change 50 -> remove limit when final run
//		// ==================================================
//
//		stocks = stocks.stream()
//				.filter(stock -> stock != null && (stock.getSymbolToken() == null || stock.getSymbolToken().isBlank()))
//				// .limit(100).toList();
//				.toList();
//
//		log.info("Stocks selected for token update | count={}", stocks.size());
//
//		// ==================================================
//		// 4. COUNTERS
//		// ==================================================
//
//		int success = 0;
//		int nseSuccess = 0;
//		int bseSuccess = 0;
//		int skipped = 0;
//		int failed = 0;
//
//		// ==================================================
//		// 5. PROCESS EACH STOCK
//		// ==================================================
//
//		for (StockMaster stock : stocks) {
//
//			if (stock == null) {
//				skipped++;
//				continue;
//			}
//
//			String originalSymbol = clean(stock.getTradingSymbol());
//			String companyName = clean(stock.getCompanyName());
//
//			try {
//
//				if (originalSymbol.isEmpty() && companyName.isEmpty()) {
//
//					log.debug("Skipping stock with empty symbol and company name.");
//
//					skipped++;
//					continue;
//				}
//
//				AngelInstrumentDto match = null;
//
//				// ==================================================
//				// A. NSE SYMBOL MATCH
//				// ==================================================
//
//				match = findBySymbol(nseMap, originalSymbol);
//
//				if (match != null) {
//
//					log.debug("NSE symbol match found | stock={} | angelSymbol={}", originalSymbol, match.getSymbol());
//				}
//
//				// ==================================================
//				// B. BSE SYMBOL MATCH
//				// ==================================================
//
//				if (match == null) {
//
//					match = findBySymbol(bseMap, originalSymbol);
//
//					if (match != null) {
//
//						log.debug("BSE symbol match found | stock={} | angelSymbol={}", originalSymbol,
//								match.getSymbol());
//					}
//				}
//
//				// ==================================================
//				// C. NSE COMPANY NAME MATCH
//				// ==================================================
//
//				if (match == null && !companyName.isEmpty()) {
//
//					match = findByCompanyName(nseMap, companyName);
//
//					if (match != null) {
//
//						log.debug("NSE company name match found | company={} | angelSymbol={}", companyName,
//								match.getSymbol());
//					}
//				}
//
//				// ==================================================
//				// D. BSE COMPANY NAME MATCH
//				// ==================================================
//
//				if (match == null && !companyName.isEmpty()) {
//
//					match = findByCompanyName(bseMap, companyName);
//
//					if (match != null) {
//
//						log.debug("BSE company name match found | company={} | angelSymbol={}", companyName,
//								match.getSymbol());
//					}
//				}
//
//				// ==================================================
//				// NO MATCH
//				// ==================================================
//
//				if (match == null) {
//
//					log.debug("No NSE/BSE instrument match found | symbol={} | company={}", originalSymbol,
//							companyName);
//
//					skipped++;
//					continue;
//				}
//
//				// ==================================================
//				// VALIDATE MATCH
//				// ==================================================
//
//				String exchange = clean(match.getExchange());
//
//				String tradingSymbol = clean(match.getSymbol());
//
//				String token = clean(match.getToken());
//
//				if (exchange.isEmpty() || tradingSymbol.isEmpty() || token.isEmpty()) {
//
//					log.warn("Skipping invalid Angel instrument match | symbol={}", originalSymbol);
//
//					skipped++;
//					continue;
//				}
//
//				// ==================================================
//				// SAVE ANGEL DATA
//				// ==================================================
//
//				stock.setExchange(exchange);
//				stock.setTradingSymbol(tradingSymbol);
//				stock.setSymbolToken(token);
//
//				if (stock.getCompanyName() == null || stock.getCompanyName().isBlank()) {
//
//					if (match.getName() != null && !match.getName().isBlank()) {
//
//						stock.setCompanyName(match.getName().trim());
//					}
//				}
//
//				repository.save(stock);
//
//				success++;
//
//				if ("NSE".equalsIgnoreCase(exchange)) {
//					nseSuccess++;
//				}
//
//				if ("BSE".equalsIgnoreCase(exchange)) {
//					bseSuccess++;
//				}
//
//				log.debug("Stock token updated | originalSymbol={} | exchange={} | tradingSymbol={} | token={}",
//						originalSymbol, exchange, tradingSymbol, token);
//
//			} catch (Exception e) {
//
//				failed++;
//
//				log.error("Failed to update stock token | symbol={} | reason={}", originalSymbol, e.getMessage(), e);
//			}
//		}
//
//		// ==================================================
//		// 6. FINAL SUMMARY
//		// ==================================================
//
//		log.info(
//				"Stock token update completed | masterInstruments={} | uniqueNSE={} | uniqueBSE={} | mongoTotal={} | processed={} | success={} | nseSuccess={} | bseSuccess={} | skipped={} | failed={}",
//				instruments.size(), nseMap.size(), bseMap.size(), repository.count(), stocks.size(), success,
//				nseSuccess, bseSuccess, skipped, failed);
//	}
//
//	// ======================================================
//	// SYMBOL MATCH
//	// ======================================================
//
//	private AngelInstrumentDto findBySymbol(Map<String, AngelInstrumentDto> map, String symbol) {
//
//		if (symbol == null || symbol.isBlank()) {
//			return null;
//		}
//
//		String normalized = normalizeSymbol(symbol);
//
//		if (normalized.isEmpty()) {
//			return null;
//		}
//
//		return map.get(normalized);
//	}
//
//	// ======================================================
//	// COMPANY NAME MATCH
//	// ======================================================
//
//	private AngelInstrumentDto findByCompanyName(Map<String, AngelInstrumentDto> map, String companyName) {
//
//		String normalizedName = normalizeCompanyName(companyName);
//
//		if (normalizedName.isEmpty()) {
//			return null;
//		}
//
//		AngelInstrumentDto exactMatch = null;
//
//		for (AngelInstrumentDto instrument : map.values()) {
//
//			if (instrument == null) {
//				continue;
//			}
//
//			String angelName = normalizeCompanyName(instrument.getName());
//
//			if (angelName.isEmpty()) {
//				continue;
//			}
//
//			// Exact normalized company name
//			if (angelName.equals(normalizedName)) {
//
//				exactMatch = instrument;
//				break;
//			}
//		}
//
//		return exactMatch;
//	}
//
//	// ======================================================
//	// SYMBOL NORMALIZATION
//	// ======================================================
//
//	private String normalizeSymbol(String symbol) {
//
//		if (symbol == null) {
//			return "";
//		}
//
//		String value = symbol.trim().toUpperCase();
//
//		/*
//		 * Remove Angel's NSE EQ suffix for comparison.
//		 *
//		 * ASHIKAG-EQ -> ASHIKAG
//		 *
//		 * But the ACTUAL Angel symbol is saved unchanged.
//		 */
//
//		if (value.endsWith("-EQ")) {
//
//			value = value.substring(0, value.length() - 3);
//		}
//
//		// Remove BSE/NSE formatting characters
//		value = value.replaceAll("[^A-Z0-9]", "");
//
//		return value;
//	}
//
//	// ======================================================
//	// COMPANY NAME NORMALIZATION
//	// ======================================================
//
//	private String normalizeCompanyName(String name) {
//
//		if (name == null) {
//			return "";
//		}
//
//		String value = name.trim().toUpperCase();
//
//		// Remove common company suffixes
//		value = value.replace("LIMITED", "");
//
//		value = value.replace("LTD", "");
//
//		value = value.replace("LTD.", "");
//
//		value = value.replace("PRIVATE", "");
//
//		value = value.replace("PVT", "");
//
//		value = value.replace("PVT.", "");
//
//		value = value.replace("LIMITED.", "");
//
//		// Keep only letters and numbers
//		value = value.replaceAll("[^A-Z0-9]", "");
//
//		return value;
//	}
//
//	// ======================================================
//	// STRING CLEAN
//	// ======================================================
//
//	private String clean(String value) {
//
//		if (value == null) {
//			return "";
//		}
//
//		return value.trim();
//	}
//}
package com.lovish.tradingscanner.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.lovish.tradingscanner.broker.AngelBrokerClient;
import com.lovish.tradingscanner.dto.AngelInstrumentDto;
import com.lovish.tradingscanner.entity.StockMaster;
import com.lovish.tradingscanner.repository.StockMasterRepository;

@Service
public class StockTokenUpdater {

	private static final Logger log = LoggerFactory.getLogger(StockTokenUpdater.class);

	private final StockMasterRepository repository;
	private final AngelBrokerClient angelBrokerClient;

	public StockTokenUpdater(StockMasterRepository repository, AngelBrokerClient angelBrokerClient) {

		this.repository = repository;
		this.angelBrokerClient = angelBrokerClient;
	}

	public void updateTokens() {

		log.info("Starting stock token update.");

		// 1. DOWNLOAD ANGEL MASTER
		List<AngelInstrumentDto> instruments = angelBrokerClient.downloadScripMaster();

		if (instruments == null || instruments.isEmpty()) {

			log.error("Angel Scrip Master is empty. Stock token update aborted.");
			return;
		}

		log.info("Angel Scrip Master downloaded successfully | instruments={}", instruments.size());

		// 2. BUILD NSE + BSE MAPS
		Map<String, AngelInstrumentDto> nseMap = new HashMap<>();
		Map<String, AngelInstrumentDto> bseMap = new HashMap<>();

		for (AngelInstrumentDto instrument : instruments) {

			if (instrument == null) {
				continue;
			}

			String exchange = clean(instrument.getExchange());
			String symbol = clean(instrument.getSymbol());
			String token = clean(instrument.getToken());

			if (exchange.isEmpty() || symbol.isEmpty() || token.isEmpty()) {
				continue;
			}

			String key = normalizeSymbol(symbol);

			if (key.isEmpty()) {
				continue;
			}

			if ("NSE".equals(exchange)) {

				nseMap.putIfAbsent(key, instrument);

			} else if ("BSE".equals(exchange)) {

				bseMap.putIfAbsent(key, instrument);
			}
		}

		log.info("Angel instrument maps built | unique NSE symbols={} | unique BSE symbols={}", nseMap.size(),
				bseMap.size());

		// 3. LOAD MONGODB STOCKS (only those without a token)
		List<StockMaster> stocks = repository.findAll();

		log.info("Loaded StockMaster records from MongoDB | total={}", stocks.size());

		stocks = stocks.stream()
				.filter(stock -> stock != null && (stock.getSymbolToken() == null || stock.getSymbolToken().isBlank()))
				.toList();

		log.info("Stocks selected for token update | count={}", stocks.size());

		// 4. COUNTERS
		int success = 0;
		int nseSuccess = 0;
		int bseSuccess = 0;
		int skipped = 0;
		int failed = 0;

		// 5. PROCESS EACH STOCK (match only on the stock's OWN exchange)
		for (StockMaster stock : stocks) {

			String originalSymbol = clean(stock.getTradingSymbol());
			String companyName = clean(stock.getCompanyName());
			String ownExchange = clean(stock.getExchange()).toUpperCase();

			try {

				if (originalSymbol.isEmpty() && companyName.isEmpty()) {

					skipped++;
					continue;
				}

				Map<String, AngelInstrumentDto> ownMap = "BSE".equals(ownExchange) ? bseMap : nseMap;

				AngelInstrumentDto match = findBySymbol(ownMap, originalSymbol);

				if (match == null && !companyName.isEmpty()) {

					match = findByCompanyName(ownMap, companyName);
				}

				if (match == null) {

					skipped++;
					continue;
				}

				String exchange = clean(match.getExchange());
				String tradingSymbol = clean(match.getSymbol());
				String token = clean(match.getToken());

				if (exchange.isEmpty() || tradingSymbol.isEmpty() || token.isEmpty()) {

					skipped++;
					continue;
				}

				stock.setExchange(exchange);
				stock.setTradingSymbol(tradingSymbol);
				stock.setSymbolToken(token);

				if (stock.getCompanyName() == null || stock.getCompanyName().isBlank()) {

					if (match.getName() != null && !match.getName().isBlank()) {

						stock.setCompanyName(match.getName().trim());
					}
				}

				repository.save(stock);

				success++;

				if ("NSE".equalsIgnoreCase(exchange)) {
					nseSuccess++;
				}

				if ("BSE".equalsIgnoreCase(exchange)) {
					bseSuccess++;
				}

			} catch (Exception e) {

				failed++;

				log.error("Failed to update stock token | symbol={} | reason={}", originalSymbol, e.getMessage(), e);
			}
		}

		// 6. FINAL SUMMARY
		log.info(
				"Stock token update completed | uniqueNSE={} | uniqueBSE={} | mongoTotal={} | processed={} | success={} | nseSuccess={} | bseSuccess={} | skipped={} | failed={}",
				nseMap.size(), bseMap.size(), repository.count(), stocks.size(), success, nseSuccess, bseSuccess,
				skipped, failed);
	}

	private AngelInstrumentDto findBySymbol(Map<String, AngelInstrumentDto> map, String symbol) {

		if (symbol == null || symbol.isBlank()) {
			return null;
		}

		String normalized = normalizeSymbol(symbol);

		if (normalized.isEmpty()) {
			return null;
		}

		return map.get(normalized);
	}

	private AngelInstrumentDto findByCompanyName(Map<String, AngelInstrumentDto> map, String companyName) {

		String normalizedName = normalizeCompanyName(companyName);

		if (normalizedName.isEmpty()) {
			return null;
		}

		for (AngelInstrumentDto instrument : map.values()) {

			if (instrument == null) {
				continue;
			}

			String angelName = normalizeCompanyName(instrument.getName());

			if (!angelName.isEmpty() && angelName.equals(normalizedName)) {

				return instrument;
			}
		}

		return null;
	}

	private String normalizeSymbol(String symbol) {

		if (symbol == null) {
			return "";
		}

		String value = symbol.trim().toUpperCase();

		if (value.endsWith("-EQ")) {

			value = value.substring(0, value.length() - 3);
		}

		return value.replaceAll("[^A-Z0-9]", "");
	}

	private String normalizeCompanyName(String name) {

		if (name == null) {
			return "";
		}

		String value = name.trim().toUpperCase();

		value = value.replace("LIMITED", "");
		value = value.replace("LTD", "");
		value = value.replace("PRIVATE", "");
		value = value.replace("PVT", "");

		return value.replaceAll("[^A-Z0-9]", "");
	}

	private String clean(String value) {

		if (value == null) {
			return "";
		}

		return value.trim();
	}
}
