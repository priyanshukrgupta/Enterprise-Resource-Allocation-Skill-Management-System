package com.erasm.service;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.CertificationDto;
import com.erasm.dto.CertificationResponseDto;
import com.erasm.entity.Certification;
import com.erasm.entity.Employee;
import com.erasm.repository.CertificationRepository;
import com.erasm.repository.EmployeeRepository;

@Service
public class CertificationService {

	private static final Logger logger =
			LoggerFactory.getLogger(CertificationService.class);

	@Autowired
	private CertificationRepository certificationRepository;

	@Autowired
	private EmployeeRepository employeeRepository;

	public CertificationResponseDto saveCertification(CertificationDto certificationDto) {

		Employee employee =
				employeeRepository.findById(
						certificationDto.getEmployeeId())
				.orElseThrow(() ->
						new RuntimeException("Employee not found"));

		Certification certification = new Certification();

		certification.setCertificationName(
				certificationDto.getCertificationName());
		certification.setIssuedBy(
				certificationDto.getIssuedBy());
		certification.setIssuedDate(
				certificationDto.getIssuedDate());
		certification.setExpiryDate(
				certificationDto.getExpiryDate());
		certification.setEmployee(employee);

		Certification savedCertification =
				certificationRepository.save(certification);

		logger.info("Certification created successfully");

		return convertToDto(savedCertification);
	}

	public List<CertificationResponseDto> getAllCertifications() {

		return certificationRepository.findAll()
				.stream()
				.map(this::convertToDto)
				.collect(Collectors.toList());
	}

	public CertificationResponseDto getCertificationById(int id) {

		Certification certification =
				certificationRepository.findById(id)
				.orElseThrow(() ->
						new RuntimeException("Certification not found"));

		return convertToDto(certification);
	}

	public CertificationResponseDto updateCertification(
			int id,
			CertificationDto certificationDto) {

		Certification certification =
				certificationRepository.findById(id)
				.orElseThrow(() ->
						new RuntimeException("Certification not found"));

		certification.setCertificationName(
				certificationDto.getCertificationName());
		certification.setIssuedBy(
				certificationDto.getIssuedBy());
		certification.setIssuedDate(
				certificationDto.getIssuedDate());
		certification.setExpiryDate(
				certificationDto.getExpiryDate());

		Certification updatedCertification =
				certificationRepository.save(certification);

		logger.info("Certification updated successfully");

		return convertToDto(updatedCertification);
	}

	public String deleteCertification(int id) {

		Certification certification =
				certificationRepository.findById(id)
				.orElseThrow(() ->
						new RuntimeException("Certification not found"));

		certificationRepository.delete(certification);

		logger.info("Certification deleted successfully");

		return "Certification deleted successfully";
	}

	private CertificationResponseDto convertToDto(
			Certification certification) {

		return new CertificationResponseDto(
				certification.getId(),
				certification.getCertificationName(),
				certification.getIssuedBy(),
				certification.getIssuedDate(),
				certification.getExpiryDate(),
				certification.getEmployee().getId()
		);
	}
}