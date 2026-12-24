package com.lovish.tradingscanner.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.lovish.tradingscanner.dto.StockInfo;

@Component
public class UniverseCsvReader {

	private static final Logger log = LoggerFactory.getLogger(UniverseCsvReader.class);

	public List<StockInfo> readUniverse(String fileName, String exchange) {

		List<StockInfo> stocks = new ArrayList<>();

		try {

			ClassPathResource resource = new ClassPathResource("stock-universe/" + fileName);

			InputStream inputStream = resource.getInputStream();

			BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

			// Skip CSV header
			reader.readLine();

			String line;

			while ((line = reader.readLine()) != null) {

				if (line.isBlank()) {
					continue;
				}

				String[] columns = line.split(",");

				if (columns.length == 0) {
					continue;
				}

				String tradingSymbol = columns[0].trim();

				if (tradingSymbol.isBlank()) {
					continue;
				}

				StockInfo stockInfo = new StockInfo();

				stockInfo.setExchange(exchange);
				stockInfo.setTradingSymbol(tradingSymbol);

				stocks.add(stockInfo);
			}

			reader.close();

		} catch (IOException e) {

			throw new RuntimeException("Unable to read Universe CSV : " + fileName, e);
		}

		log.info("Universe CSV loaded successfully: file={}, exchange={}, stocks={}", fileName, exchange,
				stocks.size());

		return stocks;
	}
}