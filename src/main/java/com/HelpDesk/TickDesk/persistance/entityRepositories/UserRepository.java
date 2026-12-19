package com.HelpDesk.TickDesk.persistance.entityRepositories;

import com.HelpDesk.TickDesk.persistance.entities.user.UserEntity;
import com.HelpDesk.TickDesk.persistance.entities.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface UserRepository extends JpaRepository<UserEntity, UUID> {
    UserEntity findByUserId(UUID userId);
    UserEntity getByEmail(String email);

    @Query(value = "SELECT user FROM UserEntity user " +
            "WHERE (:isActive IS NULL OR user.isActive = :isActive) " +
            "AND (:role IS NULL OR user.role = :role)")
    Page<UserEntity> findWithFilter(@Param("isActive") Boolean isActive, @Param("role") Role role, Pageable pageable);
}
