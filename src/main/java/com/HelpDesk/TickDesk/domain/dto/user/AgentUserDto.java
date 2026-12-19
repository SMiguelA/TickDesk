package com.HelpDesk.TickDesk.domain.dto.user;

import com.HelpDesk.TickDesk.persistance.entities.TicketEntity;
import com.HelpDesk.TickDesk.persistance.entities.enums.Role;

import java.time.OffsetDateTime;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public record AgentUserDto(
        UUID userId,
        String name,
        String lastName,
        String email,
        String password,
        Role role,
        String avatarUrl,
        OffsetDateTime createdAt,
        Boolean isActive,
        Map<YearMonth, Long> aht,
        Float qa,
        Float csat,
        List<TicketEntity> ticketHistory
)  implements GeneralUsers {
}
