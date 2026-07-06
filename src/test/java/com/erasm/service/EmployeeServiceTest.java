package com.erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.mock;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import com.erasm.dto.EmployeeDto;
import com.erasm.dto.EmployeeResponseDto;
import com.erasm.dto.UtilizationDto;
import com.erasm.entity.Allocation;
import com.erasm.entity.Employee;
import com.erasm.entity.Skill;
import com.erasm.entity.User;
import com.erasm.repository.AllocationRepository;
import com.erasm.repository.EmployeeRepository;
import com.erasm.repository.SkillRepository;
import com.erasm.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

	@Mock
	private EmployeeRepository employeeRepository;

	@Mock
	private UserRepository userRepository;

	@Mock
	private SkillRepository skillRepository;

	@Mock
	private AllocationRepository allocationRepository;

	@InjectMocks
	private EmployeeService employeeService;

	private EmployeeDto employeeDto;
	private User user;
	private Employee employee;
	private Skill skill;

	@BeforeEach
	void setup() {

		employeeDto = new EmployeeDto();
		employeeDto.setUserId(1);
		employeeDto.setEmployeeCode("EMP001");
		employeeDto.setDesignation("Developer");
		employeeDto.setExperience(3);
		employeeDto.setBillableHours(8);
		employeeDto.setBenchHours(2);
		employeeDto.setAvailable(true);
		employeeDto.setSkillIds(List.of(1));

		user = new User();
		user.setId(1);
		user.setEmail("test@erasm.com");

		skill = new Skill();
		skill.setId(1);

		employee = new Employee();
		employee.setId(1);
		employee.setEmployeeCode("EMP001");
		employee.setDesignation("Developer");
		employee.setExperience(3);
		employee.setBillableHours(8);
		employee.setBenchHours(2);
		employee.setAvailable(true);
		employee.setUser(user);
		employee.setSkills(new ArrayList<>(List.of(skill)));
	}

	@Test
	void testSaveEmployee() {

		Authentication authentication = mock(Authentication.class);
		when(authentication.getName()).thenReturn("test@erasm.com");

		SecurityContext securityContext = mock(SecurityContext.class);
		when(securityContext.getAuthentication())
				.thenReturn(authentication);

		SecurityContextHolder.setContext(securityContext);

		when(userRepository.findById(1))
				.thenReturn(Optional.of(user));

		when(skillRepository.findAllById(List.of(1)))
				.thenReturn(List.of(skill));

		when(employeeRepository.save(
				org.mockito.ArgumentMatchers.any(Employee.class)))
				.thenReturn(employee);

		EmployeeResponseDto saved =
				employeeService.saveEmployee(employeeDto);

		assertNotNull(saved);
		assertEquals("EMP001", saved.getEmployeeCode());
	}

	@Test
	void testGetEmployeeById() {

		when(employeeRepository.findById(1))
				.thenReturn(Optional.of(employee));

		EmployeeResponseDto result =
				employeeService.getEmployeeById(1);

		assertEquals(1, result.getId());
	}

	@Test
	void testDeleteEmployee() {

		when(employeeRepository.findById(1))
				.thenReturn(Optional.of(employee));

		String result = employeeService.deleteEmployee(1);

		assertEquals("Employee deleted successfully", result);
		verify(employeeRepository).delete(employee);
	}

	@Test
	void testMatchEmployeesBySkill() {

		Allocation allocation = new Allocation();
		allocation.setStatus("ACTIVE");
		allocation.setAllocationPercentage(50);

		when(employeeRepository.findBySkills_Id(1))
				.thenReturn(List.of(employee));

		when(allocationRepository.findByEmployee_Id(1))
				.thenReturn(List.of(allocation));

		List<Employee> result =
				employeeService.matchEmployeesBySkill(1, 2);

		assertEquals(1, result.size());
	}

	@Test
	void testGetEmployeeUtilization() {

		Allocation allocation = new Allocation();
		allocation.setStatus("ACTIVE");
		allocation.setAllocationPercentage(60);

		when(employeeRepository.findById(1))
				.thenReturn(Optional.of(employee));

		when(allocationRepository.findByEmployee_Id(1))
				.thenReturn(List.of(allocation));

		UtilizationDto dto =
				employeeService.getEmployeeUtilization(1);

		assertEquals(60, dto.getBillablePercentage());
		assertEquals(40, dto.getBenchPercentage());
	}

	@Test
	void testEmployeeNotFound() {

		when(employeeRepository.findById(1))
				.thenReturn(Optional.empty());

		assertThrows(RuntimeException.class,
				() -> employeeService.getEmployeeById(1));
	}
}