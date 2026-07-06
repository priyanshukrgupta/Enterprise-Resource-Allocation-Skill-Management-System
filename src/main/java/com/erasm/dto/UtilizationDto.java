package com.erasm.dto;

public class UtilizationDto {

	private int employeeId;
	private double billablePercentage;
	private double benchPercentage;

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}

	public double getBillablePercentage() {
		return billablePercentage;
	}

	public void setBillablePercentage(double billablePercentage) {
		this.billablePercentage = billablePercentage;
	}

	public double getBenchPercentage() {
		return benchPercentage;
	}

	public void setBenchPercentage(double benchPercentage) {
		this.benchPercentage = benchPercentage;
	}
}