package com.deloitte.its.user.exception;

/**
 * Exception thrown when a user is not found.
 */
public class UserNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new UserNotFoundException with the specified detail message.
	 * @param message the detail message
	 */
	public UserNotFoundException(String message) {
		super(message);
	}
}
