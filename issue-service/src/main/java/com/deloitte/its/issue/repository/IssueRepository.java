package com.deloitte.its.issue.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.its.issue.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Integer>{

	List<Issue> findByAssigneeId(Integer id);

	List<Issue> findByProjectId(Integer projectId);

	List<Issue> findByCreatedById(Integer ownerId);

	//List<Issue> findAll();

}
