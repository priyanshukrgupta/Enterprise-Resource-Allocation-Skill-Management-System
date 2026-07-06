package com.erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.AllocationDto;
import com.erasm.dto.AllocationResponseDto;
import com.erasm.entity.Allocation;
import com.erasm.entity.Employee;
import com.erasm.entity.Project;
import com.erasm.exception.AllocationException;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.ProjectRepository;

@ExtendWith(MockitoExtension.class)
public class AllocationServiceTest {

	@Mock
	private AllocationRepository allocationRepository;

	@Mock
	private EmployeeRepository employeeRepository;

	@Mock
	private ProjectRepository projectRepository;

	@Mock
	private AuditLogService auditLogService;

	@InjectMocks
	private AllocationService allocationService;

	private AllocationDto allocationDto;
	private Employee employee;
	private Project project;
	private Allocation allocation;

	@BeforeEach
	void setup() {

		allocationDto = new AllocationDto();
		allocationDto.setEmployeeId(1);
		allocationDto.setProjectId(1);
		allocationDto.setAllocationPercentage(40);
		allocationDto.setAllocatedDate("2026-07-04");
		allocationDto.setReleaseDate("2026-12-31");

		employee = new Employee();
		employee.setId(1);

		project = new Project();
		project.setId(1);

		allocation = new Allocation();
		allocation.setId(1);
		allocation.setStatus("ACTIVE");
		allocation.setAllocationPercentage(40);
		allocation.setAllocatedDate(LocalDate.parse("2026-07-04"));
		allocation.setReleaseDate(LocalDate.parse("2026-12-31"));
		allocation.setEmployee(employee);
		allocation.setProject(project);
	}

	@Test
	void testSaveAllocation() {

		when(employeeRepository.findById(1))
				.thenReturn(Optional.of(employee));

		when(projectRepository.findById(1))
				.thenReturn(Optional.of(project));

		when(allocationRepository.findByEmployee_Id(1))
				.thenReturn(List.of());

		when(allocationRepository.save(
				org.mockito.ArgumentMatchers.any(Allocation.class)))
				.thenReturn(allocation);

		AllocationResponseDto saved =
				allocationService.saveAllocation(allocationDto);

		assertNotNull(saved);
		assertEquals(40, saved.getAllocationPercentage());
		assertEquals(1, saved.getEmployeeId());
		assertEquals(1, saved.getProjectId());
	}

	@Test
	void testGetAllocationById() {

		when(allocationRepository.findById(1))
				.thenReturn(Optional.of(allocation));

		AllocationResponseDto result =
				allocationService.getAllocationById(1);

		assertEquals(1, result.getId());
		assertEquals(40, result.getAllocationPercentage());
	}

	@Test
	void testUpdateAllocation() {

		when(allocationRepository.findById(1))
				.thenReturn(Optional.of(allocation));

		when(allocationRepository.findByEmployee_Id(1))
				.thenReturn(List.of());

		when(allocationRepository.save(allocation))
				.thenReturn(allocation);

		AllocationResponseDto updated =
				allocationService.updateAllocation(1, allocationDto);

		assertEquals(40, updated.getAllocationPercentage());
	}

	@Test
	void testReleaseAllocation() {

		when(allocationRepository.findById(1))
				.thenReturn(Optional.of(allocation));

		String result =
				allocationService.releaseAllocation(1);

		assertEquals("Allocation released successfully", result);
	}

	@Test
	void testDeleteAllocation() {

		when(allocationRepository.findById(1))
				.thenReturn(Optional.of(allocation));

		String result =
				allocationService.deleteAllocation(1);

		assertEquals("Allocation deleted successfully", result);
	}

	@Test
	void testReallocateEmployee() {

		when(allocationRepository.findById(1))
				.thenReturn(Optional.of(allocation));

		when(projectRepository.findById(1))
				.thenReturn(Optional.of(project));

		String result =
				allocationService.reallocateEmployee(1, 1);

		assertEquals("Employee reallocated successfully", result);
	}

	@Test
	void testAllocationExceeded() {

		Allocation existing = new Allocation();
		existing.setStatus("ACTIVE");
		existing.setAllocationPercentage(80);

		when(employeeRepository.findById(1))
				.thenReturn(Optional.of(employee));

		when(projectRepository.findById(1))
				.thenReturn(Optional.of(project));

		when(allocationRepository.findByEmployee_Id(1))
				.thenReturn(List.of(existing));

		assertThrows(AllocationException.class,
				() -> allocationService.saveAllocation(allocationDto));
	}

	@Test
	void testAllocationNotFound() {

		when(allocationRepository.findById(1))
				.thenReturn(Optional.empty());

		assertThrows(AllocationException.class,
				() -> allocationService.getAllocationById(1));
	}
}