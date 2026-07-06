package com.erasm.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.erasm.dto.AuditLogDto;
import com.erasm.dto.AuditLogResponseDto;
import com.erasm.entity.AuditLog;
import com.erasm.repository.AuditLogRepository;

@ExtendWith(MockitoExtension.class)
public class AuditLogServiceTest {

	@Mock
	private AuditLogRepository auditLogRepository;

	@InjectMocks
	private AuditLogService auditLogService;

	private AuditLogDto dto;
	private AuditLog auditLog;

	@BeforeEach
	void setup() {

		dto = new AuditLogDto();
		dto.setAction("CREATE PROJECT");
		dto.setCreatedBy("Admin");
		dto.setModifiedBy("Admin");

		auditLog = new AuditLog();
		auditLog.setId(1);
		auditLog.setAction("CREATE PROJECT");
		auditLog.setCreatedBy("Admin");
		auditLog.setModifiedBy("Admin");
		auditLog.setCreatedDate(LocalDateTime.now());
		auditLog.setModifiedDate(LocalDateTime.now());
	}

	@Test
	void testSaveAuditLog() {

		when(auditLogRepository.save(
				org.mockito.ArgumentMatchers.any(AuditLog.class)))
				.thenReturn(auditLog);

		AuditLogResponseDto saved =
				auditLogService.saveAuditLog(dto);

		assertNotNull(saved);
		assertEquals("CREATE PROJECT", saved.getAction());
	}

	@Test
	void testGetAuditLogById() {

		when(auditLogRepository.findById(1))
				.thenReturn(Optional.of(auditLog));

		AuditLogResponseDto result =
				auditLogService.getAuditLogById(1);

		assertEquals(1, result.getId());
	}
}