package com.erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.entity.Role;
import com.erasm.repository.RoleRepository;

@Service
public class RoleService {

	@Autowired
	private RoleRepository roleRepository;

	public Role saveRole(Role role) {
		return roleRepository.save(role);
	}

	public List<Role> getAllRoles() {
		return roleRepository.findAll();
	}

	public Role getRoleById(int id) {
		Role role = roleRepository.findById(id).orElse(null);

		if (role == null) {
			throw new RuntimeException("Role not found");
		}

		return role;
	}

	public Role updateRole(int id, Role role) {
		Role existingRole = roleRepository.findById(id).orElse(null);

		if (existingRole == null) {
			throw new RuntimeException("Role not found");
		}

		existingRole.setRoleName(role.getRoleName());

		return roleRepository.save(existingRole);
	}

	public String deleteRole(int id) {
		Role role = roleRepository.findById(id).orElse(null);

		if (role == null) {
			throw new RuntimeException("Role not found");
		}

		roleRepository.delete(role);

		return "Role deleted successfully";
	}
}