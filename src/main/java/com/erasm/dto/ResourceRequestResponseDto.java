package com.erasm.dto;

public class ResourceRequestResponseDto {

	private int id;
	private int requiredCount;
	private int fulfilledCount;
	private String status;
	private int projectId;
	private int skillId;

	public ResourceRequestResponseDto() {

	}

	public ResourceRequestResponseDto(
			int id,
			int requiredCount,
			int fulfilledCount,
			String status,
			int projectId,
			int skillId) {
		this.id = id;
		this.requiredCount = requiredCount;
		this.fulfilledCount = fulfilledCount;
		this.status = status;
		this.projectId = projectId;
		this.skillId = skillId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getRequiredCount() {
		return requiredCount;
	}

	public void setRequiredCount(int requiredCount) {
		this.requiredCount = requiredCount;
	}

	public int getFulfilledCount() {
		return fulfilledCount;
	}

	public void setFulfilledCount(int fulfilledCount) {
		this.fulfilledCount = fulfilledCount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public int getSkillId() {
		return skillId;
	}

	public void setSkillId(int skillId) {
		this.skillId = skillId;
	}
}