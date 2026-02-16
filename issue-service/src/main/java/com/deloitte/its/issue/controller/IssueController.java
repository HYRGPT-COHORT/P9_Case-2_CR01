package com.deloitte.its.issue.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.its.issue.dto.IssueRequestDTO;
import com.deloitte.its.issue.dto.IssueResponseDTO;
import com.deloitte.its.issue.entity.Issue;
import com.deloitte.its.issue.exception.IssueNotFoundException;
import com.deloitte.its.issue.exception.ProjectNotFoundException;
import com.deloitte.its.issue.service.IssueService;


@RestController
@RequestMapping("api/issues")
public class IssueController {
	private final IssueService issueService;

	/**
	 * Constructor injection for IssueService.
	 */
	public IssueController(IssueService issueService) {
		this.issueService = issueService;
	}

	/**
	 * Get all issues.
	 * @return List of IssueResponseDTO
	 */
	@GetMapping
	public ResponseEntity<List<IssueResponseDTO>> getAllIssues() throws IssueNotFoundException {
		return ResponseEntity.ok(issueService.getAllIssues());
	}
	
	
	/**
	 * Get issue by ID.
	 * @param id Issue ID
	 * @return IssueResponseDTO
	 */
	@GetMapping("/{id}")
	public ResponseEntity<IssueResponseDTO> getIssueById(@PathVariable Integer id) throws IssueNotFoundException {
		return ResponseEntity.ok(issueService.getIssueById(id));
	}
	
	
	/**
	 * Update issue by ID.
	 * @param id Issue ID
	 * @param issuedto Issue update DTO
	 * @return Updated IssueResponseDTO
	 */
	@PutMapping("/{id}")
	public ResponseEntity<?> updateIssueById(@PathVariable Integer id, @Valid @RequestBody IssueRequestDTO issuedto) throws IssueNotFoundException {
		return ResponseEntity.ok(issueService.updateIssueById(id, issuedto));
	}
	
	
	
	/**
	 * Create a new issue.
	 * @param issue Issue entity
	 * @return Created Issue entity
	 */
	@PostMapping
	public ResponseEntity<Issue> createIssue(@Valid @RequestBody Issue issue) throws ProjectNotFoundException {
		return ResponseEntity.ok(issueService.createIssue(issue));
	}
	
	
	/**
	 * Get issues by assignee ID.
	 * @param assigneeId Assignee ID
	 * @return List of IssueResponseDTO
	 */
	@GetMapping("/assignee/{assigneeId}")
	public ResponseEntity<List<IssueResponseDTO>> getIssueByAssigneeId(@PathVariable Integer assigneeId) throws IssueNotFoundException {
		return ResponseEntity.ok(issueService.getIssueByAssigneeId(assigneeId));
	}
	
	/**
	 * Get issues by project ID.
	 * @param projectId Project ID
	 * @return List of IssueResponseDTO
	 */
	@GetMapping("/project/{projectId}")
	public ResponseEntity<List<IssueResponseDTO>> getIssueByprojectId(@PathVariable Integer projectId) throws IssueNotFoundException {
		return ResponseEntity.ok(issueService.getIssueByProjectId(projectId));
	}
	
	/**
	 * Get issues by project owner ID.
	 * @param ownerId Owner ID
	 * @return List of IssueResponseDTO
	 */
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<IssueResponseDTO>> getIssueByprojectOwnerId(@PathVariable Integer ownerId) throws IssueNotFoundException {
		return ResponseEntity.ok(issueService.getIssueByProjectOwnerId(ownerId));
	}
}

