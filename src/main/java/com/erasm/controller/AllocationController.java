package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.AllocationDto;
import com.erasm.dto.AllocationResponseDto;
import com.erasm.service.AllocationService;

@RestController
@RequestMapping("/allocations")
public class AllocationController {

	@Autowired
	private AllocationService allocationService;

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PostMapping
	public AllocationResponseDto saveAllocation(
			@RequestBody AllocationDto allocationDto) {

		return allocationService.saveAllocation(allocationDto);
	}

	@PreAuthorize(
			"hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	@GetMapping
	public List<AllocationResponseDto> getAllAllocations() {

		return allocationService.getAllAllocations();
	}

	@PreAuthorize(
			"hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	@GetMapping("/{id}")
	public AllocationResponseDto getAllocationById(
			@PathVariable int id) {

		return allocationService.getAllocationById(id);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PutMapping("/{id}")
	public AllocationResponseDto updateAllocation(
			@PathVariable int id,
			@RequestBody AllocationDto allocationDto) {

		return allocationService.updateAllocation(id, allocationDto);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PutMapping("/release/{id}")
	public String releaseAllocation(
			@PathVariable int id) {

		return allocationService.releaseAllocation(id);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public String deleteAllocation(
			@PathVariable int id) {

		return allocationService.deleteAllocation(id);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PutMapping("/reallocate/{id}/{projectId}")
	public String reallocateEmployee(
			@PathVariable int id,
			@PathVariable int projectId) {

		return allocationService.reallocateEmployee(id, projectId);
	}
}