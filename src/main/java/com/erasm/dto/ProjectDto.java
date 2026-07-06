package com.erasm.dto;

import java.util.List;

public class ProjectDto {

	private String projectName;
	private String clientName;
	private String startDate;
	private String endDate;
	private String technologyStack;
	private double budget;
	private String status;
	private List<Integer> requiredSkillIds;

	public ProjectDto() {

	}

	public ProjectDto(String projectName, String clientName,
			String startDate, String endDate,
			String technologyStack, double budget,
			String status, List<Integer> requiredSkillIds) {
		this.projectName = projectName;
		this.clientName = clientName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.technologyStack = technologyStack;
		this.budget = budget;
		this.status = status;
		this.requiredSkillIds = requiredSkillIds;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public String getClientName() {
		return clientName;
	}

	public void setClientName(String clientName) {
		this.clientName = clientName;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public String getTechnologyStack() {
		return technologyStack;
	}

	public void setTechnologyStack(String technologyStack) {
		this.technologyStack = technologyStack;
	}

	public double getBudget() {
		return budget;
	}

	public void setBudget(double budget) {
		this.budget = budget;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public List<Integer> getRequiredSkillIds() {
		return requiredSkillIds;
	}

	public void setRequiredSkillIds(List<Integer> requiredSkillIds) {
		this.requiredSkillIds = requiredSkillIds;
	}
}