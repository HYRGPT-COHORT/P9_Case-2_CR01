package com.deloitte.its.issue.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.its.issue.dto.IssueRequestDTO;
import jakarta.validation.Valid;
import com.deloitte.its.issue.dto.IssueResponseDTO;
import com.deloitte.its.issue.dto.ProjectDTO;
import com.deloitte.its.issue.entity.Issue;
import com.deloitte.its.issue.exception.IssueNotFoundException;
import com.deloitte.its.issue.exception.ProjectNotFoundException;
import com.deloitte.its.issue.feign.ProjectFeign;
import com.deloitte.its.issue.repository.IssueRepository;

@Service
public class IssueServiceImpl implements IssueService{
	/**
	 * Service implementation for issue management.
	 * Handles business logic for CRUD and queries.
	 */
	private final IssueRepository issueRepository;
	private final ModelMapper modelMapper;
	private final ProjectFeign projectFeign;

	/**
	 * Constructor injection for dependencies.
	 */
	public IssueServiceImpl(IssueRepository issueRepository, ModelMapper modelMapper, ProjectFeign projectFeign) {
		this.issueRepository = issueRepository;
		this.modelMapper = modelMapper;
		this.projectFeign = projectFeign;
	}
	@Override
    public List<IssueResponseDTO> getAllIssues() throws IssueNotFoundException {
		return issueRepository.findAll().stream().map(u -> modelMapper.map(u, IssueResponseDTO.class)).toList();

    }
	@Override
	public IssueResponseDTO getIssueById(Integer id) throws IssueNotFoundException {
        
		Optional<Issue> optionalIssueId =  issueRepository.findById(id);
		
		if(optionalIssueId.isEmpty()) {
			throw new IssueNotFoundException("Issue with " + id + " Not found.");
		}
		else {
			Issue currentIssueId = optionalIssueId.get();
			return modelMapper.map(currentIssueId,IssueResponseDTO.class);
		}
	}
	
	@Override
	public IssueResponseDTO updateIssueById(Integer id, @Valid IssueRequestDTO issuedto) throws IssueNotFoundException {
		Issue existing = issueRepository.findById(id)
				.orElseThrow(() -> new IssueNotFoundException("Issue with " + id + " not found to update"));
		existing.setAssigneeId(issuedto.getAssigneeId());
		existing.setStatus(Issue.Status.valueOf(issuedto.getStatus().name()));
		existing.setLastUpdated(java.time.LocalDate.now());
		Issue saved = issueRepository.save(existing);
		return modelMapper.map(saved, IssueResponseDTO.class);
	}
	
	
	@Override
	public Issue createIssue(Issue issue) throws ProjectNotFoundException {
		ResponseEntity<ProjectDTO> projectExists = projectFeign.getProjectById(issue.getProjectId());
		if(projectExists != null) {
			return issueRepository.save(issue);
		}
		else {
			throw new ProjectNotFoundException("Current project is not Existing:"+issue.getProjectId());
		}
	}
	@Override
	public List<IssueResponseDTO> getIssueByAssigneeId(Integer assigneeId) throws IssueNotFoundException {
		// TODO Auto-generated method stub
		List<Issue> issues = issueRepository.findByAssigneeId(assigneeId);

	    if (issues == null || issues.isEmpty()) {
	        throw new IssueNotFoundException("No issues found for assigneeId=" + assigneeId);
	    }

	    return issues.stream()
	            .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
	            .toList(); // use Collectors.toList() 
	}
	@Override
	public List<IssueResponseDTO> getIssueByProjectId(Integer projectId) throws IssueNotFoundException {
		
		List<Issue> issues = issueRepository.findByProjectId(projectId);

	    if (issues == null || issues.isEmpty()) {
	        throw new IssueNotFoundException("No issues found for projectId=" + projectId);
	    }

	    return issues.stream()
	            .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
	            .toList(); // use Collectors.toList()
		
	}
	@Override
	public List<IssueResponseDTO> getIssueByProjectOwnerId(Integer ownerId) throws IssueNotFoundException {
		List<Issue> issues = issueRepository.findByCreatedById(ownerId);

	    if (issues == null || issues.isEmpty()) {
	        throw new IssueNotFoundException("No issues found for projectOwnerId=" + ownerId);
	    }

	    return issues.stream()
	            .map(issue -> modelMapper.map(issue, IssueResponseDTO.class))
	            .toList(); // use Collectors.toList()
		
	}

}
