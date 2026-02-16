package com.deloitte.its.project.controller;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.its.project.dto.IssueResponseDTO;
import com.deloitte.its.project.dto.ProjectRequestDTO;
import com.deloitte.its.project.dto.ProjectResponseDTO;
import com.deloitte.its.project.entity.Project;
import com.deloitte.its.project.exception.ProjectNotFoundException;
import com.deloitte.its.project.exception.UserNotFoundException;
import com.deloitte.its.project.service.ProjectService;


@RestController
@RequestMapping("api/projects")
public class ProjectController {
	private final ProjectService projectService;
	private final ModelMapper modelMapper;

	/**
	 * Constructor injection for ProjectService and ModelMapper.
	 */
	public ProjectController(ProjectService projectService, ModelMapper modelMapper) {
		this.projectService = projectService;
		this.modelMapper = modelMapper;
	}
	
	
	/**
	 * Get all projects.
	 * @return List of ProjectResponseDTO
	 */
	@GetMapping
	public ResponseEntity<List<ProjectResponseDTO>> getAllProjects() throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getAllProjects());
	}
	
	/**
	 * Get project by ID.
	 * @param projectId Project ID
	 * @return ProjectResponseDTO
	 */
	@GetMapping("/{projectId}")
	public ResponseEntity<ProjectResponseDTO> getProjectById(@PathVariable Integer projectId) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getProjectById(projectId));
	}
	
	/**
	 * Delete project by ID.
	 * @param projectId Project ID
	 * @return Success message
	 */
	@DeleteMapping("/{projectId}")
	public ResponseEntity<String> deleteProjectById(@PathVariable Integer projectId) throws ProjectNotFoundException {
		if (projectService.deleteProjectById(projectId)) {
			return ResponseEntity.ok("project with Id " + projectId + " deleted successfully");
		} else {
			throw new ProjectNotFoundException("Project with id " + projectId + " Not Found");
		}
	}

	
	/**
	 * Create a new project.
	 * @param project Project entity
	 * @return Created Project entity
	 */
	@PostMapping
	public ResponseEntity<Project> createProject(@Valid @RequestBody Project project) throws UserNotFoundException {
		return ResponseEntity.ok(projectService.createProject(project));
	}
	
	
	/**
	 * Update project by ID.
	 * @param projectId Project ID
	 * @param projectdto Project update DTO
	 * @return Updated ProjectRequestDTO
	 */
	@PutMapping("/{projectId}")
	public ResponseEntity<ProjectRequestDTO> updateProjectById(@PathVariable Integer projectId, @Valid @RequestBody ProjectRequestDTO projectdto) throws ProjectNotFoundException {
		return ResponseEntity.ok((ProjectRequestDTO) projectService.updateProjectById(projectId, projectdto));
	}
	
	/**
	 * Get projects by owner ID.
	 * @param ownerId Owner ID
	 * @return List of ProjectResponseDTO
	 */
	@GetMapping("/owner/{ownerId}")
	public ResponseEntity<List<ProjectResponseDTO>> getProjectByOwnerId(@PathVariable Integer ownerId) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getProjectByOwnerId(ownerId));
	}
	
	
	/**
	 * Get issues by project ID.
	 * @param projectId Project ID
	 * @return List of IssueResponseDTO
	 */
	@GetMapping("{projectId}/issues")
	public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectId(@PathVariable Integer projectId) throws ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getIssuesByProjectId(projectId));
	}
	
	/**
	 * Get issues by project name.
	 * @param projectName Project name
	 * @return List of IssueResponseDTO
	 */
	@GetMapping("/projectName/{projectName}/issues")
	public ResponseEntity<List<IssueResponseDTO>> getIssuesByProjectName(@PathVariable String projectName)
			throws UserNotFoundException, ProjectNotFoundException {
		return ResponseEntity.ok(projectService.getIssuesByProjectName(projectName));
	}
	
	
	
}
