package com.deloitte.its.issue.dto;

import java.time.LocalDate;

public class ProjectDTO {
	
	
	private int id;

	private String projectName;

	private int projectOwner;

	private LocalDate startDate;

	private LocalDate endDate;
	
	
	
	
	
	public ProjectDTO() {
		// TODO Auto-generated constructor stub
	}





	public ProjectDTO(int id, String projectName, int projectOwner, LocalDate startDate, LocalDate endDate) {
		super();
		this.id = id;
		this.projectName = projectName;
		this.projectOwner = projectOwner;
		this.startDate = startDate;
		this.endDate = endDate;
	}





	public int getId() {
		return id;
	}





	public void setId(int id) {
		this.id = id;
	}





	public String getProjectName() {
		return projectName;
	}





	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}





	public int getProjectOwner() {
		return projectOwner;
	}





	public void setProjectOwner(int projectOwner) {
		this.projectOwner = projectOwner;
	}





	public LocalDate getStartDate() {
		return startDate;
	}





	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}





	public LocalDate getEndDate() {
		return endDate;
	}





	public void setEndDate(LocalDate endDate) {
		this.endDate = endDate;
	}





	@Override
	public String toString() {
		return "Project [id=" + id + ", projectName=" + projectName + ", projectOwner=" + projectOwner + ", startDate="
				+ startDate + ", endDate=" + endDate + "]";
	}
	
	
	
	
	
}
