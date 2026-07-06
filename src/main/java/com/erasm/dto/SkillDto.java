package com.erasm.dto;

public class SkillDto {

	private String skillName;
	private String description;

	public SkillDto() {

	}

	public SkillDto(String skillName, String description) {
		this.skillName = skillName;
		this.description = description;
	}

	public String getSkillName() {
		return skillName;
	}

	public void setSkillName(String skillName) {
		this.skillName = skillName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

}