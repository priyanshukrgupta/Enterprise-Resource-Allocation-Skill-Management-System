package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.CertificationDto;
import com.erasm.dto.CertificationResponseDto;
import com.erasm.service.CertificationService;

@RestController
@RequestMapping("/certifications")
public class CertificationController {

	@Autowired
	private CertificationService certificationService;

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@PostMapping
	public CertificationResponseDto saveCertification(
			@RequestBody CertificationDto certificationDto) {

		return certificationService.saveCertification(certificationDto);
	}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE','DELIVERY_MANAGER')")
	@GetMapping
	public List<CertificationResponseDto> getAllCertifications() {

		return certificationService.getAllCertifications();
	}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE','DELIVERY_MANAGER')")
	@GetMapping("/{id}")
	public CertificationResponseDto getCertificationById(
			@PathVariable("id") int id) {

		return certificationService.getCertificationById(id);
	}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@PutMapping("/{id}")
	public CertificationResponseDto updateCertification(
			@PathVariable("id") int id,
			@RequestBody CertificationDto certificationDto) {

		return certificationService.updateCertification(id, certificationDto);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public String deleteCertification(
			@PathVariable("id") int id) {

		return certificationService.deleteCertification(id);
	}
}