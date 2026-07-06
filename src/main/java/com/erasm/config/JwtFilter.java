package com.erasm.config;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JwtFilter extends OncePerRequestFilter {

	private static final Logger logger =
			LoggerFactory.getLogger(JwtFilter.class);

	@Autowired
	private CustomUserDetailsService customUserDetailsService;

	@Override
	protected void doFilterInternal(
			HttpServletRequest request,
			HttpServletResponse response,
			FilterChain filterChain)
			throws ServletException, IOException {

		String path = request.getServletPath();

		// Public endpoints
		if (path.equals("/auth/register")
				|| path.equals("/auth/login")
				|| path.startsWith("/auth/refresh")) {

			filterChain.doFilter(request, response);
			return;
		}

		String authHeader = request.getHeader("Authorization");

		if (authHeader != null
				&& authHeader.startsWith("Bearer ")) {

			try {
				String token = authHeader.substring(7);

				if (!JwtUtil.isTokenValid(token)) {
					throw new RuntimeException("Token expired");
				}

				String email = JwtUtil.extractEmail(token);

				UserDetails userDetails =
						customUserDetailsService
						.loadUserByUsername(email);

				UsernamePasswordAuthenticationToken authentication =
						new UsernamePasswordAuthenticationToken(
								userDetails,
								null,
								userDetails.getAuthorities());

				SecurityContextHolder.getContext()
						.setAuthentication(authentication);

			} catch (Exception e) {

				logger.warn("Unauthorized access attempt");

				response.setStatus(
						HttpServletResponse.SC_UNAUTHORIZED);
				response.getWriter().write("Invalid Token");
				return;
			}
		}

		filterChain.doFilter(request, response);
	}
}