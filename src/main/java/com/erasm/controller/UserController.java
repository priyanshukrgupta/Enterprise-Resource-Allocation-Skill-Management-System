package com.erasm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.ChangePasswordDto;
import com.erasm.dto.LoginDto;
import com.erasm.dto.UserDto;
import com.erasm.dto.UserResponseDto;
import com.erasm.service.UserService;

@RestController
@RequestMapping("/auth")
public class UserController {

	@Autowired
	private UserService userService;

	@PostMapping("/register")
	public UserResponseDto registerUser(
			@RequestBody UserDto userDto) {

		return userService.registerUser(userDto);
	}

	@PostMapping("/login")
	public String loginUser(
			@RequestBody LoginDto loginDto) {

		return userService.loginUser(loginDto);
	}

	@PostMapping("/refresh/{email}")
	public String refreshToken(
			@PathVariable String email) {

		return userService.refreshToken(email);
	}

	@PreAuthorize("isAuthenticated()")
	@PostMapping("/logout/{email}")
	public String logoutUser(
			@PathVariable String email) {

		return userService.logoutUser(email);
	}

	@PreAuthorize("isAuthenticated()")
	@PutMapping("/change-password")
	public String changePassword(
			@RequestBody ChangePasswordDto changePasswordDto) {

		return userService.changePassword(changePasswordDto);
	}

	@PreAuthorize(
		"hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER','EMPLOYEE','AUDITOR')")
	@GetMapping("/{id}")
	public UserResponseDto getUserById(
			@PathVariable("id") int id) {

		return userService.getUserById(id);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public UserResponseDto updateUser(
			@PathVariable int id,
			@RequestBody UserDto userDto) {

		return userService.updateUser(id, userDto);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public String deleteUser(
			@PathVariable int id) {

		return userService.deleteUser(id);
	}
}