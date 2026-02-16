package com.deloitte.its.user.dto;

import com.deloitte.its.user.entity.User.UserRole;

public class LoginRequestDTO {

    private String email;
    private String password;
    private UserRole role;

    public LoginRequestDTO() {
    }

    public LoginRequestDTO(String email, String password, UserRole role) {
        this.email = email;
        this.password = password;
        this.role = role;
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

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "LoginRequestDTO [email=" + email + ", role=" + role + "]";
    }
}