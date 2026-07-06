package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.ResourceRequestDto;
import com.erasm.dto.ResourceRequestResponseDto;
import com.erasm.service.ResourceRequestService;

@RestController
@RequestMapping("/resource-requests")
public class ResourceRequestController {

	@Autowired
	private ResourceRequestService resourceRequestService;

	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	@PostMapping
	public ResourceRequestResponseDto createRequest(
			@RequestBody ResourceRequestDto dto) {

		return resourceRequestService.createRequest(dto);
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	@GetMapping
	public List<ResourceRequestResponseDto> getAllRequests() {
		return resourceRequestService.getAllRequests();
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER')")
	@GetMapping("/{id}")
	public ResourceRequestResponseDto getRequestById(
			@PathVariable int id) {

		return resourceRequestService.getRequestById(id);
	}

	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	@PutMapping("/{id}")
	public ResourceRequestResponseDto updateRequest(
			@PathVariable int id,
			@RequestBody ResourceRequestDto dto) {

		return resourceRequestService.updateRequest(id, dto);
	}

	@PreAuthorize("hasRole('DELIVERY_MANAGER')")
	@PutMapping("/{id}/submit")
	public ResourceRequestResponseDto submitRequest(
			@PathVariable int id) {

		return resourceRequestService.submitRequest(id);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PutMapping("/{id}/review")
	public ResourceRequestResponseDto reviewRequest(
			@PathVariable int id) {

		return resourceRequestService.reviewRequest(id);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PutMapping("/{id}/approve")
	public ResourceRequestResponseDto approveRequest(
			@PathVariable int id) {

		return resourceRequestService.approveRequest(id);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PutMapping("/{id}/reject")
	public ResourceRequestResponseDto rejectRequest(
			@PathVariable int id) {

		return resourceRequestService.rejectRequest(id);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PutMapping("/{id}/allocate")
	public ResourceRequestResponseDto allocateRequest(
			@PathVariable int id) {

		return resourceRequestService.allocateRequest(id);
	}

	@PreAuthorize("hasRole('RESOURCE_MANAGER')")
	@PutMapping("/{id}/complete")
	public ResourceRequestResponseDto completeRequest(
			@PathVariable int id) {

		return resourceRequestService.completeRequest(id);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/close/{id}")
	public String closeRequest(
			@PathVariable int id) {

		return resourceRequestService.closeRequest(id);
	}
}