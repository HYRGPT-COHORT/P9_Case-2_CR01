package com.deloitte.its.issue.exception;

/**
 * Exception thrown when an issue is not found.
 */
public class IssueNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new IssueNotFoundException with the specified detail message.
	 * @param message the detail message
	 */
	public IssueNotFoundException(String message) {
		super(message);
	}
}
