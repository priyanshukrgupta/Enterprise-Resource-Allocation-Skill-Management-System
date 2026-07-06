package com.erasm.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger logger =
			LoggerFactory.getLogger(GlobalExceptionHandler.class);

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<String> handleUserNotFound(
			UserNotFoundException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(ProjectNotFoundException.class)
	public ResponseEntity<String> handleProjectNotFound(
			ProjectNotFoundException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(SkillNotFoundException.class)
	public ResponseEntity<String> handleSkillNotFound(
			SkillNotFoundException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.NOT_FOUND);
	}

	@ExceptionHandler(AllocationException.class)
	public ResponseEntity<String> handleAllocationException(
			AllocationException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<String> handleEmailAlreadyExists(
			EmailAlreadyExistsException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.CONFLICT);
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<String> handleIllegalArgument(
			IllegalArgumentException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(IllegalStateException.class)
	public ResponseEntity<String> handleIllegalState(
			IllegalStateException exception) {

		return new ResponseEntity<>(
				exception.getMessage(),
				HttpStatus.BAD_REQUEST);
	}

	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<String> handleAccessDenied(
			AccessDeniedException exception) {

		return new ResponseEntity<>(
				"Access Denied",
				HttpStatus.FORBIDDEN);
	}

	@ExceptionHandler(DataAccessException.class)
	public ResponseEntity<String> handleDatabaseException(
			DataAccessException exception) {

		logger.error("Database Failure: {}",
				exception.getMessage());

		return new ResponseEntity<>(
				"Database Error",
				HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> handleException(
			Exception exception) {

		logger.error("System Exception: {}",
				exception.getMessage());

		return new ResponseEntity<>(
				"Internal Server Error",
				HttpStatus.INTERNAL_SERVER_ERROR);
	}
}