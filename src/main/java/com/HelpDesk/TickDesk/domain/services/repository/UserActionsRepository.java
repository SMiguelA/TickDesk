package com.HelpDesk.TickDesk.domain.services.repository;

import com.HelpDesk.TickDesk.domain.dto.UpdateUserDto;
import com.HelpDesk.TickDesk.domain.dto.UserDto;
import com.HelpDesk.TickDesk.persistance.entityRepositories.upsertStatus.UpsertResult;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.List;

public interface UserActionsRepository {
    Page<UserDto> getAll(PageRequest pageRequest);
    UserDto getById(Long id);
    UserDto createUser(UserDto user);
    UserDto updateUser(UpdateUserDto user, Long id);
}
