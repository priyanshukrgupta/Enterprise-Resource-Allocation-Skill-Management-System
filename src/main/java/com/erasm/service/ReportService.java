package com.erasm.service;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.ProjectAllocationReportDto;
import com.erasm.dto.SkillReportDto;
import com.erasm.dto.UtilizationDto;
import com.erasm.entity.Allocation;
import com.erasm.entity.Employee;
import com.erasm.entity.Project;
import com.erasm.entity.Skill;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.SkillRepository;

@Service
public class ReportService {

	private static final Logger logger =
			LoggerFactory.getLogger(ReportService.class);

	@Autowired
	private SkillRepository skillRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private AllocationRepository allocationRepository;

	public List<SkillReportDto> getSkillReport() {

		List<Skill> skills = skillRepository.findAll();
		List<SkillReportDto> report = new ArrayList<>();

		for (Skill skill : skills) {

			SkillReportDto dto = new SkillReportDto();

			dto.setSkillName(skill.getSkillName());
			dto.setEmployeeCount(skill.getEmployees().size());

			report.add(dto);
		}

		logger.info("Skill report generated successfully");

		return report;
	}

	public List<UtilizationDto> getUtilizationReport() {

		List<Employee> employees = employeeRepository.findAll();
		List<UtilizationDto> report = new ArrayList<>();

		for (Employee employee : employees) {

			List<Allocation> allocations =
					allocationRepository.findByEmployee_Id(
							employee.getId());

			double totalAllocation = allocations.stream()
					.filter(a -> a.getStatus()
							.equalsIgnoreCase("ACTIVE"))
					.mapToDouble(
							Allocation::getAllocationPercentage)
					.sum();

			UtilizationDto dto = new UtilizationDto();

			dto.setEmployeeId(employee.getId());
			dto.setBillablePercentage(totalAllocation);
			dto.setBenchPercentage(100 - totalAllocation);

			report.add(dto);
		}

		logger.info("Utilization report generated successfully");

		return report;
	}

	public List<ProjectAllocationReportDto>
	getProjectAllocationReport() {

		List<Project> projects = projectRepository.findAll();
		List<Allocation> allocations =
				allocationRepository.findAll();

		List<ProjectAllocationReportDto> report =
				new ArrayList<>();

		for (Project project : projects) {

			int count = 0;

			for (Allocation allocation : allocations) {

				if (allocation.getProject().getId()
						== project.getId()
						&& allocation.getStatus()
						.equalsIgnoreCase("ACTIVE")) {

					count++;
				}
			}

			ProjectAllocationReportDto dto =
					new ProjectAllocationReportDto();

			dto.setProjectName(project.getProjectName());
			dto.setEmployeeCount(count);

			report.add(dto);
		}

		logger.info(
				"Project allocation report generated successfully");

		return report;
	}
}