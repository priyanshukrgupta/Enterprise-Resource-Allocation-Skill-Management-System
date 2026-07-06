package com.erasm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erasm.dto.SkillDto;
import com.erasm.dto.SkillResponseDto;
import com.erasm.service.SkillService;

@RestController
@RequestMapping("/skills")
public class SkillController {

	@Autowired
	private SkillService skillService;

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public SkillResponseDto saveSkill(
			@RequestBody SkillDto skillDto) {

		return skillService.saveSkill(skillDto);
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER','EMPLOYEE')")
	@GetMapping
	public List<SkillResponseDto> getAllSkills() {

		return skillService.getAllSkills();
	}

	@PreAuthorize("hasAnyRole('ADMIN','DELIVERY_MANAGER','RESOURCE_MANAGER','EMPLOYEE')")
	@GetMapping("/{id}")
	public SkillResponseDto getSkillById(
			@PathVariable("id") int id) {

		return skillService.getSkillById(id);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping("/{id}")
	public SkillResponseDto updateSkill(
			@PathVariable("id") int id,
			@RequestBody SkillDto skillDto) {

		return skillService.updateSkill(id, skillDto);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/{id}")
	public String deleteSkill(
			@PathVariable("id") int id) {

		return skillService.deleteSkill(id);
	}
}