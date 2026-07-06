package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.EmployeeDto;
import com.erasm.dto.EmployeeResponseDto;
import com.erasm.dto.UtilizationDto;
import com.erasm.entity.Employee;
import com.erasm.service.EmployeeService;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;

	@PreAuthorize("hasRole('EMPLOYEE')")
	@PostMapping
	public EmployeeResponseDto saveEmployee(
			@RequestBody EmployeeDto employeeDto) {

		return employeeService.saveEmployee(employeeDto);
	}

	@PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER')")
	@GetMapping
	public List<EmployeeResponseDto> getAllEmployees() {

		return employeeService.getAllEmployees();
	}

	@PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','EMPLOYEE')")
	@GetMapping("/{id}")
	public EmployeeResponseDto getEmployeeById(
			@PathVariable int id) {

		return employeeService.getEmployeeById(id);
	}

	@PreAuthorize("hasRole('EMPLOYEE')")
	@PutMapping("/{id}")
	public EmployeeResponseDto updateEmployee(
			@PathVariable int id,
			@RequestBody EmployeeDto employeeDto) {

		return employeeService.updateEmployee(id, employeeDto);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public String deleteEmployee(
			@PathVariable int id) {

		return employeeService.deleteEmployee(id);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@GetMapping("/match")
	public List<Employee> matchEmployees(
			@RequestParam int skillId,
			@RequestParam int experience) {

		return employeeService.matchEmployeesBySkill(skillId, experience);
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	@GetMapping("/utilization/{id}")
	public UtilizationDto getEmployeeUtilization(
			@PathVariable int id) {

		return employeeService.getEmployeeUtilization(id);
	}
}