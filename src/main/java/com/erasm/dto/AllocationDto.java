package com.erasm.dto;

public class AllocationDto {

	private int employeeId;
	private int projectId;
	private double allocationPercentage;
	private String allocatedDate;
	private String releaseDate;

	public AllocationDto() {

	}

	public AllocationDto(
			int employeeId,
			int projectId,
			double allocationPercentage,
			String allocatedDate,
			String releaseDate) {

		this.employeeId = employeeId;
		this.projectId = projectId;
		this.allocationPercentage = allocationPercentage;
		this.allocatedDate = allocatedDate;
		this.releaseDate = releaseDate;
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
}