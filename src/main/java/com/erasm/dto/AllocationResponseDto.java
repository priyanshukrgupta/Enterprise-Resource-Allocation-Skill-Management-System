package com.erasm.dto;

public class AllocationResponseDto {

	private int id;
	private double allocationPercentage;
	private String allocatedDate;
	private String releaseDate;
	private String status;
	private int employeeId;
	private int projectId;

	public AllocationResponseDto() {

	}

	public AllocationResponseDto(
			int id,
			double allocationPercentage,
			String allocatedDate,
			String releaseDate,
			String status,
			int employeeId,
			int projectId) {
		this.id = id;
		this.allocationPercentage = allocationPercentage;
		this.allocatedDate = allocatedDate;
		this.releaseDate = releaseDate;
		this.status = status;
		this.employeeId = employeeId;
		this.projectId = projectId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public double getAllocationPercentage() {
		return allocationPercentage;
	}

	public void setAllocationPercentage(double allocationPercentage) {
		this.allocationPercentage = allocationPercentage;
	}

	public String getAllocatedDate() {
		return allocatedDate;
	}

	public void setAllocatedDate(String allocatedDate) {
		this.allocatedDate = allocatedDate;
	}

	public String getReleaseDate() {
		return releaseDate;
	}

	public void setReleaseDate(String releaseDate) {
		this.releaseDate = releaseDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}
}