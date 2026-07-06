package com.erasm.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.erasm.dto.SkillDto;
import com.erasm.dto.SkillResponseDto;
import com.erasm.entity.Skill;
import com.erasm.exception.SkillNotFoundException;
import com.erasm.repository.SkillRepository;

@Service
public class SkillService {

	@Autowired
	private SkillRepository skillRepository;

	public SkillResponseDto saveSkill(SkillDto skillDto) {

		Skill skill = new Skill();
		skill.setSkillName(skillDto.getSkillName());
		skill.setDescription(skillDto.getDescription());

		Skill savedSkill = skillRepository.save(skill);

		return convertToDto(savedSkill);
	}

	public List<SkillResponseDto> getAllSkills() {
		return skillRepository.findAll()
				.stream()
				.map(this::convertToDto)
				.toList();
	}

	public SkillResponseDto getSkillById(int id) {

		Skill skill = skillRepository.findById(id)
				.orElseThrow(() ->
						new SkillNotFoundException("Skill not found"));

		return convertToDto(skill);
	}

	public SkillResponseDto updateSkill(int id, SkillDto skillDto) {

		Skill skill = skillRepository.findById(id)
				.orElseThrow(() ->
						new SkillNotFoundException("Skill not found"));

		skill.setSkillName(skillDto.getSkillName());
		skill.setDescription(skillDto.getDescription());

		Skill updatedSkill = skillRepository.save(skill);

		return convertToDto(updatedSkill);
	}

	public String deleteSkill(int id) {

		Skill skill = skillRepository.findById(id)
				.orElseThrow(() ->
						new SkillNotFoundException("Skill not found"));

		skillRepository.delete(skill);

		return "Skill deleted successfully";
	}

	private SkillResponseDto convertToDto(Skill skill) {
		return new SkillResponseDto(
				skill.getId(),
				skill.getSkillName(),
				skill.getDescription()
		);
	}
}