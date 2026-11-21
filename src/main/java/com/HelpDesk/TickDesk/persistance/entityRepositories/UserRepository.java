package com.HelpDesk.TickDesk.persistance.entityRepositories;

import com.HelpDesk.TickDesk.persistance.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    UserEntity findByUserId(Long userId);
    UserEntity getByEmail(String email);
}
