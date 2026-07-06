package com.erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.Project;

public interface ProjectRepository
		extends JpaRepository<Project, Integer> {

	boolean existsByProjectNameAndClientNameAndStatusNot(
			String projectName,
			String clientName,
			String status);
}