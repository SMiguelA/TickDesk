package com.HelpDesk.TickDesk.persistance.entityRepositories;

import com.HelpDesk.TickDesk.persistance.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {
    UserEntity findByUserId(UUID userId);
    UserEntity getByEmail(String email);
}
