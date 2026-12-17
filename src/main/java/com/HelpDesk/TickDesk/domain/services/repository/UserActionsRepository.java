package com.HelpDesk.TickDesk.domain.services.repository;

import com.HelpDesk.TickDesk.domain.dto.UpdateUserDto;
import com.HelpDesk.TickDesk.domain.dto.UserDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.UUID;


public interface UserActionsRepository {
    Page<UserDto> getAll(PageRequest pageRequest);
    UserDto getById(UUID id);
    UserDto createUser(UserDto user);
    UserDto updateUser(UpdateUserDto user, UUID id);
}
