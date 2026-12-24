package com.lovish.tradingscanner.enums;

public enum Timeframe {

	ONE_MINUTE(1), THREE_MINUTE(3), FIVE_MINUTE(5), FIFTEEN_MINUTE(15), THIRTY_MINUTE(30),

	ONE_HOUR(60), FOUR_HOUR(240),

	ONE_DAY(1440),

	ONE_WEEK(10080),

	ONE_MONTH(43200), THREE_MONTH(129600), SIX_MONTH(259200),

	ONE_YEAR(525600);

	private final long minutes;

	Timeframe(long minutes) {
		this.minutes = minutes;
	}

	public long getMinutes() {
		return minutes;
	}
}
