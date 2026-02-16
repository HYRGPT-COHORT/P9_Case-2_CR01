package com.deloitte.its.project.dto;


public class LoginResponseDTO {

    private int userId;
    private String name;
    private String email;
    private String profileImage;
    private String role;

    public LoginResponseDTO() {
    }

    public LoginResponseDTO(int userId, String name, String email, String profileImage, String role) {
        this.userId = userId;
        this.name = name;
        this.email = email;
        this.profileImage = profileImage;
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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

    public String getProfileImage() {
        return profileImage;
    }

    public void setProfileImage(String profileImage) {
        this.profileImage = profileImage;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    @Override
    public String toString() {
        return "LoginResponseDTO [userId=" + userId + ", name=" + name + ", email=" + email
                + ", profileImage=" + profileImage + ", role=" + role + "]";
    }
}