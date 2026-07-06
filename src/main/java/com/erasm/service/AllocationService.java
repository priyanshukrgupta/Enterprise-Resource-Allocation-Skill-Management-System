package com.erasm.service;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.AllocationDto;
import com.erasm.dto.AllocationResponseDto;
import com.erasm.dto.AuditLogDto;
import com.erasm.entity.Allocation;
import com.erasm.entity.Employee;
import com.erasm.entity.Project;
import com.erasm.exception.AllocationException;
import com.erasm.exception.ProjectNotFoundException;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;

@Service
public class AllocationService {

	private static final Logger logger =
			LoggerFactory.getLogger(AllocationService.class);

	@Autowired
	private AllocationRepository allocationRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private AuditLogService auditLogService;

	public AllocationResponseDto saveAllocation(
			AllocationDto allocationDto) {

		Employee employee = employeeRepository.findById(
				allocationDto.getEmployeeId())
				.orElseThrow(() ->
						new AllocationException("Employee not found"));

		Project project = projectRepository.findById(
				allocationDto.getProjectId())
				.orElseThrow(() ->
						new ProjectNotFoundException("Project not found"));

		List<Allocation> allocations =
				allocationRepository.findByEmployee_Id(employee.getId());

		double totalAllocation = allocations.stream()
				.filter(a -> a.getStatus().equalsIgnoreCase("ACTIVE"))
				.mapToDouble(Allocation::getAllocationPercentage)
				.sum();

		if ((totalAllocation + allocationDto.getAllocationPercentage()) > 100) {
			logger.warn("Allocation exceeded for employeeId={}", employee.getId());
			throw new AllocationException(
					"Employee allocation cannot exceed 100%");
		}

		Allocation allocation = new Allocation();
		allocation.setEmployee(employee);
		allocation.setProject(project);
		allocation.setAllocationPercentage(
				allocationDto.getAllocationPercentage());
		allocation.setAllocatedDate(
				LocalDate.parse(allocationDto.getAllocatedDate()));
		allocation.setReleaseDate(
				LocalDate.parse(allocationDto.getReleaseDate()));
		allocation.setStatus("ACTIVE");

		Allocation savedAllocation =
				allocationRepository.save(allocation);

		logger.info("Resource allocated successfully");

		auditLogService.saveAuditLog(new AuditLogDto(
				"CREATE_ALLOCATION",
				"RESOURCE_MANAGER",
				"RESOURCE_MANAGER"));

		return convertToDto(savedAllocation);
	}

	public List<AllocationResponseDto> getAllAllocations() {
		return allocationRepository.findAll()
				.stream()
				.map(this::convertToDto)
				.toList();
	}

	public AllocationResponseDto getAllocationById(int id) {
		Allocation allocation = allocationRepository.findById(id)
				.orElseThrow(() ->
						new AllocationException("Allocation not found"));

		return convertToDto(allocation);
	}

	public AllocationResponseDto updateAllocation(
			int id,
			AllocationDto allocationDto) {

		Allocation allocation = allocationRepository.findById(id)
				.orElseThrow(() ->
						new AllocationException("Allocation not found"));

		List<Allocation> allocations =
				allocationRepository.findByEmployee_Id(
						allocation.getEmployee().getId());

		double totalAllocation = allocations.stream()
				.filter(a -> a.getStatus().equalsIgnoreCase("ACTIVE")
						&& a.getId() != id)
				.mapToDouble(Allocation::getAllocationPercentage)
				.sum();

		if ((totalAllocation + allocationDto.getAllocationPercentage()) > 100) {
			throw new AllocationException(
					"Employee allocation cannot exceed 100%");
		}

		allocation.setAllocationPercentage(
				allocationDto.getAllocationPercentage());
		allocation.setAllocatedDate(
				LocalDate.parse(allocationDto.getAllocatedDate()));
		allocation.setReleaseDate(
				LocalDate.parse(allocationDto.getReleaseDate()));
		allocation.setStatus("UPDATED");

		Allocation updatedAllocation =
				allocationRepository.save(allocation);

		auditLogService.saveAuditLog(new AuditLogDto(
				"UPDATE_ALLOCATION",
				"RESOURCE_MANAGER",
				"RESOURCE_MANAGER"));

		return convertToDto(updatedAllocation);
	}

	public String releaseAllocation(int id) {

		Allocation allocation = allocationRepository.findById(id)
				.orElseThrow(() ->
						new AllocationException("Allocation not found"));

		allocation.setStatus("RELEASED");
		allocationRepository.save(allocation);

		auditLogService.saveAuditLog(new AuditLogDto(
				"RELEASE_ALLOCATION",
				"RESOURCE_MANAGER",
				"RESOURCE_MANAGER"));

		return "Allocation released successfully";
	}

	public String deleteAllocation(int id) {

		Allocation allocation = allocationRepository.findById(id)
				.orElseThrow(() ->
						new AllocationException("Allocation not found"));

		allocationRepository.delete(allocation);

		auditLogService.saveAuditLog(new AuditLogDto(
				"DELETE_ALLOCATION",
				"RESOURCE_MANAGER",
				"RESOURCE_MANAGER"));

		return "Allocation deleted successfully";
	}

	public String reallocateEmployee(
			int id,
			int projectId) {

		Allocation allocation = allocationRepository.findById(id)
				.orElseThrow(() ->
						new AllocationException("Allocation not found"));

		Project project = projectRepository.findById(projectId)
				.orElseThrow(() ->
						new ProjectNotFoundException("Project not found"));

		allocation.setProject(project);
		allocation.setStatus("REALLOCATED");

		allocationRepository.save(allocation);

		auditLogService.saveAuditLog(new AuditLogDto(
				"REALLOCATE_EMPLOYEE",
				"RESOURCE_MANAGER",
				"RESOURCE_MANAGER"));

		return "Employee reallocated successfully";
	}

	private AllocationResponseDto convertToDto(Allocation allocation) {
		return new AllocationResponseDto(
				allocation.getId(),
				allocation.getAllocationPercentage(),
				allocation.getAllocatedDate().toString(),
				allocation.getReleaseDate().toString(),
				allocation.getStatus(),
				allocation.getEmployee().getId(),
				allocation.getProject().getId()
		);
	}
}