package com.deloitte.its.user.exception;

/**
 * Exception thrown when a user already exists.
 */
public class UserAlreadyExistsException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new UserAlreadyExistsException with the specified detail message.
	 * @param message the detail message
	 */
	public UserAlreadyExistsException(String message) {
		super(message);
	}
}
