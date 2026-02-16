package com.deloitte.its.project.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.deloitte.its.project.dto.LoginResponseDTO;


@FeignClient(name="user-service")
public interface UserFeign {

	@GetMapping("api/users/{userId}")
	public ResponseEntity<LoginResponseDTO> getUserById(@PathVariable("userId") Integer userId);

}

