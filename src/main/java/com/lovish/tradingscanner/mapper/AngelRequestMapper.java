package com.lovish.tradingscanner.mapper;

import org.springframework.stereotype.Component;

import com.lovish.tradingscanner.dto.AngelCandleRequestDto;
import com.lovish.tradingscanner.marketdata.CandleRequestDto;

@Component
public class AngelRequestMapper {

	public AngelCandleRequestDto toAngelRequest(CandleRequestDto request, String symbolToken, String fromDate,
			String toDate) {

		AngelCandleRequestDto angelRequest = new AngelCandleRequestDto();

		angelRequest.setExchange(request.getExchange());
		angelRequest.setSymboltoken(symbolToken);
		angelRequest.setInterval(request.getInterval().name());
		angelRequest.setFromdate(fromDate);
		angelRequest.setTodate(toDate);

		return angelRequest;
	}
}