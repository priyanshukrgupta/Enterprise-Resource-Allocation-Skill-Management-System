package com.erasm.service;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.AuditLogDto;
import com.erasm.dto.ProjectDto;
import com.erasm.dto.ProjectResponseDto;
import com.erasm.entity.Project;
import com.erasm.exception.ProjectNotFoundException;
import com.erasm.repository.ProjectRepository;

@Service
public class ProjectService {

	private static final Logger logger =
			LoggerFactory.getLogger(ProjectService.class);

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private AuditLogService auditLogService;

	public ProjectResponseDto saveProject(ProjectDto projectDto) {

		boolean exists =
				projectRepository.existsByProjectNameAndClientNameAndStatusNot(
						projectDto.getProjectName(),
						projectDto.getClientName(),
						"CLOSED");

		if (exists) {
			logger.warn("Project already exists: {}",
					projectDto.getProjectName());

			throw new RuntimeException("Project already exists");
		}

		Project project = new Project();

		project.setProjectName(projectDto.getProjectName());
		project.setClientName(projectDto.getClientName());
		project.setStartDate(LocalDate.parse(projectDto.getStartDate()));
		project.setEndDate(LocalDate.parse(projectDto.getEndDate()));
		project.setTechnologyStack(projectDto.getTechnologyStack());
		project.setBudget(projectDto.getBudget());
		project.setStatus(projectDto.getStatus());

		Project savedProject =
				projectRepository.save(project);

		logger.info("Project created successfully");

		auditLogService.saveAuditLog(new AuditLogDto(
				"CREATE_PROJECT",
				"ADMIN",
				"ADMIN"));

		return convertToDto(savedProject);
	}

	public List<ProjectResponseDto> getAllProjects() {
		return projectRepository.findAll()
				.stream()
				.map(this::convertToDto)
				.toList();
	}

	public ProjectResponseDto getProjectById(int id) {

		Project project = projectRepository.findById(id)
				.orElseThrow(() ->
						new ProjectNotFoundException("Project not found"));

		return convertToDto(project);
	}

	public ProjectResponseDto updateProject(int id, ProjectDto projectDto) {

		Project project = projectRepository.findById(id)
				.orElseThrow(() ->
						new ProjectNotFoundException("Project not found"));

		project.setProjectName(projectDto.getProjectName());
		project.setClientName(projectDto.getClientName());
		project.setStartDate(LocalDate.parse(projectDto.getStartDate()));
		project.setEndDate(LocalDate.parse(projectDto.getEndDate()));
		project.setTechnologyStack(projectDto.getTechnologyStack());
		project.setBudget(projectDto.getBudget());
		project.setStatus(projectDto.getStatus());

		Project updatedProject =
				projectRepository.save(project);

		auditLogService.saveAuditLog(new AuditLogDto(
				"UPDATE_PROJECT",
				"ADMIN",
				"ADMIN"));

		return convertToDto(updatedProject);
	}

	public String closeProject(int id) {

		Project project = projectRepository.findById(id)
				.orElseThrow(() ->
						new ProjectNotFoundException("Project not found"));

		project.setStatus("CLOSED");

		projectRepository.save(project);

		auditLogService.saveAuditLog(new AuditLogDto(
				"CLOSE_PROJECT",
				"ADMIN",
				"ADMIN"));

		return "Project closed successfully";
	}

	public String deleteProject(int id) {

		Project project = projectRepository.findById(id)
				.orElseThrow(() ->
						new ProjectNotFoundException("Project not found"));

		projectRepository.delete(project);

		auditLogService.saveAuditLog(new AuditLogDto(
				"DELETE_PROJECT",
				"ADMIN",
				"ADMIN"));

		return "Project deleted successfully";
	}

	private ProjectResponseDto convertToDto(Project project) {

		return new ProjectResponseDto(
				project.getId(),
				project.getProjectName(),
				project.getClientName(),
				project.getStartDate().toString(),
				project.getEndDate().toString(),
				project.getTechnologyStack(),
				project.getBudget(),
				project.getStatus()
		);
	}
}