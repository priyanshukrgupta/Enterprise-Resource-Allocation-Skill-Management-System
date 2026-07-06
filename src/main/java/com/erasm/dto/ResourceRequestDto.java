package com.erasm.dto;

public class ResourceRequestDto {

	private int projectId;
	private int skillId;
	private int requiredCount;
	private String status;

	public ResourceRequestDto() {

	}

	public ResourceRequestDto(int projectId, int skillId, int requiredCount, String status) {
		this.projectId = projectId;
		this.skillId = skillId;
		this.requiredCount = requiredCount;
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

	public int getRequiredCount() {
		return requiredCount;
	}

	public void setRequiredCount(int requiredCount) {
		this.requiredCount = requiredCount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
}