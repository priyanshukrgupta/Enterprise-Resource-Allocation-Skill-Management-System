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

import com.erasm.dto.ResourceRequestDto;
import com.erasm.dto.ResourceRequestResponseDto;
import com.erasm.entity.Project;
import com.erasm.entity.ResourceRequest;
import com.erasm.entity.Skill;
import com.erasm.repository.ProjectRepository;
import com.erasm.repository.ResourceRequestRepository;
import com.erasm.repository.SkillRepository;

@ExtendWith(MockitoExtension.class)
public class ResourceRequestServiceTest {

	@Mock
	private ResourceRequestRepository resourceRequestRepository;

	@Mock
	private ProjectRepository projectRepository;

	@Mock
	private SkillRepository skillRepository;

	@InjectMocks
	private ResourceRequestService resourceRequestService;

	private ResourceRequestDto dto;
	private Project project;
	private Skill skill;
	private ResourceRequest request;

	@BeforeEach
	void setup() {

		dto = new ResourceRequestDto();
		dto.setProjectId(1);
		dto.setSkillId(1);
		dto.setRequiredCount(2);

		project = new Project();
		project.setId(1);

		skill = new Skill();
		skill.setId(1);

		request = new ResourceRequest();
		request.setId(1);
		request.setProject(project);
		request.setSkill(skill);
		request.setRequiredCount(2);
		request.setFulfilledCount(0);
		request.setStatus("DRAFT");
	}

	@Test
	void testCreateRequest() {

		when(projectRepository.findById(1))
				.thenReturn(Optional.of(project));

		when(skillRepository.findById(1))
				.thenReturn(Optional.of(skill));

		when(resourceRequestRepository.save(
				org.mockito.ArgumentMatchers.any(ResourceRequest.class)))
				.thenReturn(request);

		ResourceRequestResponseDto saved =
				resourceRequestService.createRequest(dto);

		assertNotNull(saved);
		assertEquals(1, saved.getProjectId());
		assertEquals(1, saved.getSkillId());
	}

	@Test
	void testSubmitRequest() {

		when(resourceRequestRepository.findById(1))
				.thenReturn(Optional.of(request));

		when(resourceRequestRepository.save(request))
				.thenReturn(request);

		ResourceRequestResponseDto result =
				resourceRequestService.submitRequest(1);

		assertEquals("SUBMITTED", result.getStatus());
	}

	@Test
	void testReviewRequest() {

		request.setStatus("SUBMITTED");

		when(resourceRequestRepository.findById(1))
				.thenReturn(Optional.of(request));

		when(resourceRequestRepository.save(request))
				.thenReturn(request);

		ResourceRequestResponseDto result =
				resourceRequestService.reviewRequest(1);

		assertEquals("REVIEW", result.getStatus());
	}

	@Test
	void testApproveRequest() {

		request.setStatus("REVIEW");

		when(resourceRequestRepository.findById(1))
				.thenReturn(Optional.of(request));

		when(resourceRequestRepository.save(request))
				.thenReturn(request);

		ResourceRequestResponseDto result =
				resourceRequestService.approveRequest(1);

		assertEquals("APPROVED", result.getStatus());
	}

	@Test
	void testRejectRequest() {

		request.setStatus("REVIEW");

		when(resourceRequestRepository.findById(1))
				.thenReturn(Optional.of(request));

		when(resourceRequestRepository.save(request))
				.thenReturn(request);

		ResourceRequestResponseDto result =
				resourceRequestService.rejectRequest(1);

		assertEquals("REJECTED", result.getStatus());
	}

	@Test
	void testAllocateRequest() {

		request.setStatus("APPROVED");

		when(resourceRequestRepository.findById(1))
				.thenReturn(Optional.of(request));

		when(resourceRequestRepository.save(request))
				.thenReturn(request);

		ResourceRequestResponseDto result =
				resourceRequestService.allocateRequest(1);

		assertEquals("ALLOCATED", result.getStatus());
	}

	@Test
	void testCompleteRequest() {

		request.setStatus("ALLOCATED");

		when(resourceRequestRepository.findById(1))
				.thenReturn(Optional.of(request));

		when(resourceRequestRepository.save(request))
				.thenReturn(request);

		ResourceRequestResponseDto result =
				resourceRequestService.completeRequest(1);

		assertEquals("COMPLETED", result.getStatus());
	}

	@Test
	void testCloseRequest() {

		request.setStatus("COMPLETED");

		when(resourceRequestRepository.findById(1))
				.thenReturn(Optional.of(request));

		when(resourceRequestRepository.save(request))
				.thenReturn(request);

		String result =
				resourceRequestService.closeRequest(1);

		assertEquals("Request closed successfully", result);
	}

	@Test
	void testRequestNotFound() {

		when(resourceRequestRepository.findById(1))
				.thenReturn(Optional.empty());

		assertThrows(RuntimeException.class,
				() -> resourceRequestService.getRequestById(1));
	}
}