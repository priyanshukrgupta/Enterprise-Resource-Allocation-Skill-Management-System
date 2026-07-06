package com.erasm.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Certification {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String certificationName;
	private String issuedBy;
	private String issuedDate;
	private String expiryDate;

	@ManyToOne
	@JoinColumn(name = "employee_id")
	private Employee employee;

	public Certification() {

	}

	public Certification(int id, String certificationName, String issuedBy, String issuedDate, String expiryDate,
			Employee employee) {
		this.id = id;
		this.certificationName = certificationName;
		this.issuedBy = issuedBy;
		this.issuedDate = issuedDate;
		this.expiryDate = expiryDate;
		this.employee = employee;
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

	public Employee getEmployee() {
		return employee;
	}

	public void setEmployee(Employee employee) {
		this.employee = employee;
	}

	@Override
	public String toString() {
		return "Certification [id=" + id + ", certificationName=" + certificationName + ", issuedBy=" + issuedBy
				+ "]";
	}
}