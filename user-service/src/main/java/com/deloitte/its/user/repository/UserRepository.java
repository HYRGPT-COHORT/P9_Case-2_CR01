package com.deloitte.its.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.its.user.dto.LoginRequestDTO;
import com.deloitte.its.user.entity.User;

public interface UserRepository extends JpaRepository<User, Integer>{

	public User findByEmail(String email);

	public Object save(LoginRequestDTO user);

	public boolean existsByEmail(String email);

	public User findByName(String username);

}
