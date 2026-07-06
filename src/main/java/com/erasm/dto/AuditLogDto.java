package com.erasm.dto;

public class AuditLogDto {

	private String action;
	private String createdBy;
	private String modifiedBy;

	public AuditLogDto() {

	}

	public AuditLogDto(String action, String createdBy, String modifiedBy) {
		this.action = action;
		this.createdBy = createdBy;
		this.modifiedBy = modifiedBy;
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}
}