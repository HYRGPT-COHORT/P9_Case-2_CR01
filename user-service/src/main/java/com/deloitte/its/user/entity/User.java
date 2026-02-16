package com.deloitte.its.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;
	
	@NotBlank(message = "Name is required")
	@Column
	private String name;

	@NotBlank(message = "Email is required")
	@Email(message = "Email should be valid")
	@Pattern(
		regexp = "^[A-Za-z][A-Za-z0-9]*@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}",
		message = "Email must start with a letter, followed by optional letters/numbers, then @domain.com"
	)
	@Column
	private String email;

	@NotBlank(message = "Password is required")
	@Size(min = 6, message = "Password must be at least 6 characters")
	@Column
	private String password;

	@Column
	private String profileImage;

	@NotNull(message = "Role is required")
	@Enumerated(EnumType.STRING)
	@Column
	private UserRole role;
	
	
	
	public User() {
		super();
		
	}
 
 
	public User(int userid, String name, String email, String password, String profileImage, UserRole role) {
		super();
		this.userId = userid;
		this.name = name;
		this.email = email;
		this.password = password;
		this.profileImage = profileImage;
		this.role = role;
	}
 
 
	public int getUserid() {
		return userId;
	}
 
 
	public void setUserid(int userid) {
		this.userId = userid;
	}
 
 
	public String getName() {
		return name;
	}
 
 
	public void setName(String name) {
		this.name = name;
	}
 
 
	public String getEmail() {
		return email;
	}
 
 
	public void setEmail(String email) {
		this.email = email;
	}
 
 
	public String getPassword() {
		return password;
	}
 
 
	public void setPassword(String password) {
		this.password = password;
	}
 
 
	public String getProfileImage() {
		return profileImage;
	}
 
 
	public void setProfileImage(String profileImage) {
		this.profileImage = profileImage;
	}
 
 
	public UserRole getRole() {
		return role;
	}
 
 
	public void setRole(UserRole role) {
		this.role = role;
	}
 
 
	public enum UserRole {
		PROJECT_OWNER,
        ASSIGNEE
	}


	
 
 
	
}
