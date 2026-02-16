package com.deloitte.its.project.exception;

/**
 * Exception thrown when a project is not found.
 */
public class ProjectNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new ProjectNotFoundException with the specified detail message.
	 * @param message the detail message
	 */
	public ProjectNotFoundException(String message) {
		super(message);
	}
}
