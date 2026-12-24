package com.lovish.tradingscanner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EodhdFundamentalDto {

	@JsonProperty("Highlights")
	private EodhdHighlightsDto highlights;

	public EodhdHighlightsDto getHighlights() {
		return highlights;
	}

	public void setHighlights(EodhdHighlightsDto highlights) {
		this.highlights = highlights;
	}
}
