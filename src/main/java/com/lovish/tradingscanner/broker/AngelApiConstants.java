package com.lovish.tradingscanner.broker;

public class AngelApiConstants {

	public static final String BASE_URL = "https://apiconnect.angelone.in";

	public static final String CANDLE_API = BASE_URL + "/rest/secure/angelbroking/historical/v1/getCandleData";

	public static final String LTP_API = BASE_URL + "/rest/secure/angelbroking/order/v1/getLtpData";

	public static final String QUOTE_API = BASE_URL + "/rest/secure/angelbroking/market/v1/quote";

	public static final String SEARCH_API = BASE_URL + "/rest/secure/angelbroking/order/v1/searchScrip";

	public static final String REFRESH_API = BASE_URL + "/rest/auth/angelbroking/jwt/v1/generateTokens";

	public static final String SCRIP_MASTER_API = "https://margincalculator.angelbroking.com/OpenAPI_File/files/OpenAPIScripMaster.json";
}
