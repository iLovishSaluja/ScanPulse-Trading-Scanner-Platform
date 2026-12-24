package com.lovish.tradingscanner.indicators;

import com.lovish.tradingscanner.dto.*;
import java.time.LocalDateTime;
import com.lovish.tradingscanner.enums.*;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

@Component
public class DateRangeCalculator {

	private static final double MULTIPLIER = 10.0;
	DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

	public DateRangeDto calculateDateRange(Timeframe interval, int period) {

		int candlesRequired = (int) Math.ceil(period * MULTIPLIER);

		LocalDateTime to = LocalDateTime.now();

		LocalDateTime from = switch (interval) {

		case ONE_MINUTE -> to.minusMinutes(candlesRequired);

		case THREE_MINUTE -> to.minusMinutes(candlesRequired * 3L);

		case FIVE_MINUTE -> to.minusMinutes(candlesRequired * 5L);

		case FIFTEEN_MINUTE -> to.minusMinutes(candlesRequired * 15L);

		case THIRTY_MINUTE -> to.minusMinutes(candlesRequired * 30L);

		case ONE_HOUR -> to.minusHours(candlesRequired);

		case FOUR_HOUR -> to.minusHours(candlesRequired * 4L);

		case ONE_DAY -> to.minusDays(candlesRequired);

		case ONE_WEEK -> to.minusWeeks(candlesRequired);

		case ONE_MONTH -> to.minusMonths(candlesRequired);

		case THREE_MONTH -> to.minusMonths(candlesRequired * 3L);

		case SIX_MONTH -> to.minusMonths(candlesRequired * 6L);

		case ONE_YEAR -> to.minusYears(candlesRequired);
		};

		return new DateRangeDto(from.format(formatter), to.format(formatter));
	}
}
