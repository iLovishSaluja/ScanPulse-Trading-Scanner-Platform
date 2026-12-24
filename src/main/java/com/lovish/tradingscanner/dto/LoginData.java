package com.lovish.tradingscanner.dto;

public class LoginData {

	private String jwtToken;
	private String refreshToken;
	private String feedToken;

	public LoginData() {
	}

	public String getJwtToken() {
		return jwtToken;
	}

	public void setJwtToken(String jwtToken) {
		this.jwtToken = jwtToken;
	}

	public String getRefreshToken() {
		return refreshToken;
	}

	public void setRefreshToken(String refreshToken) {
		this.refreshToken = refreshToken;
	}

	public String getFeedToken() {
		return feedToken;
	}

	public void setFeedToken(String feedToken) {
		this.feedToken = feedToken;
	}

}
