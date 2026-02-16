package com.deloitte.its.project.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.deloitte.its.project.dto.IssueResponseDTO;
import com.deloitte.its.project.dto.LoginResponseDTO;
import com.deloitte.its.project.dto.ProjectRequestDTO;
import jakarta.validation.Valid;
import com.deloitte.its.project.dto.ProjectResponseDTO;
import com.deloitte.its.project.entity.Project;
import com.deloitte.its.project.exception.ProjectNotFoundException;
import com.deloitte.its.project.exception.UserNotFoundException;
import com.deloitte.its.project.feign.IssueFeign;
import com.deloitte.its.project.feign.UserFeign;
import com.deloitte.its.project.repository.ProjectRepository;


/**
 * Service implementation for project management.
 * Handles business logic for CRUD and queries.
 */
@Service
public class ProjectServiceImpl implements ProjectService {
	private final ProjectRepository projectRepository;
	private final ModelMapper modelMapper;
	private final UserFeign userFeign;
	private final IssueFeign issueFeign;

	/**
	 * Constructor injection for dependencies.
	 */
	public ProjectServiceImpl(ProjectRepository projectRepository, ModelMapper modelMapper, UserFeign userFeign, IssueFeign issueFeign) {
		this.projectRepository = projectRepository;
		this.modelMapper = modelMapper;
		this.userFeign = userFeign;
		this.issueFeign = issueFeign;
	}



	
	@Override
	public List<ProjectResponseDTO> getAllProjects() throws ProjectNotFoundException {
		List<Project> projects = projectRepository.findAll();
		if (projects == null || projects.isEmpty()) {
			throw new ProjectNotFoundException("No projects found.");
		}
		return projects.stream().map(u -> modelMapper.map(u, ProjectResponseDTO.class)).toList();
	}



	
	@Override
	public ProjectResponseDTO getProjectById(Integer projectId) throws ProjectNotFoundException {
		Optional<Project> optionalProjectId = projectRepository.findById(projectId);
		if (optionalProjectId.isEmpty()) {
			throw new ProjectNotFoundException("Project with " + projectId + " Not found.");
		}
		Project currentProjectId = optionalProjectId.get();
		return modelMapper.map(currentProjectId, ProjectResponseDTO.class);
	}
	



	
	@Override
	public boolean deleteProjectById(Integer projectId) {
		Optional<Project> existingProjectId = projectRepository.findById(projectId);
		if (existingProjectId.isEmpty()) {
			return false;
		}
		projectRepository.deleteById(projectId);
		return true;
	}


	
	@Override
	public Project createProject(Project project) throws UserNotFoundException {
		ResponseEntity<LoginResponseDTO> userExists = userFeign.getUserById(project.getProjectOwner());
		if (userExists == null || userExists.getBody() == null) {
			throw new UserNotFoundException("Current user is not Existing: " + project.getProjectOwner());
		}
		// Check role from user service response DTO
		String userRole = userExists.getBody().getRole();
		if (userRole == null || !userRole.equals("PROJECT_OWNER")) {
			throw new UserNotFoundException("User must have PROJECT_OWNER role to create a project");
		}
		return projectRepository.save(project);
	}



	
	@Override
	public Object updateProjectById(Integer projectId, @Valid ProjectRequestDTO projectdto) throws ProjectNotFoundException {
		Optional<Project> updateProject = projectRepository.findById(projectId);
		if (updateProject.isEmpty()) {
			throw new ProjectNotFoundException("Project with  " + projectId + " not found to update");
		}
		Project existing = updateProject.get();
		modelMapper.map(projectdto, existing);
		Project saved = projectRepository.save(existing);
		return modelMapper.map(saved, ProjectRequestDTO.class);
	}



	
	@Override
	public List<ProjectResponseDTO> getProjectByOwnerId(Integer ownerId) throws ProjectNotFoundException {
		Optional<Project> projects = projectRepository.findByProjectOwner(ownerId);
		if (projects.isEmpty()) {
			throw new ProjectNotFoundException("Project with" + ownerId + " Not Found");
		}
		return projects.stream()
				.map(project -> modelMapper.map(project, ProjectResponseDTO.class))
				.toList();
	}



	
	@Override
	public List<IssueResponseDTO> getIssuesByProjectId(Integer projectId) throws ProjectNotFoundException {
		if (!projectRepository.existsById(projectId)) {
			throw new ProjectNotFoundException("project with id " + projectId + " not found");
		}
		return (List<IssueResponseDTO>) issueFeign.getIssueByprojectId(projectId).getBody();
	}


	@Override
	public List<IssueResponseDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException {
		Project project = projectRepository.findByProjectName(projectName);
		if (project == null) {
			throw new ProjectNotFoundException("Project with that name not found.");
		}
		return (List<IssueResponseDTO>) issueFeign.getIssueByprojectId(project.getId()).getBody();
	}
}
