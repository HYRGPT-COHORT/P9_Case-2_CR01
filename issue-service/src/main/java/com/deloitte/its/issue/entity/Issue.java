package com.deloitte.its.issue.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

@Entity
public class Issue {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Integer id;
 
    @NotBlank(message = "Summary is required")
    @Column
    private String summary;

    @NotBlank(message = "Description is required")
    @Column
    private String description;

    @NotNull(message = "Project ID is required")
    @Min(value = 1, message = "Project ID must be positive")
    @Column
    private Integer projectId;

    @NotNull(message = "Assignee ID is required")
    @Min(value = 1, message = "Assignee ID must be positive")
    @Column
    private Integer assigneeId;

    @NotNull(message = "Created By ID is required")
    @Min(value = 1, message = "Created By ID must be positive")
    @Column
    private Integer createdById;
 
    @Column
    private LocalDate createdOn;
 
    @Column
    private LocalDate lastUpdated;
 
    @Column
    private String sprint;
 
    @Column
    private Integer storyPoint;
 
    @Column
    private String tags;
 
    @NotNull(message = "Priority is required")
    @Enumerated(EnumType.STRING)
    @Column
    private Priority priority;

    @NotNull(message = "Status is required")
    @Enumerated(EnumType.STRING)
    @Column
    private Status status;

    @NotNull(message = "Type is required")
    @Enumerated(EnumType.STRING)
    @Column
    private Type type;
 
    // Constructors
    public Issue() {
    }
 
    public Issue(Integer id, String summary, String description, Integer projectId, 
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
