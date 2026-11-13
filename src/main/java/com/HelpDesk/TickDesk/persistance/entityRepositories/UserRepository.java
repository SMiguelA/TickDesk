package com.HelpDesk.TickDesk.persistance.entityRepositories;

import com.HelpDesk.TickDesk.persistance.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    boolean findFirstByEmail(String email);
}
