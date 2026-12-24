package com.lovish.tradingscanner.util;

import com.lovish.tradingscanner.broker.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import com.lovish.tradingscanner.dto.*;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import com.lovish.tradingscanner.entity.StockMaster;

@Component
public class CsvReaderUtil {

	private final AngelBrokerClient angelBrokerClient;

	public CsvReaderUtil(AngelBrokerClient angelBrokerClient) {
		this.angelBrokerClient = angelBrokerClient;
	}

	public List<StockMaster> read(String fileName, String exchange) {

		List<StockMaster> stocks = new ArrayList<>();

		try {

			ClassPathResource resource = new ClassPathResource("stock-master/" + fileName);

			InputStream inputStream = resource.getInputStream();

			BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));

			String line;

			// Skip Header
			reader.readLine();

			while ((line = reader.readLine()) != null) {

				if (line.isBlank()) {
					continue;
				}

				String[] columns = line.split(",");

				if (columns.length < 2) {
					continue;
				}

				StockMaster stock = new StockMaster();

				stock.setExchange(exchange);
				stock.setTradingSymbol(columns[0].trim());
				stock.setCompanyName(columns[1].trim());

				stock.setSymbolToken(null);
				stocks.add(stock);
			}

			reader.close();

		} catch (IOException e) {

			throw new RuntimeException("Unable to read CSV : " + fileName, e);
		}

		return stocks;
	}
}