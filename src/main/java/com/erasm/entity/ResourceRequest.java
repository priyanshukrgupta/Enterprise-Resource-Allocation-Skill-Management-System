package com.erasm.entity;

import jakarta.persistence.*;

@Entity
public class ResourceRequest {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private int requiredCount;
	private int fulfilledCount;
	private String status;

	@ManyToOne
	@JoinColumn(name = "project_id")
	private Project project;

	@ManyToOne
	@JoinColumn(name = "skill_id")
	private Skill skill;

	public ResourceRequest() {
	}

	public ResourceRequest(int id, int requiredCount, int fulfilledCount,
			String status, Project project, Skill skill) {
		this.id = id;
		this.requiredCount = requiredCount;
		this.fulfilledCount = fulfilledCount;
		this.status = status;
		this.project = project;
		this.skill = skill;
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

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}

	public Skill getSkill() {
		return skill;
	}

	public void setSkill(Skill skill) {
		this.skill = skill;
	}
}