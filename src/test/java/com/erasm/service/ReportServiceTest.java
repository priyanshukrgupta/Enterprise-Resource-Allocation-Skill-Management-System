package com.erasm.service;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.entity.Employee;
import com.erasm.entity.Project;
import com.erasm.entity.Skill;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.SkillRepository;

@ExtendWith(MockitoExtension.class)
public class ReportServiceTest {

	@Mock
	private SkillRepository skillRepository;

	@Mock
	private EmployeeRepository employeeRepository;

	@Mock
	private ProjectRepository projectRepository;

	@Mock
	private AllocationRepository allocationRepository;

	@InjectMocks
	private ReportService reportService;

	@BeforeEach
	void setup() {
	}

	@Test
	void testSkillReport() {

		Skill skill = new Skill();
		skill.setEmployees(new ArrayList<>());

		when(skillRepository.findAll())
				.thenReturn(List.of(skill));

		assertNotNull(reportService.getSkillReport());
	}

	@Test
	void testUtilizationReport() {

		Employee employee = new Employee();
		employee.setId(1);

		when(employeeRepository.findAll())
				.thenReturn(List.of(employee));

		when(allocationRepository.findByEmployee_Id(1))
				.thenReturn(List.of());

		assertNotNull(reportService.getUtilizationReport());
	}

	@Test
	void testProjectAllocationReport() {

		Project project = new Project();
		project.setId(1);

		when(projectRepository.findAll())
				.thenReturn(List.of(project));

		when(allocationRepository.findAll())
				.thenReturn(List.of());

		assertNotNull(
				reportService.getProjectAllocationReport());
	}
}