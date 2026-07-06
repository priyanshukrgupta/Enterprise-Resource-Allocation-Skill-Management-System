package com.erasm.dto;

import java.util.List;

public class EmployeeResponseDto {

	private int id;
	private String employeeCode;
	private String designation;
	private int experience;
	private double billableHours;
	private double benchHours;
	private boolean available;
	private int userId;
	private List<Integer> skillIds;

	public EmployeeResponseDto() {

	}

	public EmployeeResponseDto(int id, String employeeCode, String designation, int experience,
			double billableHours, double benchHours, boolean available,
			int userId, List<Integer> skillIds) {
		this.id = id;
		this.employeeCode = employeeCode;
		this.designation = designation;
		this.experience = experience;
		this.billableHours = billableHours;
		this.benchHours = benchHours;
		this.available = available;
		this.userId = userId;
		this.skillIds = skillIds;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public double getBillableHours() {
		return billableHours;
	}

	public void setBillableHours(double billableHours) {
		this.billableHours = billableHours;
	}

	public double getBenchHours() {
		return benchHours;
	}

	public void setBenchHours(double benchHours) {
		this.benchHours = benchHours;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public List<Integer> getSkillIds() {
		return skillIds;
	}

	public void setSkillIds(List<Integer> skillIds) {
		this.skillIds = skillIds;
	}
}