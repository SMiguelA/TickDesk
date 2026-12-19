package com.HelpDesk.TickDesk.persistance.entityRepositories;

import com.HelpDesk.TickDesk.persistance.entities.user.AgentUserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AgentUserRepository extends JpaRepository<AgentUserEntity, UUID> {
    Optional<AgentUserEntity> findByUserEmail(String email);
}
