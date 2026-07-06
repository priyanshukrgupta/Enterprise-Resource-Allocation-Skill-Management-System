package com.erasm.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private String employeeCode;
	private String designation;
	private int experience;
	private double billableHours;
	private double benchHours;
	private boolean available;

	@OneToOne
	@JoinColumn(name = "user_id")
	@JsonIgnoreProperties({"password", "employee"})
	private User user;

	@ManyToMany
	@JoinTable(
			name = "employee_skills",
			joinColumns = @JoinColumn(name = "employee_id"),
			inverseJoinColumns = @JoinColumn(name = "skill_id")
	)
	@JsonIgnoreProperties("employees")
	private List<Skill> skills;

	@OneToMany(
			mappedBy = "employee",
			cascade = CascadeType.ALL,
			orphanRemoval = true
	)
	@JsonIgnoreProperties("employee")
	private List<Certification> certifications;

	@OneToMany(
			mappedBy = "employee",
			cascade = CascadeType.ALL,
			orphanRemoval = true
	)
	@JsonIgnoreProperties("employee")
	private List<Allocation> allocations;

	public Employee() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public int getExperience() {
		return experience;
	}

	public void setExperience(int experience) {
		this.experience = experience;
	}

	public double getBillableHours() {
		return billableHours;
	}

	public void setBillableHours(double billableHours) {
		this.billableHours = billableHours;
	}

	public double getBenchHours() {
		return benchHours;
	}

	public void setBenchHours(double benchHours) {
		this.benchHours = benchHours;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public List<Skill> getSkills() {
		return skills;
	}

	public void setSkills(List<Skill> skills) {
		this.skills = skills;
	}

	public List<Certification> getCertifications() {
		return certifications;
	}

	public void setCertifications(List<Certification> certifications) {
		this.certifications = certifications;
	}

	public List<Allocation> getAllocations() {
		return allocations;
	}

	public void setAllocations(List<Allocation> allocations) {
		this.allocations = allocations;
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", employeeCode=" + employeeCode +
				", designation=" + designation + "]";
	}
}