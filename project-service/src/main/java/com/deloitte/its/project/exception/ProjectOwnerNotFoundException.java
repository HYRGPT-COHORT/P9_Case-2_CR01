package com.deloitte.its.project.exception;

/**
 * Exception thrown when a project owner is not found.
 */
public class ProjectOwnerNotFoundException extends Exception {
	private static final long serialVersionUID = 1L;

	/**
	 * Constructs a new ProjectOwnerNotFoundException with the specified detail message.
	 * @param message the detail message
	 */
	public ProjectOwnerNotFoundException(String message) {
		super(message);
	}
}
