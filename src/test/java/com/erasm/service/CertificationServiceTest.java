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

import com.erasm.dto.CertificationDto;
import com.erasm.dto.CertificationResponseDto;
import com.erasm.entity.Certification;
import com.erasm.entity.Employee;
import com.erasm.repository.CertificationRepository;
import com.erasm.repository.EmployeeRepository;

@ExtendWith(MockitoExtension.class)
public class CertificationServiceTest {

	@Mock
	private CertificationRepository certificationRepository;

	@Mock
	private EmployeeRepository employeeRepository;

	@InjectMocks
	private CertificationService certificationService;

	private CertificationDto dto;
	private Employee employee;
	private Certification certification;

	@BeforeEach
	void setup() {

		dto = new CertificationDto();
		dto.setEmployeeId(1);
		dto.setCertificationName("AWS");
		dto.setIssuedBy("Amazon");
		dto.setIssuedDate("2026-07-05");
		dto.setExpiryDate("2029-07-05");

		employee = new Employee();
		employee.setId(1);

		certification = new Certification();
		certification.setId(1);
		certification.setCertificationName("AWS");
		certification.setIssuedBy("Amazon");
		certification.setIssuedDate("2026-07-05");
		certification.setExpiryDate("2029-07-05");
		certification.setEmployee(employee);
	}

	@Test
	void testSaveCertification() {

		when(employeeRepository.findById(1))
				.thenReturn(Optional.of(employee));

		when(certificationRepository.save(
				org.mockito.ArgumentMatchers.any(Certification.class)))
				.thenReturn(certification);

		CertificationResponseDto saved =
				certificationService.saveCertification(dto);

		assertNotNull(saved);
		assertEquals("AWS", saved.getCertificationName());
		assertEquals(1, saved.getEmployeeId());
	}

	@Test
	void testGetCertificationById() {

		when(certificationRepository.findById(1))
				.thenReturn(Optional.of(certification));

		CertificationResponseDto result =
				certificationService.getCertificationById(1);

		assertEquals(1, result.getId());
		assertEquals("AWS", result.getCertificationName());
	}

	@Test
	void testCertificationNotFound() {

		when(certificationRepository.findById(1))
				.thenReturn(Optional.empty());

		assertThrows(RuntimeException.class,
				() -> certificationService.getCertificationById(1));
	}
}