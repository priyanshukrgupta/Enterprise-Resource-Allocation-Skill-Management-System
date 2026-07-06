package com.erasm.dto;

public class UserResponseDto {

	private int id;
	private String name;
	private String email;
	private boolean active;
	private int roleId;
	private String roleName;

	public UserResponseDto() {

	}

	public UserResponseDto(
			int id,
			String name,
			String email,
			boolean active,
			int roleId,
			String roleName) {
		this.id = id;
		this.name = name;
		this.email = email;
		this.active = active;
		this.roleId = roleId;
		this.roleName = roleName;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public int getRoleId() {
		return roleId;
	}

	public void setRoleId(int roleId) {
		this.roleId = roleId;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
}