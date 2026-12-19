package com.HelpDesk.TickDesk.persistance.ActionsEntitiesRepository.repository;

import com.HelpDesk.TickDesk.domain.dto.user.UpdateSupUserDto;
import com.HelpDesk.TickDesk.domain.dto.user.UpdateUserDto;
import com.HelpDesk.TickDesk.domain.dto.user.UserDto;
import com.HelpDesk.TickDesk.persistance.entities.enums.Role;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.UUID;


public interface UserActionsRepository {
    Page<UserDto> getAll(Role role, Boolean isActive, PageRequest pageRequest);
    UserDto getById(UUID id);
    UserDto createUser(UserDto userDto);
    UserDto updateUser(UpdateUserDto user, UUID id);
    UserDto changeRolStatus(UUID id, UpdateSupUserDto updateUserSupDto);
}
