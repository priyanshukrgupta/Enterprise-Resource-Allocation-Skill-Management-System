package com.erasm.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Project {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String projectName;
	private String clientName;
	private LocalDate startDate;
	private LocalDate endDate;
	private String technologyStack;
	private double budget;
	private String status;

	@OneToMany(mappedBy = "project")
	@JsonIgnore
	private List<ResourceRequest> resourceRequests;

	public Project() {

	}

	public Project(int id, String projectName, String clientName,
			LocalDate startDate, LocalDate endDate,
			String technologyStack, double budget,
			String status, List<ResourceRequest> resourceRequests) {
		this.id = id;
		this.projectName = projectName;
		this.clientName = clientName;
		this.startDate = startDate;
		this.endDate = endDate;
		this.technologyStack = technologyStack;
		this.budget = budget;
		this.status = status;
		this.resourceRequests = resourceRequests;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public LocalDate getStartDate() {
		return startDate;
	}

	public void setStartDate(LocalDate startDate) {
		this.startDate = startDate;
	}

	public LocalDate getEndDate() {
		return endDate;
	}

	public void setEndDate(LocalDate endDate) {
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

	public List<ResourceRequest> getResourceRequests() {
		return resourceRequests;
	}

	public void setResourceRequests(List<ResourceRequest> resourceRequests) {
		this.resourceRequests = resourceRequests;
	}

	@Override
	public String toString() {
		return "Project [id=" + id + ", projectName=" + projectName +
				", clientName=" + clientName + "]";
	}
}