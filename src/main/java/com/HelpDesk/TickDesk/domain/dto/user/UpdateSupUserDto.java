package com.HelpDesk.TickDesk.domain.dto.user;

import com.HelpDesk.TickDesk.persistance.entities.enums.Role;

public record UpdateSupUserDto(
        Role role,
        Boolean isActive
) {
}
