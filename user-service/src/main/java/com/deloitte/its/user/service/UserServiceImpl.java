package com.deloitte.its.user.service;

import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.deloitte.its.user.dto.IssueResponseDTO;
import com.deloitte.its.user.dto.LoginRequestDTO;
import com.deloitte.its.user.dto.LoginResponseDTO;
import com.deloitte.its.user.entity.User;
import com.deloitte.its.user.exception.UserAlreadyExistsException;
import com.deloitte.its.user.exception.UserNotFoundException;
import com.deloitte.its.user.feign.IssueFeign;
import com.deloitte.its.user.repository.UserRepository;

// import removed: com.deloitte.its.user.dto.UserRequestDTO;
import jakarta.validation.Valid;

/**
 * Service implementation for user management.
 * Handles business logic for user registration, login, and queries.
 */
@Service
public class UserServiceImpl implements UserService {
	private final UserRepository userRepository;
	private final ModelMapper modelMapper;
	private final IssueFeign issueFeign;

	/**
	 * Constructor injection for dependencies.
	 */
	public UserServiceImpl(UserRepository userRepository, ModelMapper modelMapper, IssueFeign issueFeign) {
		this.userRepository = userRepository;
		this.modelMapper = modelMapper;
		this.issueFeign = issueFeign;
	}

	
	@Override
	public LoginResponseDTO registerUser(@Valid User user) throws UserAlreadyExistsException {
		// Email validation is now on the entity
		if (userRepository.existsByEmail(user.getEmail())) {
			throw new UserAlreadyExistsException("User with email " + user.getEmail() + " already exists");
		}
		User saved = userRepository.save(user);
		return modelMapper.map(saved, LoginResponseDTO.class);
	}

	
	@Override
	public List<LoginResponseDTO> getAllUsers() {
		return userRepository.findAll().stream().map(u -> modelMapper.map(u, LoginResponseDTO.class)).toList();
	}

	
	@Override
	public LoginResponseDTO getUserById(Integer userId) throws UserNotFoundException {
		Optional<User> optionalUser = userRepository.findById(userId);
		if (optionalUser.isEmpty()) {
			throw new UserNotFoundException("User with id " + userId + " not found.");
		}
		User user = optionalUser.get();
		return modelMapper.map(user, LoginResponseDTO.class);
	}

	
	@Override
	public LoginResponseDTO validateUser(LoginRequestDTO loginRequest) throws UserNotFoundException {
		User user = userRepository.findByEmail(loginRequest.getEmail());
		if (user == null) {
			throw new UserNotFoundException("User with email " + loginRequest.getEmail() + " not found");
		}
		if (!user.getPassword().equals(loginRequest.getPassword())) {
			throw new UserNotFoundException("Invalid credentials");
		}
		if (loginRequest.getRole() != null && user.getRole() != loginRequest.getRole()) {
			throw new UserNotFoundException("Invalid role");
		}
		return modelMapper.map(user, LoginResponseDTO.class);
	}

	
	@Override
	public List<IssueResponseDTO> getIssuesByUserId(Integer userId) throws UserNotFoundException {
		if (!userRepository.existsById(userId)) {
			throw new UserNotFoundException("User with id " + userId + " not found");
		}
		return (List<IssueResponseDTO>) issueFeign.getIssueByAssigneeId(userId).getBody();
	}

	
	@Override
	public List<IssueResponseDTO> getIssuesByUsername(String username) throws UserNotFoundException {
		User user = userRepository.findByName(username);
		if (user == null) {
			throw new UserNotFoundException("User with username " + username + " not found");
		}
		return (List<IssueResponseDTO>) issueFeign.getIssueByAssigneeId(user.getUserid()).getBody();
	}
}
