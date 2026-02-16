package com.deloitte.its.project.dto;

import java.time.LocalDate;

public class IssueResponseDTO {
	
	private Integer id;
	 
    private String summary;
 
    private String description;
 
    private Integer projectId;
 
    private Integer assigneeId;
 
    private Integer createdById;
 
    private LocalDate createdOn;
 
    private LocalDate lastUpdated;
 
    private String sprint;
 
    private Integer storyPoint;
 
    private String tags;
 
    private Priority priority;
 
    private Status status;
 
  
    private Type type;
 
    // Constructors
    public IssueResponseDTO() {
    }
 
    public IssueResponseDTO(Integer id, String summary, String description, Integer projectId, 
                 Integer assigneeId, Integer createdById, LocalDate createdOn, 
                 LocalDate lastUpdated, String sprint, Integer storyPoint, String tags, 
                 Priority priority, Status status, Type type) {
        this.id = id;
        this.summary = summary;
        this.description = description;
        this.projectId = projectId;
        this.assigneeId = assigneeId;
        this.createdById = createdById;
        this.createdOn = createdOn;
        this.lastUpdated = lastUpdated;
        this.sprint = sprint;
        this.storyPoint = storyPoint;
        this.tags = tags;
        this.priority = priority;
        this.status = status;
        this.type = type;
    }
 
    // Getters and Setters
    public Integer getId() {
        return id;
    }
 
    public void setId(Integer id) {
        this.id = id;
    }
 
    public String getSummary() {
        return summary;
    }
 
    public void setSummary(String summary) {
        this.summary = summary;
    }
 
    public String getDescription() {
        return description;
    }
 
    public void setDescription(String description) {
        this.description = description;
    }
 
    public Integer getProjectId() {
        return projectId;
    }
 
    public void setProjectId(Integer projectId) {
        this.projectId = projectId;
    }
 
    public Integer getAssigneeId() {
        return assigneeId;
    }
 
    public void setAssigneeId(Integer assigneeId) {
        this.assigneeId = assigneeId;
    }
 
    public Integer getCreatedById() {
        return createdById;
    }
 
    public void setCreatedById(Integer createdById) {
        this.createdById = createdById;
    }
 
    public LocalDate getCreatedOn() {
        return createdOn;
    }
 
    public void setCreatedOn(LocalDate createdOn) {
        this.createdOn = createdOn;
    }
 
    public LocalDate getLastUpdated() {
        return lastUpdated;
    }
 
    public void setLastUpdated(LocalDate lastUpdated) {
        this.lastUpdated = lastUpdated;
    }
 
    public String getSprint() {
        return sprint;
    }
 
    public void setSprint(String sprint) {
        this.sprint = sprint;
    }
 
    public Integer getStoryPoint() {
        return storyPoint;
    }
 
    public void setStoryPoint(Integer storyPoint) {
        this.storyPoint = storyPoint;
    }
 
    public String getTags() {
        return tags;
    }
 
    public void setTags(String tags) {
        this.tags = tags;
    }
 
    public Priority getPriority() {
        return priority;
    }
 
    public void setPriority(Priority priority) {
        this.priority = priority;
    }
 
    public Status getStatus() {
        return status;
    }
 
    public void setStatus(Status status) {
        this.status = status;
    }
 
    public Type getType() {
        return type;
    }
 
    public void setType(Type type) {
        this.type = type;
    }
 
    @Override
    public String toString() {
        return "Issue [id=" + id + ", summary=" + summary + ", description=" + description + 
               ", projectId=" + projectId + ", assigneeId=" + assigneeId + 
               ", createdById=" + createdById + ", createdOn=" + createdOn + 
               ", lastUpdated=" + lastUpdated + ", sprint=" + sprint + 
               ", storyPoint=" + storyPoint + ", tags=" + tags + ", priority=" + priority + 
               ", status=" + status + ", type=" + type + "]";
    }
 

    public enum Priority { LOW, MEDIUM, HIGH }
    public enum Status { TODO, DEVELOPMENT, TESTING, COMPLETED }
    public enum Type { TASK, BUG, FEATURE }
	
}
