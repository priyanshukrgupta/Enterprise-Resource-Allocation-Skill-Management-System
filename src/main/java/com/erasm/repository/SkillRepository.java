package com.erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.Skill;

public interface SkillRepository extends JpaRepository<Skill, Integer>{

}