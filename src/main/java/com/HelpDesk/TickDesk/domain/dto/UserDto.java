package com.HelpDesk.TickDesk.domain.dto;


import com.HelpDesk.TickDesk.persistance.entities.enums.Role;

import java.time.OffsetDateTime;

public record UserDto(
        Long userId,
        String name,
        String lastName,
        String email,
        String password,
        Role role,
        String avatarUrl,
        OffsetDateTime createdAt
){
}
