package com.erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepository employeeRepository;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private SkillRepository skillRepository;

	@Autowired
	private AllocationRepository allocationRepository;

	public EmployeeResponseDto saveEmployee(EmployeeDto employeeDto) {

		Authentication auth =
				SecurityContextHolder.getContext().getAuthentication();

		String loggedInEmail = auth.getName();

		User user = userRepository.findById(employeeDto.getUserId())
				.orElseThrow(() ->
						new RuntimeException("User not found"));

		if (!user.getEmail().equals(loggedInEmail)) {
			throw new RuntimeException(
					"You can create only your own profile");
		}

		List<Skill> skills =
				skillRepository.findAllById(employeeDto.getSkillIds());

		Employee employee = new Employee();

		employee.setEmployeeCode(employeeDto.getEmployeeCode());
		employee.setDesignation(employeeDto.getDesignation());
		employee.setExperience(employeeDto.getExperience());
		employee.setBillableHours(employeeDto.getBillableHours());
		employee.setBenchHours(employeeDto.getBenchHours());
		employee.setAvailable(employeeDto.isAvailable());
		employee.setUser(user);
		employee.setSkills(skills);

		Employee savedEmployee =
				employeeRepository.save(employee);

		return convertToDto(savedEmployee);
	}

	public List<EmployeeResponseDto> getAllEmployees() {

		return employeeRepository.findAll()
				.stream()
				.map(this::convertToDto)
				.toList();
	}

	public EmployeeResponseDto getEmployeeById(int id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() ->
						new RuntimeException("Employee not found"));

		return convertToDto(employee);
	}

	public EmployeeResponseDto updateEmployee(
			int id,
			EmployeeDto employeeDto) {

		Authentication auth =
				SecurityContextHolder.getContext().getAuthentication();

		String loggedInEmail = auth.getName();

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() ->
						new RuntimeException("Employee not found"));

		if (!employee.getUser().getEmail().equals(loggedInEmail)) {
			throw new RuntimeException(
					"You can update only your own profile");
		}

		List<Skill> skills =
				skillRepository.findAllById(employeeDto.getSkillIds());

		employee.setEmployeeCode(employeeDto.getEmployeeCode());
		employee.setDesignation(employeeDto.getDesignation());
		employee.setExperience(employeeDto.getExperience());
		employee.setBillableHours(employeeDto.getBillableHours());
		employee.setBenchHours(employeeDto.getBenchHours());
		employee.setAvailable(employeeDto.isAvailable());
		employee.setSkills(skills);

		Employee updatedEmployee =
				employeeRepository.save(employee);

		return convertToDto(updatedEmployee);
	}

	@Transactional
	public String deleteEmployee(int id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() ->
						new RuntimeException("Employee not found"));

		// remove many-to-many relation
		if (employee.getSkills() != null) {
			employee.getSkills().clear();
		}

		// break bidirectional one-to-one relation
		User user = employee.getUser();

		if (user != null) {
			user.setEmployee(null);
			employee.setUser(null);
			userRepository.save(user);
		}

		employeeRepository.saveAndFlush(employee);

		employeeRepository.delete(employee);

		return "Employee deleted successfully";
	}

	public List<Employee> matchEmployeesBySkill(
			int skillId,
			int experience) {

		List<Employee> employees =
				employeeRepository.findBySkills_Id(skillId);

		return employees.stream()
				.filter(employee -> employee.getExperience() >= experience)
				.filter(Employee::isAvailable)
				.filter(employee -> {
					List<Allocation> allocations =
							allocationRepository.findByEmployee_Id(
									employee.getId());

					double totalAllocation = allocations.stream()
							.filter(a -> a.getStatus()
									.equalsIgnoreCase("ACTIVE"))
							.mapToDouble(
									Allocation::getAllocationPercentage)
							.sum();

					return totalAllocation <= 100;
				})
				.toList();
	}

	public UtilizationDto getEmployeeUtilization(int id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() ->
						new RuntimeException("Employee not found"));

		List<Allocation> allocations =
				allocationRepository.findByEmployee_Id(id);

		double billablePercentage = allocations.stream()
				.filter(a -> a.getStatus()
						.equalsIgnoreCase("ACTIVE"))
				.mapToDouble(
						Allocation::getAllocationPercentage)
				.sum();

		double benchPercentage = 100 - billablePercentage;

		UtilizationDto utilizationDto = new UtilizationDto();

		utilizationDto.setEmployeeId(employee.getId());
		utilizationDto.setBillablePercentage(billablePercentage);
		utilizationDto.setBenchPercentage(benchPercentage);

		return utilizationDto;
	}

	private EmployeeResponseDto convertToDto(Employee employee) {

		return new EmployeeResponseDto(
				employee.getId(),
				employee.getEmployeeCode(),
				employee.getDesignation(),
				employee.getExperience(),
				employee.getBillableHours(),
				employee.getBenchHours(),
				employee.isAvailable(),
				employee.getUser().getId(),
				employee.getSkills()
						.stream()
						.map(Skill::getId)
						.toList()
		);
	}
}