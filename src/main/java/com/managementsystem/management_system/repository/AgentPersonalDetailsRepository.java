package com.managementsystem.management_system.repository;

import com.managementsystem.management_system.entity.AgentPersonalDetailsEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgentPersonalDetailsRepository extends JpaRepository<AgentPersonalDetailsEntity, Long> {
}
