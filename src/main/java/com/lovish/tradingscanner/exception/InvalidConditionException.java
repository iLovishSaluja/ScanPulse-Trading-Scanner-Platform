package com.lovish.tradingscanner.exception;

public class InvalidConditionException extends RuntimeException {

	private static final long serialVersionUID = 1L;

	public InvalidConditionException(String message) {
		super(message);
	}
}