package com.erasm.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.AuditLogDto;
import com.erasm.dto.AuditLogResponseDto;
import com.erasm.entity.AuditLog;
import com.erasm.repository.AuditLogRepository;

@Service
public class AuditLogService {

	@Autowired
	private AuditLogRepository auditLogRepository;

	public AuditLogResponseDto saveAuditLog(
			AuditLogDto auditLogDto) {

		AuditLog auditLog = new AuditLog();

		auditLog.setAction(auditLogDto.getAction());
		auditLog.setCreatedBy(auditLogDto.getCreatedBy());
		auditLog.setModifiedBy(auditLogDto.getModifiedBy());
		auditLog.setCreatedDate(LocalDateTime.now());
		auditLog.setModifiedDate(LocalDateTime.now());

		AuditLog savedAuditLog =
				auditLogRepository.save(auditLog);

		return convertToDto(savedAuditLog);
	}

	public List<AuditLogResponseDto> getAllAuditLogs() {

		return auditLogRepository.findAll()
				.stream()
				.map(this::convertToDto)
				.toList();
	}

	public AuditLogResponseDto getAuditLogById(int id) {

		AuditLog auditLog =
				auditLogRepository.findById(id)
				.orElseThrow(() ->
						new RuntimeException(
								"Audit Log not found"));

		return convertToDto(auditLog);
	}

	private AuditLogResponseDto convertToDto(
			AuditLog auditLog) {

		return new AuditLogResponseDto(
				auditLog.getId(),
				auditLog.getAction(),
				auditLog.getCreatedBy(),
				auditLog.getModifiedBy(),
				auditLog.getCreatedDate().toString()
		);
	}
}