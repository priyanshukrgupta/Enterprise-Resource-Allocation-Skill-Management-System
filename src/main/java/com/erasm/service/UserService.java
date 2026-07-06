package com.erasm.service;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.erasm.config.JwtUtil;
import com.erasm.dto.AuditLogDto;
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

@Service
public class UserService {

	private static final Logger logger =
			LoggerFactory.getLogger(UserService.class);

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private RefreshTokenRepository refreshTokenRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private AuditLogService auditLogService;

	public UserResponseDto registerUser(UserDto userDto) {

		if (userRepository.existsByEmail(userDto.getEmail())) {
			throw new EmailAlreadyExistsException("Email already exists");
		}

		Role role = roleRepository.findById(userDto.getRoleId())
				.orElseThrow(() ->
						new RuntimeException("Role not found"));

		User user = new User();
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setPassword(passwordEncoder.encode(
				userDto.getPassword()));
		user.setActive(true);
		user.setCreatedAt(LocalDateTime.now());
		user.setUpdatedAt(LocalDateTime.now());
		user.setRole(role);

		User savedUser = userRepository.save(user);

		auditLogService.saveAuditLog(
				new AuditLogDto(
						"REGISTER_USER",
						savedUser.getEmail(),
						savedUser.getEmail()));

		return convertToDto(savedUser);
	}

	public String loginUser(LoginDto loginDto) {

		try {
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(
							loginDto.getEmail(),
							loginDto.getPassword()));

			logger.info("User login successful for email={}",
					loginDto.getEmail());

		} catch (Exception e) {
			logger.warn("Invalid login attempt for email={}",
					loginDto.getEmail());
			throw e;
		}

		User user = userRepository.findByEmail(
				loginDto.getEmail());

		if (user == null) {
			throw new UserNotFoundException("User not found");
		}

		String accessToken =
				JwtUtil.generateToken(
						user.getEmail(),
						user.getRole().getRoleName());

		String refreshToken =
				JwtUtil.generateRefreshToken(
						user.getEmail());

		RefreshToken token =
				refreshTokenRepository.findByUserEmail(
						user.getEmail());

		if (token == null) {
			token = new RefreshToken();
			token.setUser(user);
		}

		token.setToken(refreshToken);
		token.setExpiryDate(
				LocalDateTime.now().plusDays(7));

		refreshTokenRepository.save(token);

		auditLogService.saveAuditLog(
				new AuditLogDto(
						"LOGIN_USER",
						user.getEmail(),
						user.getEmail()));

		return accessToken;
	}

	public String refreshToken(String email) {

		RefreshToken refreshToken =
				refreshTokenRepository.findByUserEmail(email);

		if (refreshToken == null) {
			throw new IllegalArgumentException(
					"Refresh token not found");
		}

		return generateNewAccessToken(
				refreshToken.getToken());
	}

	public String generateNewAccessToken(
			String refreshToken) {

		String email =
				JwtUtil.extractEmail(refreshToken);

		User user =
				userRepository.findByEmail(email);

		if (user == null) {
			throw new UserNotFoundException(
					"User not found");
		}

		return JwtUtil.generateToken(
				user.getEmail(),
				user.getRole().getRoleName());
	}

	@Transactional
	public String logoutUser(String email) {

		RefreshToken refreshToken =
				refreshTokenRepository.findByUserEmail(
						email);

		if (refreshToken == null) {
			throw new IllegalStateException(
					"User already logged out");
		}

		refreshTokenRepository.deleteByUserEmail(
				email);

		auditLogService.saveAuditLog(
				new AuditLogDto(
						"LOGOUT_USER",
						email,
						email));

		return "Logout successful";
	}

	public String changePassword(
			ChangePasswordDto changePasswordDto) {

		User user = userRepository.findById(
				changePasswordDto.getUserId())
				.orElseThrow(() ->
						new UserNotFoundException(
								"User not found"));

		if (!passwordEncoder.matches(
				changePasswordDto.getOldPassword(),
				user.getPassword())) {

			throw new IllegalArgumentException(
					"Old password is incorrect");
		}

		user.setPassword(
				passwordEncoder.encode(
						changePasswordDto.getNewPassword()));

		user.setUpdatedAt(LocalDateTime.now());

		userRepository.save(user);

		auditLogService.saveAuditLog(
				new AuditLogDto(
						"CHANGE_PASSWORD",
						user.getEmail(),
						user.getEmail()));

		return "Password changed successfully";
	}

	public UserResponseDto getUserById(int id) {

		User user = userRepository.findById(id)
				.orElseThrow(() ->
						new UserNotFoundException(
								"User not found"));

		return convertToDto(user);
	}

	public UserResponseDto updateUser(
			int id,
			UserDto userDto) {

		User user = userRepository.findById(id)
				.orElseThrow(() ->
						new UserNotFoundException(
								"User not found"));

		if (!user.getEmail().equals(
				userDto.getEmail())
				&& userRepository.existsByEmail(
						userDto.getEmail())) {

			throw new EmailAlreadyExistsException(
					"Email already exists");
		}

		Role role = roleRepository.findById(
				userDto.getRoleId())
				.orElseThrow(() ->
						new RuntimeException(
								"Role not found"));

		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		user.setRole(role);
		user.setUpdatedAt(LocalDateTime.now());

		User updatedUser =
				userRepository.save(user);

		auditLogService.saveAuditLog(
				new AuditLogDto(
						"UPDATE_USER",
						user.getEmail(),
						user.getEmail()));

		return convertToDto(updatedUser);
	}

	@Transactional
	public String deleteUser(int id) {

		User user = userRepository.findById(id)
				.orElseThrow(() ->
						new UserNotFoundException(
								"User not found"));

		RefreshToken refreshToken =
				refreshTokenRepository.findByUserEmail(
						user.getEmail());

		if (refreshToken != null) {
			refreshTokenRepository.delete(
					refreshToken);
		}

		userRepository.delete(user);

		auditLogService.saveAuditLog(
				new AuditLogDto(
						"DELETE_USER",
						user.getEmail(),
						user.getEmail()));

		return "User deleted successfully";
	}

	public User getUserByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	private UserResponseDto convertToDto(User user) {

		return new UserResponseDto(
				user.getId(),
				user.getName(),
				user.getEmail(),
				user.isActive(),
				user.getRole().getId(),
				user.getRole().getRoleName()
		);
	}
}