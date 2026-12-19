package com.HelpDesk.TickDesk.domain.services;

import com.HelpDesk.TickDesk.domain.dto.user.AgentUserDto;
import com.HelpDesk.TickDesk.domain.dto.user.UpdateSupUserDto;
import com.HelpDesk.TickDesk.domain.dto.user.UpdateUserDto;
import com.HelpDesk.TickDesk.domain.dto.user.UserDto;
import com.HelpDesk.TickDesk.persistance.ActionsEntitiesRepository.UserEntityRepository;
import com.HelpDesk.TickDesk.persistance.entities.enums.Role;
import com.HelpDesk.TickDesk.persistance.entityRepositories.upsertStatus.UpsertResult;
import com.HelpDesk.TickDesk.persistance.entityRepositories.upsertStatus.UpsertStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {
    private final UserEntityRepository userEntityRepository;

    public UserService(UserEntityRepository userEntityRepository){
        this.userEntityRepository = userEntityRepository;
    }

    public Page<UserDto> getUsers(Role role, Boolean isActive, int page, int elements){
        PageRequest pageRequest = PageRequest.of(page, elements);
        return this.userEntityRepository.getAll(role, isActive, pageRequest);
    }

    public UserDto getUserById(UUID id){
        return this.userEntityRepository.getById(id);
    }
    public AgentUserDto getUserById(UUID id, String flag){
        return this.userEntityRepository.getById(id, flag);
    }

    public UpsertResult addUser(UserDto userDto) {
        return new UpsertResult(this.userEntityRepository.createUser(userDto), UpsertStatus.CREATED);
    }

    public UpsertResult updateUser(UpdateUserDto user, UUID id) {
        return new UpsertResult(this.userEntityRepository.updateUser(user, id), UpsertStatus.UPDATED);
    }

    public UserDto changeRolStatus(UUID id, UpdateSupUserDto updateSupUserDto){
        return this.userEntityRepository.changeRolStatus(id, updateSupUserDto);
    }
}
