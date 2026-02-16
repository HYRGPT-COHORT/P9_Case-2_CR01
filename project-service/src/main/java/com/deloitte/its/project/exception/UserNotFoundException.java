package com.deloitte.its.project.exception;

/**
 * Exception thrown when a user is not found in project context.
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
