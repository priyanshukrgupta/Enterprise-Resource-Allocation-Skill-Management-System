package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.AuditLogDto;
import com.erasm.dto.AuditLogResponseDto;
import com.erasm.service.AuditLogService;

@RestController
@RequestMapping("/audit-logs")
public class AuditLogController {

	@Autowired
	private AuditLogService auditLogService;

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public AuditLogResponseDto saveAuditLog(
			@RequestBody AuditLogDto auditLogDto) {

		return auditLogService.saveAuditLog(auditLogDto);
	}

	@PreAuthorize("hasAnyRole('ADMIN','AUDITOR')")
	@GetMapping
	public List<AuditLogResponseDto> getAllAuditLogs() {

		return auditLogService.getAllAuditLogs();
	}

	@PreAuthorize("hasAnyRole('ADMIN','AUDITOR')")
	@GetMapping("/{id}")
	public AuditLogResponseDto getAuditLogById(
			@PathVariable("id") int id) {

		return auditLogService.getAuditLogById(id);
	}
}