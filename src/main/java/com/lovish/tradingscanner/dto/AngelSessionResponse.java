package com.lovish.tradingscanner.dto;

public class AngelSessionResponse {

    private String jwtToken;
    private String refreshToken;
    private String feedToken;

    public AngelSessionResponse() {
    }

    public AngelSessionResponse(String jwtToken, String refreshToken, String feedToken) {
        this.jwtToken = jwtToken;
        this.refreshToken = refreshToken;
        this.feedToken = feedToken;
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