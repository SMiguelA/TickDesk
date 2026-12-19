package com.HelpDesk.TickDesk.persistance.ActionsEntitiesRepository;

import com.HelpDesk.TickDesk.domain.dto.user.*;
import com.HelpDesk.TickDesk.persistance.ActionsEntitiesRepository.repository.UserActionsRepository;
import com.HelpDesk.TickDesk.persistance.entities.user.AgentUserEntity;
import com.HelpDesk.TickDesk.persistance.entities.user.UserEntity;
import com.HelpDesk.TickDesk.persistance.entities.enums.Role;
import com.HelpDesk.TickDesk.persistance.entityRepositories.AgentUserRepository;
import com.HelpDesk.TickDesk.persistance.entityRepositories.UserRepository;
import com.HelpDesk.TickDesk.persistance.mapper.user.AgentMapper;
import com.HelpDesk.TickDesk.persistance.mapper.user.UserMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


@Repository
public class UserEntityRepository implements UserActionsRepository {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final AgentMapper agentMapper;
    private final AgentUserRepository agentUserRepository;

    public UserEntityRepository(UserRepository userRepository, UserMapper userMapper, AgentMapper agentMapper, AgentUserRepository agentUserRepository){
        this.userMapper = userMapper;
        this.userRepository = userRepository;
        this.agentMapper = agentMapper;
        this.agentUserRepository = agentUserRepository;
    }

    @Override
    public Page<UserDto> getAll(Role role, Boolean isActive, PageRequest pageRequest) {
        return this.userMapper.toDtoPage(this.userRepository.findWithFilter(isActive, role, pageRequest));
    }

    @Override
    public UserDto getById(UUID id) {
        return this.userMapper.toDto(this.userRepository.findById(id).orElse(null));
    }
    public AgentUserDto getById(UUID id, String flag) {
        return this.agentMapper.toDto(this.agentUserRepository.findById(id).orElse(null));
    }

    @Transactional
    @Override
    public UserDto createUser(UserDto userDto) {
        if(this.userRepository.getByEmail(userDto.email()) != null) throw new RuntimeException("User already exist.");
        UserEntity userEntity = this.userMapper.toEntity(userDto);
        if(userEntity.getAvatarUrl() == null) userEntity.setAvatarUrl("https://res.cloudinary.com/lqsgryiz/image/upload/v1797518687/defaultUser.png");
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

    @Transactional
    @Override
    public UserDto changeRolStatus(UUID id, UpdateSupUserDto updateUserSupDto){
        UserEntity user = this.userRepository.findById(id).orElse(null);
        if(user == null) throw new RuntimeException("User not found.");

        if(updateUserSupDto.isActive() != null) user.setActive(updateUserSupDto.isActive());
        if(updateUserSupDto.role() != null) user.setRole(updateUserSupDto.role());

        if(updateUserSupDto.role() == Role.AGENT) {
            AgentUserEntity agent = new AgentUserEntity();
            agent.setUser(user);
            this.agentUserRepository.save(agent);
        }

        return this.userMapper.toDto(this.userRepository.save(user));
    }
}
