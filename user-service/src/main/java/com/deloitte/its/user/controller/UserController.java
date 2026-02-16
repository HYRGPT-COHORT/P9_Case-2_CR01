package com.deloitte.its.user.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.deloitte.its.user.dto.IssueResponseDTO;
import com.deloitte.its.user.dto.LoginRequestDTO;
import com.deloitte.its.user.dto.LoginResponseDTO;
import com.deloitte.its.user.entity.User;
import com.deloitte.its.user.exception.UserAlreadyExistsException;
import com.deloitte.its.user.exception.UserNotFoundException;
import com.deloitte.its.user.service.UserService;

import jakarta.validation.Valid;


/**
 * REST controller for managing users.
 * Provides endpoints for user registration, login, and queries.
 */
@RestController
@RequestMapping("api/users")
public class UserController {
	private final UserService userService;

	/**
	 * Constructor injection for UserService.
	 */
	public UserController(UserService userService) {
		this.userService = userService;
	}

	/**
	 * Register a new user.
	 * @param user User registration DTO
	 * @return LoginResponseDTO
	 */
	@PostMapping
	public ResponseEntity<LoginResponseDTO> registerUser(@Valid @RequestBody User user)
			throws UserAlreadyExistsException {
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(user));
	}

	/**
	 * Get all users.
	 * @return List of LoginResponseDTO
	 */
	@GetMapping
	public ResponseEntity<List<LoginResponseDTO>> getAllUsers() {
		return ResponseEntity.ok(userService.getAllUsers());
	}

	/**
	 * Get user by ID.
	 * @param userId User ID
	 * @return LoginResponseDTO
	 */
	@GetMapping("/{userId}")
	public ResponseEntity<LoginResponseDTO> getUserById(@PathVariable Integer userId) throws UserNotFoundException {
		LoginResponseDTO user = userService.getUserById(userId);
		return ResponseEntity.ok(user);
	}

	/**
	 * Login user.
	 * @param loginRequest Login request DTO
	 * @return LoginResponseDTO
	 */
	@PostMapping("/login")
	public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginRequestDTO loginRequest)
			throws UserNotFoundException {
		return ResponseEntity.ok(userService.validateUser(loginRequest));
	}

	/**
	 * Get issues by user ID.
	 * @param userId User ID
	 * @return List of IssueResponseDTO
	 */
	@GetMapping("{userId}/issues")
	public ResponseEntity<List<IssueResponseDTO>> getIssuesByUserId(@PathVariable Integer userId) throws UserNotFoundException {
		return ResponseEntity.ok(userService.getIssuesByUserId(userId));
	}

	/**
	 * Get issues by username.
	 * @param username Username
	 * @return List of IssueResponseDTO
	 */
	@GetMapping("/username/{username}/issues")
	public ResponseEntity<List<IssueResponseDTO>> getIssuesByUsername(@PathVariable String username)
			throws UserNotFoundException {
		return ResponseEntity.ok(userService.getIssuesByUsername(username));
	}
}
