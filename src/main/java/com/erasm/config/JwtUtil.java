package com.erasm.config;

import java.security.Key;
import java.util.Date;

import javax.crypto.spec.SecretKeySpec;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

public class JwtUtil {

	private static final String SECRET_KEY =
			"ERASM_SECRET_KEY_12345678901234567890";

	private static final Key key =
			new SecretKeySpec(
					SECRET_KEY.getBytes(),
					SignatureAlgorithm.HS256.getJcaName());

	public static String generateToken(String email, String role) {
		return Jwts.builder()
				.setSubject(email)
				.claim("role", role)
				.setIssuedAt(new Date())
				.setExpiration(
						new Date(System.currentTimeMillis()
								+ 1000 * 60 * 60))
				.signWith(key)
				.compact();
	}

	public static String generateRefreshToken(String email) {
		return Jwts.builder()
				.setSubject(email)
				.setIssuedAt(new Date())
				.setExpiration(
						new Date(System.currentTimeMillis()
								+ 1000L * 60 * 60 * 24 * 7))
				.signWith(key)
				.compact();
	}

	public static Claims extractClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(key)
				.build()
				.parseClaimsJws(token)
				.getBody();
	}

	public static String extractEmail(String token) {
		return extractClaims(token).getSubject();
	}

	public static String extractRole(String token) {
		return extractClaims(token).get("role", String.class);
	}

	public static boolean isTokenValid(String token) {
		return extractClaims(token)
				.getExpiration()
				.after(new Date());
	}
}