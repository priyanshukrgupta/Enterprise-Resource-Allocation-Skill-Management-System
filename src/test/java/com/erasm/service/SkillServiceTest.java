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

import com.erasm.dto.SkillDto;
import com.erasm.dto.SkillResponseDto;
import com.erasm.entity.Skill;
import com.erasm.exception.SkillNotFoundException;
import com.erasm.repository.SkillRepository;

@ExtendWith(MockitoExtension.class)
public class SkillServiceTest {

	@Mock
	private SkillRepository skillRepository;

	@InjectMocks
	private SkillService skillService;

	private SkillDto skillDto;
	private Skill skill;

	@BeforeEach
	void setup() {

		skillDto = new SkillDto();
		skillDto.setSkillName("Java");
		skillDto.setDescription("Backend Development");

		skill = new Skill();
		skill.setId(1);
		skill.setSkillName("Java");
		skill.setDescription("Backend Development");
	}

	@Test
	void testSaveSkill() {

		when(skillRepository.save(
				org.mockito.ArgumentMatchers.any(Skill.class)))
				.thenReturn(skill);

		SkillResponseDto saved =
				skillService.saveSkill(skillDto);

		assertNotNull(saved);
		assertEquals("Java", saved.getSkillName());
	}

	@Test
	void testGetSkillById() {

		when(skillRepository.findById(1))
				.thenReturn(Optional.of(skill));

		SkillResponseDto result =
				skillService.getSkillById(1);

		assertEquals(1, result.getId());
	}

	@Test
	void testUpdateSkill() {

		when(skillRepository.findById(1))
				.thenReturn(Optional.of(skill));

		when(skillRepository.save(skill))
				.thenReturn(skill);

		SkillResponseDto updated =
				skillService.updateSkill(1, skillDto);

		assertEquals("Java", updated.getSkillName());
	}

	@Test
	void testDeleteSkill() {

		when(skillRepository.findById(1))
				.thenReturn(Optional.of(skill));

		String result = skillService.deleteSkill(1);

		assertEquals("Skill deleted successfully", result);
	}

	@Test
	void testSkillNotFound() {

		when(skillRepository.findById(1))
				.thenReturn(Optional.empty());

		assertThrows(SkillNotFoundException.class,
				() -> skillService.getSkillById(1));
	}
}