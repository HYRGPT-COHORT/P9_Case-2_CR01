package com.deloitte.its.project.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient("issue-service")
public interface IssueFeign {
	
	@GetMapping("api/issues/project/{projectId}")
	public ResponseEntity<?> getIssueByprojectId(@PathVariable Integer projectId);

}
