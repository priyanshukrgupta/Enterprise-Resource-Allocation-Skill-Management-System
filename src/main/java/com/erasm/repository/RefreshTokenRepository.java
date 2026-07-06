package com.erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.RefreshToken;

public interface RefreshTokenRepository
		extends JpaRepository<RefreshToken, Integer> {

	RefreshToken findByUserEmail(String email);

	void deleteByUserEmail(String email);
}