package com.erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.ResourceRequestDto;
import com.erasm.dto.ResourceRequestResponseDto;
import com.erasm.entity.Project;
import com.erasm.entity.ResourceRequest;
import com.erasm.entity.Skill;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.repository.SkillRepository;

@Service
public class ResourceRequestService {

	@Autowired
	private ResourceRequestRepository resourceRequestRepository;

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private SkillRepository skillRepository;

	public ResourceRequestResponseDto createRequest(ResourceRequestDto dto) {

		Project project = projectRepository.findById(dto.getProjectId())
				.orElseThrow(() -> new RuntimeException("Project not found"));

		Skill skill = skillRepository.findById(dto.getSkillId())
				.orElseThrow(() -> new RuntimeException("Skill not found"));

		ResourceRequest request = new ResourceRequest();
		request.setProject(project);
		request.setSkill(skill);
		request.setRequiredCount(dto.getRequiredCount());
		request.setFulfilledCount(0);
		request.setStatus("DRAFT");

		return convertToDto(resourceRequestRepository.save(request));
	}

	public List<ResourceRequestResponseDto> getAllRequests() {
		return resourceRequestRepository.findAll()
				.stream()
				.map(this::convertToDto)
				.toList();
	}

	public ResourceRequestResponseDto getRequestById(int id) {
		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Request not found"));

		return convertToDto(request);
	}

	public ResourceRequestResponseDto updateRequest(int id, ResourceRequestDto dto) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Request not found"));

		if (!request.getStatus().equals("DRAFT")) {
			throw new RuntimeException(
					"Only DRAFT requests can be updated");
		}

		Project project = projectRepository.findById(dto.getProjectId())
				.orElseThrow(() -> new RuntimeException("Project not found"));

		Skill skill = skillRepository.findById(dto.getSkillId())
				.orElseThrow(() -> new RuntimeException("Skill not found"));

		request.setProject(project);
		request.setSkill(skill);
		request.setRequiredCount(dto.getRequiredCount());

		return convertToDto(resourceRequestRepository.save(request));
	}

	public ResourceRequestResponseDto submitRequest(int id) {
		return updateStatus(id, "DRAFT", "SUBMITTED");
	}

	public ResourceRequestResponseDto reviewRequest(int id) {
		return updateStatus(id, "SUBMITTED", "REVIEW");
	}

	public ResourceRequestResponseDto approveRequest(int id) {
		return updateStatus(id, "REVIEW", "APPROVED");
	}

	public ResourceRequestResponseDto rejectRequest(int id) {
		return updateStatus(id, "REVIEW", "REJECTED");
	}

	public ResourceRequestResponseDto allocateRequest(int id) {
		return updateStatus(id, "APPROVED", "ALLOCATED");
	}

	public ResourceRequestResponseDto completeRequest(int id) {
		return updateStatus(id, "ALLOCATED", "COMPLETED");
	}

	public String closeRequest(int id) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Request not found"));

		if (!request.getStatus().equals("COMPLETED")) {
			throw new RuntimeException(
					"Only COMPLETED requests can be closed");
		}

		request.setStatus("CLOSED");

		resourceRequestRepository.save(request);

		return "Request closed successfully";
	}

	private ResourceRequestResponseDto updateStatus(
			int id,
			String currentStatus,
			String newStatus) {

		ResourceRequest request = resourceRequestRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Request not found"));

		if (!request.getStatus().equals(currentStatus)) {
			throw new RuntimeException(
					"Invalid status transition");
		}

		request.setStatus(newStatus);

		return convertToDto(resourceRequestRepository.save(request));
	}

	private ResourceRequestResponseDto convertToDto(
			ResourceRequest request) {

		return new ResourceRequestResponseDto(
				request.getId(),
				request.getRequiredCount(),
				request.getFulfilledCount(),
				request.getStatus(),
				request.getProject().getId(),
				request.getSkill().getId()
		);
	}
}