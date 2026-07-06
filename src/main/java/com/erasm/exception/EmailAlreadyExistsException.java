package com.erasm.exception;

public class EmailAlreadyExistsException
		extends RuntimeException {

	public EmailAlreadyExistsException(String message) {
		super(message);
	}
}