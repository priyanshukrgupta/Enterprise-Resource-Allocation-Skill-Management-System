package com.erasm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.erasm.entity.Role;

public interface RoleRepository extends JpaRepository<Role, Integer>{

}