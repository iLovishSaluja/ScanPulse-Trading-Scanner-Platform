package com.lovish.tradingscanner.seeder;

import com.lovish.tradingscanner.entity.StockMaster;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.lovish.tradingscanner.repository.StockMasterRepository;
import com.lovish.tradingscanner.util.CsvReaderUtil;

@Component
public class StockMasterSeeder implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(StockMasterSeeder.class);

	private final StockMasterRepository repository;
	private final CsvReaderUtil csvReaderUtil;

	public StockMasterSeeder(StockMasterRepository repository, CsvReaderUtil csvReaderUtil) {

		this.repository = repository;
		this.csvReaderUtil = csvReaderUtil;
	}

	@Override
	public void run(String... args) {

		if (repository.count() > 0) {

			log.info("Stock Master data already exists. Skipping seeding.");
			return;
		}

		log.info("Starting Stock Master data seeding...");

		loadStockMaster();

		log.info("Stock Master data loaded successfully.");
	}

	private void loadStockMaster() {

		List<StockMaster> allStocks = new ArrayList<>();

		List<StockMaster> nseStocks = loadNseStocks();
		List<StockMaster> bseStocks = loadBseStocks();

		allStocks.addAll(nseStocks);
		allStocks.addAll(bseStocks);

		repository.saveAll(allStocks);
	}

	private List<StockMaster> loadNseStocks() {

		return csvReaderUtil.read("nse active equity stocks.csv", "NSE");
	}

	private List<StockMaster> loadBseStocks() {

		return csvReaderUtil.read("bse active equity stocks.csv", "BSE");
	}
}