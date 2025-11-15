package com.exam.exceptions;

@SuppressWarnings("serial")
public class InvalidPolicyTypeException extends RuntimeException {

	public InvalidPolicyTypeException() {
		// TODO Auto-generated constructor stub
	}

	public InvalidPolicyTypeException(String message) {
		super(message);
		// TODO Auto-generated constructor stub
	}

	public InvalidPolicyTypeException(Throwable cause) {
		super(cause);
		// TODO Auto-generated constructor stub
	}

	public InvalidPolicyTypeException(String message, Throwable cause) {
		super(message, cause);
		// TODO Auto-generated constructor stub
	}

	public InvalidPolicyTypeException(String message, Throwable cause, boolean enableSuppression,
			boolean writableStackTrace) {
		super(message, cause, enableSuppression, writableStackTrace);
		// TODO Auto-generated constructor stub
	}

}
