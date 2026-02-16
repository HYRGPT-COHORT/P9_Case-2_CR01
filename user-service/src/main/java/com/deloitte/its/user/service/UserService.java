package com.deloitte.its.user.service;

import java.util.List;

import com.deloitte.its.user.dto.IssueResponseDTO;
import com.deloitte.its.user.dto.LoginRequestDTO;
import com.deloitte.its.user.dto.LoginResponseDTO;
import com.deloitte.its.user.entity.User;
import com.deloitte.its.user.exception.UserAlreadyExistsException;
import com.deloitte.its.user.exception.UserNotFoundException;

public interface UserService {

    LoginResponseDTO registerUser(User user) throws UserAlreadyExistsException;

    List<LoginResponseDTO> getAllUsers();

    LoginResponseDTO getUserById(Integer userId) throws UserNotFoundException;

    LoginResponseDTO validateUser(LoginRequestDTO loginRequest) throws UserNotFoundException;

	List<IssueResponseDTO> getIssuesByUserId(Integer userId) throws UserNotFoundException;

	List<IssueResponseDTO> getIssuesByUsername(String username) throws UserNotFoundException;

}