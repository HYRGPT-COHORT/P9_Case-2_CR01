package com.deloitte.its.user.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="issue-service")
public interface IssueFeign {
	
	@GetMapping("api/issues/assignee/{assigneeId}")
	public ResponseEntity<?> getIssueByAssigneeId(@PathVariable Integer assigneeId);

}
