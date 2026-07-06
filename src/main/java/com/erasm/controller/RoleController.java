package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.entity.Role;
import com.erasm.service.RoleService;

@RestController
@RequestMapping("/roles")
public class RoleController {

	@Autowired
	private RoleService roleService;

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public Role saveRole(
			@RequestBody Role role) {

		return roleService.saveRole(role);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping
	public List<Role> getAllRoles() {

		return roleService.getAllRoles();
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/{id}")
	public Role getRoleById(
			@PathVariable("id") int id) {

		return roleService.getRoleById(id);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public Role updateRole(
			@PathVariable("id") int id,
			@RequestBody Role role) {

		return roleService.updateRole(id, role);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public String deleteRole(
			@PathVariable("id") int id) {

		return roleService.deleteRole(id);
	}
}