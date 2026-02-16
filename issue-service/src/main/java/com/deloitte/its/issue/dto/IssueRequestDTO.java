package com.deloitte.its.issue.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class IssueRequestDTO {

	@NotNull(message = "Assignee ID is required")
	@Min(value = 1, message = "Assignee ID must be positive")
	private Integer assigneeId;

	@NotNull(message = "Status is required")
	private Status status;

	public Integer getAssigneeId() { return assigneeId; }
	public void setAssigneeId(Integer assigneeId) { this.assigneeId = assigneeId; }

	public Status getStatus() { return status; }
	public void setStatus(Status status) { this.status = status; }

	public IssueRequestDTO(Integer assigneeId, Status status) {
		this.assigneeId = assigneeId;
		this.status = status;
	}

	public IssueRequestDTO() {}

	public enum Status { TODO, DEVELOPMENT, TESTING, COMPLETED }
}

