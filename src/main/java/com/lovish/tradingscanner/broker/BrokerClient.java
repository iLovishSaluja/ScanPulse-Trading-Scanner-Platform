package com.lovish.tradingscanner.broker;

import com.lovish.tradingscanner.dto.*;
import java.util.*;
import com.lovish.tradingscanner.dto.*;

public interface BrokerClient {

	List<StockDataDto> fetchMarketData();

	ScriptSearchDto getEquityScript(String stockName);

	LtpResponseDto getLtp(String exchange, String tradingSymbol, String symbolToken);

	List<ScriptSearchDto> searchScrip(String keyword);

	boolean refreshSession();

	MarketQuoteResponseDto getMarketQuote(MarketQuoteRequestDto request);

	AngelCandleResponseDto getHistoricalCandles(AngelCandleRequestDto request);

	List<AngelInstrumentDto> downloadScripMaster();
}
