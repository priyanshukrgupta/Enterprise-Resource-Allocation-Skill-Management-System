package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.erasm.dto.ProjectAllocationReportDto;
import com.erasm.dto.SkillReportDto;
import com.erasm.dto.UtilizationDto;
import com.erasm.service.ReportService;

@RestController
@RequestMapping("/reports")
public class ReportController {

	@Autowired
	private ReportService reportService;

	@PreAuthorize("hasAnyRole('ADMIN','RESOURCE_MANAGER','AUDITOR')")
	@GetMapping("/skills")
	public List<SkillReportDto> getSkillReport() {

		return reportService.getSkillReport();
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','AUDITOR')")
	@GetMapping("/utilization")
	public List<UtilizationDto> getUtilizationReport() {

		return reportService.getUtilizationReport();
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER','AUDITOR')")
	@GetMapping("/project-allocation")
	public List<ProjectAllocationReportDto> getProjectAllocationReport() {

		return reportService.getProjectAllocationReport();
	}
}