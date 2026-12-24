// These string values must match the backend enums / ConditionEvaluatorImpl exactly.

export const UNIVERSES = [
  { value: "CASH", label: "CASH — All Stocks (7,295)" },
  { value: "NIFTY_50", label: "NIFTY 50" },
  { value: "NIFTY_100", label: "NIFTY 100" },
  { value: "NIFTY_200", label: "NIFTY 200" },
  { value: "NIFTY_500", label: "NIFTY 500" },
  { value: "NIFTY_MIDCAP_50", label: "NIFTY Midcap 50" },
  { value: "NIFTY_MIDCAP_100", label: "NIFTY Midcap 100" },
  { value: "NIFTY_MIDCAP_150", label: "NIFTY Midcap 150" },
  { value: "NIFTY_SMALLCAP_250", label: "NIFTY Smallcap 250" },
  { value: "NIFTY_SMALLMIDCAP_400", label: "NIFTY SmallMidcap 400" },
  { value: "NIFTY_MULTICAP_500", label: "NIFTY Multicap 500" },
  { value: "BSE_100", label: "BSE 100" },
  { value: "BSE_200", label: "BSE 200" },
  { value: "BSE_500", label: "BSE 500" },
  { value: "BANKNIFTY", label: "Bank Nifty" },
  { value: "FINNIFTY", label: "Fin Nifty" },
];

export const CONDITION_MATCH_TYPES = [
  { value: "ALL", label: "Match ALL conditions" },
  { value: "ANY", label: "Match ANY condition" },
];

export const TIMEFRAMES = [
  { value: "ONE_MINUTE", label: "1 Minute" },
  { value: "THREE_MINUTE", label: "3 Minutes" },
  { value: "FIVE_MINUTE", label: "5 Minutes" },
  { value: "FIFTEEN_MINUTE", label: "15 Minutes" },
  { value: "THIRTY_MINUTE", label: "30 Minutes" },
  { value: "ONE_HOUR", label: "1 Hour" },
  { value: "FOUR_HOUR", label: "4 Hours" },
  { value: "ONE_DAY", label: "1 Day" },
  { value: "ONE_WEEK", label: "1 Week" },
  { value: "ONE_MONTH", label: "1 Month" },
  { value: "THREE_MONTH", label: "3 Months" },
  { value: "SIX_MONTH", label: "6 Months" },
  { value: "ONE_YEAR", label: "1 Year" },
];

// Price fields (no period needed) + indicator keys (need a period).
export const PRICE_FIELDS = ["OPEN", "HIGH", "LOW", "CLOSE", "VOLUME"];

export const INDICATORS = [
  { group: "Price", options: [
    { value: "OPEN", label: "Open" },
    { value: "HIGH", label: "High" },
    { value: "LOW", label: "Low" },
    { value: "CLOSE", label: "Close" },
    { value: "VOLUME", label: "Volume" },
  ]},
  { group: "Trend", options: [
    { value: "EMA", label: "EMA" },
    { value: "SMA", label: "SMA" },
    { value: "SUPERTREND", label: "Supertrend" },
  ]},
  { group: "Momentum", options: [
    { value: "RSI", label: "RSI" },
    { value: "CCI", label: "CCI" },
    { value: "WILLIAMS_R", label: "Williams %R" },
    { value: "MACD_LINE", label: "MACD Line" },
    { value: "MACD_SIGNAL", label: "MACD Signal" },
    { value: "MACD_HISTOGRAM", label: "MACD Histogram" },
  ]},
  { group: "Volatility", options: [
    { value: "ATR", label: "ATR" },
    { value: "BOLLINGER_UPPER", label: "Bollinger Upper" },
    { value: "BOLLINGER_MIDDLE", label: "Bollinger Middle" },
    { value: "BOLLINGER_LOWER", label: "Bollinger Lower" },
    { value: "DONCHIAN_UPPER", label: "Donchian Upper" },
    { value: "DONCHIAN_MIDDLE", label: "Donchian Middle" },
    { value: "DONCHIAN_LOWER", label: "Donchian Lower" },
  ]},
  { group: "Volume", options: [
    { value: "VWAP", label: "VWAP" },
    { value: "VOLUME_SMA", label: "Volume SMA" },
  ]},
];

export const FLAT_INDICATORS = INDICATORS.flatMap((g) => g.options);

export const OPERATORS = [
  { value: ">", label: "Greater than (>)" },
  { value: "<", label: "Less than (<)" },
  { value: ">=", label: "Greater or equal (>=)" },
  { value: "<=", label: "Less or equal (<=)" },
  { value: "==", label: "Equal to (==)" },
  { value: "!=", label: "Not equal to (!=)" },
];

export const needsPeriod = (indicatorKey) =>
  indicatorKey && !PRICE_FIELDS.includes(indicatorKey);

export const isSupertrend = (indicatorKey) => indicatorKey === "SUPERTREND";
