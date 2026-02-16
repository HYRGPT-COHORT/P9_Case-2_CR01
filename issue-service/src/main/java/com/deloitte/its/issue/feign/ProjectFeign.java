package com.deloitte.its.issue.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.its.issue.dto.ProjectDTO;

@FeignClient(name="project-service")
public interface ProjectFeign {
	
	@GetMapping("api/projects/{projectId}")
	public ResponseEntity<ProjectDTO> getProjectById(@PathVariable Integer projectId);


}
