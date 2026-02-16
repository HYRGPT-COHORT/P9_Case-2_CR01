package com.deloitte.its.project.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Project {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column
	private String projectName;
	@Column
	private int projectOwner;
	@Column
	private LocalDate startDate;
	@Column
	private LocalDate endDate;
	
	
	
	
	
	public Project() {
		
		// TODO Auto-generated constructor stub
	}





	public Project(int id, String projectName, int projectOwner, LocalDate startDate, LocalDate endDate) {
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
