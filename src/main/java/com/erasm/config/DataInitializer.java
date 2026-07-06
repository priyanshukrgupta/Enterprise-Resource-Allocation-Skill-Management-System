package com.erasm.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.erasm.entity.Role;
import com.erasm.repository.RoleRepository;

@Component
public class DataInitializer implements CommandLineRunner {

	@Autowired
	private RoleRepository roleRepository;

	@Override
	public void run(String... args) {

		createRoleIfNotExists(
				"ADMIN",
				"System administrator");

		createRoleIfNotExists(
				"DELIVERY_MANAGER",
				"Manages project delivery");

		createRoleIfNotExists(
				"RESOURCE_MANAGER",
				"Manages resource allocation");

		createRoleIfNotExists(
				"EMPLOYEE",
				"Works on assigned projects");

		createRoleIfNotExists(
				"AUDITOR",
				"Views audit logs");
	}

	private void createRoleIfNotExists(
			String roleName,
			String description) {

		boolean exists =
				roleRepository.findAll()
				.stream()
				.anyMatch(role ->
						role.getRoleName()
						.equalsIgnoreCase(roleName));

		if (!exists) {
			Role role = new Role();
			role.setRoleName(roleName);
			role.setDescription(description);
			roleRepository.save(role);
		}
	}
}