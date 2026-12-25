package com.lovish.tradingscanner.client;

import org.springframework.web.client.HttpClientErrorException;
import com.lovish.tradingscanner.exception.*;
import com.lovish.tradingscanner.service.*;
import com.lovish.tradingscanner.dto.*;
import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import com.lovish.tradingscanner.broker.*;
import com.lovish.tradingscanner.config.*;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import org.springframework.stereotype.Component;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

@Component
public class AngelApiClient {

	private static final Logger log = LoggerFactory.getLogger(AngelApiClient.class);
	private static final String INVALID_TOKEN = "INVALID_TOKEN";

	private final RestTemplate restTemplate;
	private final AngelSessionManager sessionManager;
	private final AngelProperties angelProperties;

	public AngelApiClient(RestTemplate restTemplate, AngelSessionManager sessionManager,
			AngelProperties angelProperties) {

		this.restTemplate = restTemplate;
		this.sessionManager = sessionManager;
		this.angelProperties = angelProperties;
	}

	public List<ScriptSearchDto> searchScrip(String keyword) {

		log.info("Searching : {}", keyword);

		SearchScriptRequest request = new SearchScriptRequest();
		request.setExchange("NSE");
		request.setSearchscrip(keyword.trim());

		int attempts = 0;

		while (attempts < 3) {

			try {

				HttpEntity<SearchScriptRequest> entity = new HttpEntity<>(request, buildHeaders());

				ResponseEntity<SearchScriptResponse> response = restTemplate.exchange(AngelApiConstants.SEARCH_API,
						HttpMethod.POST, entity, SearchScriptResponse.class);

				if (response == null) {
					log.warn("Null response for {}", keyword);
					return Collections.emptyList();
				}

				SearchScriptResponse body = response.getBody();

				if (body == null) {
					log.warn("Empty body for {}", keyword);
					return Collections.emptyList();
				}

				if (body.getData() == null || body.getData().isEmpty()) {
					log.warn("No scripts found for {}", keyword);
					return Collections.emptyList();
				}

				return body.getData();

			}

			// ----------- RATE LIMIT -----------
			catch (HttpClientErrorException.Forbidden e) {

				log.warn("403 Rate Limit for {}. Waiting 30 seconds...", keyword);

				try {
					Thread.sleep(30000);
				} catch (InterruptedException ignored) {
				}

				attempts++;
			}

			// ----------- OTHER API ERRORS -----------
			catch (Exception e) {

				log.warn("Search API failed for {} : {}", keyword, e.getMessage());

				attempts++;

				if (attempts == 1) {

					try {

						log.info("Attempting session recovery...");

						handleInvalidToken();

					} catch (Exception ex) {

						log.error("Session recovery failed : {}", ex.getMessage());

					}

				}

				try {
					Thread.sleep(3000);
				} catch (InterruptedException ignored) {
				}

			}

		}

		log.warn("Search permanently failed for {}", keyword);

		return Collections.emptyList();

	}

	public LtpResponseDto getLtp(String exchange, String tradingSymbol, String symbolToken) {
		log.debug("Fetching LTP for Exchange: {}, Symbol: {}, Token: {}", exchange, tradingSymbol, symbolToken);

		LtpRequestDto request = new LtpRequestDto(exchange, tradingSymbol, symbolToken);

		HttpEntity<LtpRequestDto> entity = new HttpEntity<>(request, buildHeaders());

		try {
			ResponseEntity<LtpResponseDto> response = restTemplate.exchange(AngelApiConstants.LTP_API, HttpMethod.POST,
					entity, LtpResponseDto.class);

			if (response.getBody() == null) {
				throw new MarketDataUnavailableException("Empty LTP response received from Angel API.");
			}

			return response.getBody();

		} catch (Exception e) {
			log.warn("LTP request failed for symbol '{}'. Attempting session recovery: {}", tradingSymbol,
					e.getMessage());

			handleInvalidToken();

			entity = new HttpEntity<>(request, buildHeaders());

			ResponseEntity<LtpResponseDto> retry = restTemplate.exchange(AngelApiConstants.LTP_API, HttpMethod.POST,
					entity, LtpResponseDto.class);

			if (retry.getBody() == null) {
				throw new MarketDataUnavailableException("Empty LTP response received from Angel API after retry.");
			}

			return retry.getBody();
		}
	}

	public boolean refreshSession() {
		log.info("Attempting session refresh using current session manager state");

		RefreshSessionRequest request = new RefreshSessionRequest(sessionManager.getRefreshToken());

		HttpEntity<RefreshSessionRequest> entity = new HttpEntity<>(request, buildHeaders());

		ResponseEntity<RefreshSessionResponse> response = restTemplate.exchange(AngelApiConstants.REFRESH_API,
				HttpMethod.POST, entity, RefreshSessionResponse.class);

		RefreshSessionResponse body = response.getBody();

		if (body == null || !body.isStatus()) {
			log.warn("Session refresh API call returned failed status or empty body");
			return false;
		}

		RefreshSessionData data = body.getData();

		sessionManager.setJwtToken(data.getJwtToken());
		sessionManager.setRefreshToken(data.getRefreshToken());
		sessionManager.setFeedToken(data.getFeedToken());

		log.info("Session successfully refreshed");
		return true;
	}

	public MarketQuoteResponseDto getMarketQuote(MarketQuoteRequestDto request) {
		log.debug("Fetching Market Quote with request: {}", request);

		HttpEntity<MarketQuoteRequestDto> entity = new HttpEntity<>(request, buildHeaders());

		try {
			ResponseEntity<MarketQuoteResponseDto> response = restTemplate.exchange(AngelApiConstants.QUOTE_API,
					HttpMethod.POST, entity, MarketQuoteResponseDto.class);

			return response.getBody();

		} catch (Exception e) {
			log.warn("Market Quote request failed. Attempting session recovery: {}", e.getMessage());

			handleInvalidToken();

			entity = new HttpEntity<>(request, buildHeaders());

			ResponseEntity<MarketQuoteResponseDto> retry = restTemplate.exchange(AngelApiConstants.QUOTE_API,
					HttpMethod.POST, entity, MarketQuoteResponseDto.class);

			return retry.getBody();
		}
	}

	@SuppressWarnings("unchecked")
	public AngelCandleResponseDto getHistoricalCandles(AngelCandleRequestDto request) {

		if (request == null) {
			throw new BrokerApiException("Historical candle request cannot be null.");
		}

		if (request.getExchange() == null || request.getExchange().isBlank()) {

			throw new BrokerApiException("Exchange cannot be empty.");
		}

		if (request.getSymboltoken() == null || request.getSymboltoken().isBlank()) {

			throw new BrokerApiException("Symbol token cannot be empty.");
		}

		if (request.getInterval() == null || request.getInterval().isBlank()) {

			throw new BrokerApiException("Candle interval cannot be empty.");
		}

		log.info("Historical Candle Request | exchange={} token={} interval={} from={} to={}", request.getExchange(),
				request.getSymboltoken(), request.getInterval(), request.getFromdate(), request.getTodate());

		HttpEntity<AngelCandleRequestDto> entity = new HttpEntity<>(request, buildHeaders());

		try {

			ResponseEntity<Map> response = sendCandleRequest(entity);

			return mapCandleResponse(response.getBody());

		} catch (HttpClientErrorException e) {

			int status = e.getStatusCode().value();

			log.error("Angel candle API HTTP error {} | request={} | body={}", status, request,
					e.getResponseBodyAsString());

			// --------------------------------------------------
			// SESSION EXPIRED
			// --------------------------------------------------

			if (status == 401) {

				log.warn("Angel session expired. Recovering...");

				handleInvalidToken();

				HttpEntity<AngelCandleRequestDto> retryEntity = new HttpEntity<>(request, buildHeaders());

				ResponseEntity<Map> retry = sendCandleRequest(retryEntity);

				return mapCandleResponse(retry.getBody());
			}

			// --------------------------------------------------
			// INVALID REQUEST / SYMBOL / TOKEN
			// --------------------------------------------------

			if (status == 400) {

				throw new BrokerApiException("Angel rejected candle request for exchange=" + request.getExchange()
						+ ", token=" + request.getSymboltoken());
			}

			if (status == 403) {

				String body = e.getResponseBodyAsString();

				log.warn("Angel candle API rate limit reached. Waiting before retry. " + "exchange={} token={} body={}",
						request.getExchange(), request.getSymboltoken(), body);

				try {
					Thread.sleep(3000);
				} catch (InterruptedException ex) {
					Thread.currentThread().interrupt();
					throw new BrokerApiException("Interrupted while waiting for Angel API rate limit.");
				}

				HttpEntity<AngelCandleRequestDto> retryEntity = new HttpEntity<>(request, buildHeaders());

				ResponseEntity<Map> retry = sendCandleRequest(retryEntity);

				return mapCandleResponse(retry.getBody());
			}

			// --------------------------------------------------
			// OTHER BROKER ERRORS
			// --------------------------------------------------

			throw new BrokerApiException("Angel candle API failed with HTTP " + status);

		} catch (BrokerApiException e) {

			// AG8001 = expired/invalid session
			if (INVALID_TOKEN.equals(e.getMessage())) {

				log.warn("Angel session expired (AG8001). Recovering...");

				handleInvalidToken();

				HttpEntity<AngelCandleRequestDto> retryEntity = new HttpEntity<>(request, buildHeaders());

				ResponseEntity<Map> retry = sendCandleRequest(retryEntity);

				return mapCandleResponse(retry.getBody());
			}

			throw e;

		} catch (Exception e) {

			log.error("Unexpected error while fetching candles | request={}", request, e);

			throw new BrokerApiException("Unexpected Angel candle API error.");
		}
	}

	// Angel One rejects fast requests with 403, so keep a gap between candle calls
	private static final long CANDLE_GAP_MS = 1100;
	private static final int MAX_CANDLE_ATTEMPTS = 5;

	private long lastCandleCall;

	private synchronized ResponseEntity<Map> sendCandleRequest(HttpEntity<AngelCandleRequestDto> entity) {

		for (int attempt = 1;; attempt++) {

			pause(lastCandleCall + CANDLE_GAP_MS - System.currentTimeMillis());
			lastCandleCall = System.currentTimeMillis();

			try {
				return restTemplate.exchange(AngelApiConstants.CANDLE_API, HttpMethod.POST, entity, Map.class);
			} catch (HttpClientErrorException ex) {

				boolean rateLimited = ex.getResponseBodyAsString().contains("exceeding access rate");

				if (!rateLimited || attempt >= MAX_CANDLE_ATTEMPTS) {
					throw ex;
				}

				log.warn("Angel rate limit, retrying. attempt={}", attempt);
				pause(attempt * 2000L);
			}
		}
	}

	private void pause(long millis) {

		if (millis <= 0) {
			return;
		}

		try {
			Thread.sleep(millis);
		} catch (InterruptedException ex) {
			Thread.currentThread().interrupt();
			throw new BrokerApiException("Interrupted while waiting for Angel API rate limit.");
		}
	}

	private HttpHeaders buildHeaders() {
		HttpHeaders headers = new HttpHeaders();

		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Accept", "application/json");

		log.info("Using JWT Length : {}",
				sessionManager.getJwtToken() == null ? 0 : sessionManager.getJwtToken().length());
		headers.setBearerAuth(sessionManager.getJwtToken());

		headers.set("X-PrivateKey", angelProperties.getApiKey());
		headers.set("X-UserType", "USER");
		headers.set("X-SourceID", "WEB");

		headers.set("X-ClientLocalIP", "127.0.0.1");
		headers.set("X-ClientPublicIP", "127.0.0.1");
		headers.set("X-MACAddress", "00:00:00:00:00:00");
		headers.set("User-Agent", "Mozilla/5.0");

		return headers;
	}

	private synchronized void handleInvalidToken() {

		System.out.println(">>> handleInvalidToken() entered");
		log.info("Session invalid/expired. Initiating session recovery...");

		try {

			boolean refreshed = refreshSession();

			if (refreshed) {

				log.info("Session successfully renewed via refresh token.");
				return;
			}

			log.warn("Refresh token failed. Trying fresh login...");

		} catch (Exception e) {

			log.warn("Refresh failed: {}. Performing fresh login...", e.getMessage());

		}

		try {

			log.info("Performing fresh login...");

			sessionManager.login();

			log.info("Fresh login successful.");

		} catch (Exception e) {

			log.error("Fresh login failed.", e);

			throw new RuntimeException("Unable to recover Angel session", e);

		}

	}

	@SuppressWarnings("unchecked")
	private AngelCandleResponseDto mapCandleResponse(Map body) {

		if (body == null) {

			throw new MarketDataUnavailableException("Empty candle response from Angel.");
		}

		log.debug("Angel candle response received.");

		Object successObject = body.get("success");

		if (Boolean.FALSE.equals(successObject)) {

			String errorCode = body.get("errorCode") == null ? null : body.get("errorCode").toString();

			String message = body.get("message") == null ? "Unknown Angel error" : body.get("message").toString();

			log.warn("Angel candle API failed | errorCode={} | message={}", errorCode, message);

			if ("AG8001".equalsIgnoreCase(errorCode)) {

				throw new BrokerApiException(INVALID_TOKEN);
			}

			throw new BrokerApiException(
					"Angel candle API failed | " + "errorCode=" + errorCode + " | message=" + message);
		}

		Object dataObject = body.get("data");

		if (!(dataObject instanceof List<?> rawCandles) || rawCandles.isEmpty()) {

			throw new HistoricalDataNotFoundException("No candle data returned from Angel.");
		}

		List<AngelCandleDto> candleList = new ArrayList<>();

		for (Object raw : rawCandles) {

			try {

				if (!(raw instanceof List<?> candle) || candle.size() < 6) {

					continue;
				}

				String date = String.valueOf(candle.get(0));

				double open = Double.parseDouble(String.valueOf(candle.get(1)));

				double high = Double.parseDouble(String.valueOf(candle.get(2)));

				double low = Double.parseDouble(String.valueOf(candle.get(3)));

				double close = Double.parseDouble(String.valueOf(candle.get(4)));

				long volume = Long.parseLong(String.valueOf(candle.get(5)));

				candleList.add(new AngelCandleDto(date, open, high, low, close, volume));

			} catch (Exception ex) {

				log.warn("Skipping malformed candle: {}", raw);
			}
		}

		if (candleList.isEmpty()) {

			throw new HistoricalDataNotFoundException("Angel returned no usable candles.");
		}

		AngelCandleResponseDto result = new AngelCandleResponseDto();

		Object statusObject = body.get("status");

		result.setStatus(statusObject instanceof Boolean && (Boolean) statusObject);

		result.setMessage(body.get("message") == null ? null : body.get("message").toString());

		result.setErrorcode(body.get("errorcode") == null ? null : body.get("errorcode").toString());

		result.setData(candleList);

		return result;
	}

	public List<AngelInstrumentDto> downloadScripMaster() {

		log.info("Downloading Angel Scrip Master...");

		try {

			ResponseEntity<List<AngelInstrumentDto>> response = restTemplate.exchange(
					AngelApiConstants.SCRIP_MASTER_API, HttpMethod.GET, null,
					new ParameterizedTypeReference<List<AngelInstrumentDto>>() {
					});

			if (response.getBody() == null || response.getBody().isEmpty()) {

				log.warn("Angel Scrip Master returned no data.");

				return Collections.emptyList();
			}

			log.info("Scrip Master downloaded successfully. Total instruments = {}", response.getBody().size());

			return response.getBody();

		} catch (Exception e) {

			log.error("Failed to download Angel Scrip Master", e);

			throw new RuntimeException("Unable to download Angel Scrip Master", e);
		}
	}
}