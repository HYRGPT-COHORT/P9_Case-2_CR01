package com.deloitte.its.issue.service;

import java.util.List;

import com.deloitte.its.issue.dto.IssueRequestDTO;
import com.deloitte.its.issue.dto.IssueResponseDTO;
import com.deloitte.its.issue.entity.Issue;
import com.deloitte.its.issue.exception.IssueNotFoundException;
import com.deloitte.its.issue.exception.ProjectNotFoundException;

public interface IssueService {

	List<IssueResponseDTO> getAllIssues() throws IssueNotFoundException;

	IssueResponseDTO getIssueById(Integer id) throws IssueNotFoundException;

	Object updateIssueById(Integer id, IssueRequestDTO issuedto) throws IssueNotFoundException;

	Issue createIssue(Issue issue) throws ProjectNotFoundException ;

	List<IssueResponseDTO> getIssueByAssigneeId(Integer id) throws IssueNotFoundException;

	 List<IssueResponseDTO> getIssueByProjectId(Integer projectId) throws IssueNotFoundException;

	 List<IssueResponseDTO> getIssueByProjectOwnerId(Integer ownerId) throws IssueNotFoundException;

}
