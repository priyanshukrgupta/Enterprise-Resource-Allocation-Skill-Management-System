package com.erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.erasm.dto.ChangePasswordDto;
import com.erasm.dto.LoginDto;
import com.erasm.dto.UserDto;
import com.erasm.dto.UserResponseDto;
import com.erasm.entity.RefreshToken;
import com.erasm.entity.Role;
import com.erasm.entity.User;
import com.erasm.exception.EmailAlreadyExistsException;
import com.erasm.exception.UserNotFoundException;
import com.erasm.repository.RefreshTokenRepository;
import com.erasm.repository.RoleRepository;
import com.erasm.repository.UserRepository;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

	@Mock
	private UserRepository userRepository;

	@Mock
	private RoleRepository roleRepository;

	@Mock
	private RefreshTokenRepository refreshTokenRepository;

	@Mock
	private BCryptPasswordEncoder passwordEncoder;

	@Mock
	private AuthenticationManager authenticationManager;

	@Mock
	private AuditLogService auditLogService;

	@InjectMocks
	private UserService userService;

	private UserDto userDto;
	private LoginDto loginDto;
	private ChangePasswordDto changePasswordDto;
	private User user;
	private Role role;

	@BeforeEach
	void setup() {

		userDto = new UserDto();
		userDto.setName("Admin");
		userDto.setEmail("admin@gmail.com");
		userDto.setPassword("12345");
		userDto.setRoleId(1);

		loginDto = new LoginDto();
		loginDto.setEmail("admin@gmail.com");
		loginDto.setPassword("12345");

		changePasswordDto = new ChangePasswordDto();
		changePasswordDto.setUserId(1);
		changePasswordDto.setOldPassword("12345");
		changePasswordDto.setNewPassword("67890");

		role = new Role();
		role.setId(1);
		role.setRoleName("ADMIN");

		user = new User();
		user.setId(1);
		user.setName("Admin");
		user.setEmail("admin@gmail.com");
		user.setPassword("encodedPassword");
		user.setActive(true);
		user.setRole(role);
	}

	@Test
	void testRegisterUser() {

		when(userRepository.existsByEmail("admin@gmail.com"))
				.thenReturn(false);

		when(roleRepository.findById(1))
				.thenReturn(Optional.of(role));

		when(passwordEncoder.encode("12345"))
				.thenReturn("encodedPassword");

		when(userRepository.save(
				org.mockito.ArgumentMatchers.any(User.class)))
				.thenReturn(user);

		UserResponseDto saved =
				userService.registerUser(userDto);

		assertNotNull(saved);
		assertEquals("Admin", saved.getName());
	}

	@Test
	void testRegisterUserEmailExists() {

		when(userRepository.existsByEmail("admin@gmail.com"))
				.thenReturn(true);

		assertThrows(EmailAlreadyExistsException.class,
				() -> userService.registerUser(userDto));
	}

	@Test
	void testGetUserById() {

		when(userRepository.findById(1))
				.thenReturn(Optional.of(user));

		UserResponseDto result =
				userService.getUserById(1);

		assertEquals(1, result.getId());
	}

	@Test
	void testChangePassword() {

		when(userRepository.findById(1))
				.thenReturn(Optional.of(user));

		when(passwordEncoder.matches(
				"12345",
				"encodedPassword"))
				.thenReturn(true);

		when(passwordEncoder.encode("67890"))
				.thenReturn("newEncodedPassword");

		String result =
				userService.changePassword(changePasswordDto);

		assertEquals("Password changed successfully", result);
	}

	@Test
	void testLogoutUser() {

		RefreshToken token = new RefreshToken();

		when(refreshTokenRepository.findByUserEmail(
				"admin@gmail.com"))
				.thenReturn(token);

		String result =
				userService.logoutUser("admin@gmail.com");

		assertEquals("Logout successful", result);
	}

	@Test
	void testUserNotFound() {

		when(userRepository.findById(1))
				.thenReturn(Optional.empty());

		assertThrows(UserNotFoundException.class,
				() -> userService.getUserById(1));
	}
}