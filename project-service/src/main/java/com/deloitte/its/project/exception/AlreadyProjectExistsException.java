package com.deloitte.its.project.exception;

/**
 * Exception thrown when a project already exists.
 */
public class AlreadyProjectExistsException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new AlreadyProjectExistsException with the specified detail message.
	 * @param message the detail message
	 */
	public AlreadyProjectExistsException(String message) {
		super(message);
	}
}
