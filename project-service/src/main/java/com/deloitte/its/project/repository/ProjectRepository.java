package com.deloitte.its.project.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.its.project.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer>{

	Optional<Project> findByProjectOwner(Integer ownerId);

	Project findByProjectName(String projectName);

}
