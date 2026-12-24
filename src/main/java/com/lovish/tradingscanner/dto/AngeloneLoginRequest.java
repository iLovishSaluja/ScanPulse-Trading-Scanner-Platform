package com.lovish.tradingscanner.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AngeloneLoginRequest {

    @JsonProperty("clientcode")
    private String clientId;

    @JsonProperty("password")
    private String mpin;

    @JsonProperty("totp")
    private String totp;

    public AngeloneLoginRequest() {
    }

    public AngeloneLoginRequest(String clientId, String mpin, String totp) {
        this.clientId = clientId;
        this.mpin = mpin;
        this.totp = totp;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getMpin() {
        return mpin;
    }

    public void setMpin(String mpin) {
        this.mpin = mpin;
    }

    public String getTotp() {
        return totp;
    }

    public void setTotp(String totp) {
        this.totp = totp;
    }
}