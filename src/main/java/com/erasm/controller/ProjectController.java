package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.ProjectDto;
import com.erasm.dto.ProjectResponseDto;
import com.erasm.service.ProjectService;

@RestController
@RequestMapping("/projects")
public class ProjectController {

	@Autowired
	private ProjectService projectService;

	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	@PostMapping
	public ProjectResponseDto saveProject(
			@RequestBody ProjectDto projectDto) {

		return projectService.saveProject(projectDto);
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	@GetMapping
	public List<ProjectResponseDto> getAllProjects() {

		return projectService.getAllProjects();
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	@GetMapping("/{id}")
	public ProjectResponseDto getProjectById(
			@PathVariable("id") int id) {

		return projectService.getProjectById(id);
	}

	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	@PutMapping("/{id}")
	public ProjectResponseDto updateProject(
			@PathVariable("id") int id,
			@RequestBody ProjectDto projectDto) {

		return projectService.updateProject(id, projectDto);
	}

	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	@PutMapping("/close/{id}")
	public String closeProject(
			@PathVariable("id") int id) {

		return projectService.closeProject(id);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public String deleteProject(
			@PathVariable("id") int id) {

		return projectService.deleteProject(id);
	}
}