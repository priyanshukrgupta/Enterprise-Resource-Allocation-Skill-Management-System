package com.erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.ProjectDto;
import com.erasm.dto.ProjectResponseDto;
import com.erasm.entity.Project;
import com.erasm.exception.ProjectNotFoundException;
import com.erasm.repository.ProjectRepository;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {

	@Mock
	private ProjectRepository projectRepository;

	@Mock
	private AuditLogService auditLogService;

	@InjectMocks
	private ProjectService projectService;

	private ProjectDto projectDto;
	private Project project;

	@BeforeEach
	void setup() {

		projectDto = new ProjectDto();
		projectDto.setProjectName("ERASM Project");
		projectDto.setClientName("ABC Client");
		projectDto.setStartDate("2026-07-01");
		projectDto.setEndDate("2026-12-31");
		projectDto.setTechnologyStack("Java, Spring Boot");
		projectDto.setBudget(500000);
		projectDto.setStatus("ACTIVE");

		project = new Project();
		project.setId(1);
		project.setProjectName("ERASM Project");
		project.setClientName("ABC Client");
		project.setStartDate(LocalDate.parse("2026-07-01"));
		project.setEndDate(LocalDate.parse("2026-12-31"));
		project.setTechnologyStack("Java, Spring Boot");
		project.setBudget(500000);
		project.setStatus("ACTIVE");
	}

	@Test
	void testSaveProject() {

		when(projectRepository.existsByProjectNameAndClientNameAndStatusNot(
				"ERASM Project",
				"ABC Client",
				"CLOSED"))
				.thenReturn(false);

		when(projectRepository.save(
				org.mockito.ArgumentMatchers.any(Project.class)))
				.thenReturn(project);

		ProjectResponseDto saved =
				projectService.saveProject(projectDto);

		assertNotNull(saved);
		assertEquals("ERASM Project", saved.getProjectName());
	}

	@Test
	void testGetProjectById() {

		when(projectRepository.findById(1))
				.thenReturn(Optional.of(project));

		ProjectResponseDto result =
				projectService.getProjectById(1);

		assertEquals(1, result.getId());
	}

	@Test
	void testUpdateProject() {

		when(projectRepository.findById(1))
				.thenReturn(Optional.of(project));

		when(projectRepository.save(project))
				.thenReturn(project);

		ProjectResponseDto updated =
				projectService.updateProject(1, projectDto);

		assertEquals("ERASM Project", updated.getProjectName());
	}

	@Test
	void testCloseProject() {

		when(projectRepository.findById(1))
				.thenReturn(Optional.of(project));

		String result = projectService.closeProject(1);

		assertEquals("Project closed successfully", result);
	}

	@Test
	void testDeleteProject() {

		when(projectRepository.findById(1))
				.thenReturn(Optional.of(project));

		String result = projectService.deleteProject(1);

		assertEquals("Project deleted successfully", result);
	}

	@Test
	void testProjectAlreadyExists() {

		when(projectRepository.existsByProjectNameAndClientNameAndStatusNot(
				"ERASM Project",
				"ABC Client",
				"CLOSED"))
				.thenReturn(true);

		assertThrows(RuntimeException.class,
				() -> projectService.saveProject(projectDto));
	}

	@Test
	void testProjectNotFound() {

		when(projectRepository.findById(1))
				.thenReturn(Optional.empty());

		assertThrows(ProjectNotFoundException.class,
				() -> projectService.getProjectById(1));
	}
}