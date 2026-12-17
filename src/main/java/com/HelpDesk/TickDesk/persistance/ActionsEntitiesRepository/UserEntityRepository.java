package com.HelpDesk.TickDesk.persistance.ActionsEntitiesRepository;

import com.HelpDesk.TickDesk.domain.dto.UpdateUserDto;
import com.HelpDesk.TickDesk.domain.dto.UserDto;
import com.HelpDesk.TickDesk.domain.services.repository.UserActionsRepository;
import com.HelpDesk.TickDesk.persistance.entities.UserEntity;
import com.HelpDesk.TickDesk.persistance.entityRepositories.UserRepository;
import com.HelpDesk.TickDesk.persistance.mapper.UserMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Repository
public class UserEntityRepository implements UserActionsRepository {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserEntityRepository(UserRepository userRepository, UserMapper userMapper){
        this.userMapper = userMapper;
        this.userRepository = userRepository;
    }

    @Override
    public Page<UserDto> getAll(PageRequest pageRequest) {
        return this.userMapper.toDtoPage(this.userRepository.findAll(pageRequest));
    }

    @Override
    public UserDto getById(UUID id) {
        return this.userMapper.toDto(this.userRepository.findById(id).orElse(null));
    }

    @Transactional
    @Override
    public UserDto createUser(UserDto user) {
        if(this.userRepository.getByEmail(user.email()) != null) throw new RuntimeException("User already exist.");
        UserEntity userEntity = this.userMapper.toEntity(user);
        return this.userMapper.toDto(this.userRepository.save(userEntity));
    }

    @Transactional
    @Override
    public UserDto updateUser(UpdateUserDto updateUserDto, UUID id) {
        UserEntity user = this.userRepository.findById(id).orElse(null);
        if(user == null) throw new RuntimeException("User do not exist");

        if(updateUserDto.name() != null) user.setName(updateUserDto.name());
        if(updateUserDto.lastName() != null) user.setLastName(updateUserDto.lastName());
        if(updateUserDto.email() != null) user.setEmail(updateUserDto.email());
        if(updateUserDto.password() != null) user.setPassword(updateUserDto.password());
        if(updateUserDto.avatarUrl() != null) user.setAvatarUrl(updateUserDto.avatarUrl());

        return this.userMapper.toDto(this.userRepository.save(user));
    }
}
