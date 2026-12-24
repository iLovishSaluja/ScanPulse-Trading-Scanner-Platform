package com.lovish.tradingscanner.dto;

public class RefreshSessionResponse {

    private boolean status;

    private String message;

    private String errorcode;

    private RefreshSessionData data;

    public RefreshSessionResponse() {
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getErrorcode() {
        return errorcode;
    }

    public void setErrorcode(String errorcode) {
        this.errorcode = errorcode;
    }

    public RefreshSessionData getData() {
        return data;
    }

    public void setData(RefreshSessionData data) {
        this.data = data;
    }
}