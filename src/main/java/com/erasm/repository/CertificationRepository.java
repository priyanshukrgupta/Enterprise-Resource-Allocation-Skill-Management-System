package com.erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.Certification;

public interface CertificationRepository extends JpaRepository<Certification, Integer>{

}