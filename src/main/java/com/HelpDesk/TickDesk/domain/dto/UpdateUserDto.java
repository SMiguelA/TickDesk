package com.HelpDesk.TickDesk.domain.dto;

public record UpdateUserDto(
        String name,
        String lastName,
        String email,
        String password,
        String avatarUrl
) {
}
