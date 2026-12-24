package com.lovish.tradingscanner.broker;
import java.util.*;
public class HistoricalCandleResponseDto {

	 private boolean status;

	    private String message;

	    private String errorCode;

	    private List<List<String>> data;

		public HistoricalCandleResponseDto() {
			super();
		}

		public HistoricalCandleResponseDto(boolean status, String message, String errorCode, List<List<String>> data) {
			super();
			this.status = status;
			this.message = message;
			this.errorCode = errorCode;
			this.data = data;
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

		public String getErrorCode() {
			return errorCode;
		}

		public void setErrorCode(String errorCode) {
			this.errorCode = errorCode;
		}

		public List<List<String>> getData() {
			return data;
		}

		public void setData(List<List<String>> data) {
			this.data = data;
		}
	    
	    
}
