package com.erasm.dto;

public class AuditLogResponseDto {

	private int id;
	private String action;
	private String createdBy;
	private String modifiedBy;
	private String timestamp;

	public AuditLogResponseDto() {

	}

	public AuditLogResponseDto(
			int id,
			String action,
			String createdBy,
			String modifiedBy,
			String timestamp) {
		this.id = id;
		this.action = action;
		this.createdBy = createdBy;
		this.modifiedBy = modifiedBy;
		this.timestamp = timestamp;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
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

	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}
}