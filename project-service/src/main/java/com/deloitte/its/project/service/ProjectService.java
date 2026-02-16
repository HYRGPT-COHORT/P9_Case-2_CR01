package com.deloitte.its.project.service;

import java.util.List;
import java.util.Optional;

import com.deloitte.its.project.dto.IssueResponseDTO;
import com.deloitte.its.project.dto.ProjectRequestDTO;
import com.deloitte.its.project.dto.ProjectResponseDTO;
import com.deloitte.its.project.entity.Project;
import com.deloitte.its.project.exception.ProjectNotFoundException;
import com.deloitte.its.project.exception.ProjectOwnerNotFoundException;
import com.deloitte.its.project.exception.UserNotFoundException;

public interface ProjectService {

	List<ProjectResponseDTO> getAllProjects() throws ProjectNotFoundException;

	ProjectResponseDTO getProjectById(Integer projectId) throws ProjectNotFoundException;

	boolean deleteProjectById(Integer projectId);

	Project createProject(Project project) throws UserNotFoundException;


	Object updateProjectById(Integer projectId, ProjectRequestDTO project) throws ProjectNotFoundException;

	List<ProjectResponseDTO>  getProjectByOwnerId(Integer ownerId) throws ProjectNotFoundException;

	List<IssueResponseDTO> getIssuesByProjectId(Integer projectId) throws ProjectNotFoundException;

	 List<IssueResponseDTO> getIssuesByProjectName(String projectName) throws ProjectNotFoundException;


	

}
