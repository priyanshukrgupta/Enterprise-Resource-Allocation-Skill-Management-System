package com.erasm.dto;

public class CertificationResponseDto {

	private int id;
	private String certificationName;
	private String issuedBy;
	private String issuedDate;
	private String expiryDate;
	private int employeeId;

	public CertificationResponseDto() {

	}

	public CertificationResponseDto(
			int id,
			String certificationName,
			String issuedBy,
			String issuedDate,
			String expiryDate,
			int employeeId) {
		this.id = id;
		this.certificationName = certificationName;
		this.issuedBy = issuedBy;
		this.issuedDate = issuedDate;
		this.expiryDate = expiryDate;
		this.employeeId = employeeId;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCertificationName() {
		return certificationName;
	}

	public void setCertificationName(String certificationName) {
		this.certificationName = certificationName;
	}

	public String getIssuedBy() {
		return issuedBy;
	}

	public void setIssuedBy(String issuedBy) {
		this.issuedBy = issuedBy;
	}

	public String getIssuedDate() {
		return issuedDate;
	}

	public void setIssuedDate(String issuedDate) {
		this.issuedDate = issuedDate;
	}

	public String getExpiryDate() {
		return expiryDate;
	}

	public void setExpiryDate(String expiryDate) {
		this.expiryDate = expiryDate;
	}

	public int getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
}