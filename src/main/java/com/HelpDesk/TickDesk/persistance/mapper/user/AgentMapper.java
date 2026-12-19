package com.HelpDesk.TickDesk.persistance.mapper.user;

import com.HelpDesk.TickDesk.domain.dto.user.AgentUserDto;
import com.HelpDesk.TickDesk.persistance.entities.user.AgentUserEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface AgentMapper {
    @Mapping(source = "userId", target = "userId")
    @Mapping(source = "user.name", target = "name")
    @Mapping(source = "user.lastName", target = "lastName")
    @Mapping(source = "user.email", target = "email")
    @Mapping(source = "user.password", target = "password")
    @Mapping(source = "user.role", target = "role")
    @Mapping(source = "user.avatarUrl", target = "avatarUrl")
    @Mapping(source = "user.createdAt", target = "createdAt")
    @Mapping(source = "user.active", target = "isActive")
    @Mapping(source = "aht", target = "aht")
    @Mapping(source = "qa", target = "qa")
    @Mapping(source = "csat", target = "csat")
    @Mapping(source = "ticketHistory", target = "ticketHistory")
    AgentUserDto toDto(AgentUserEntity agentUserEntity);

    @InheritInverseConfiguration
    AgentUserEntity toEntity(AgentUserDto agentUserDto);
}
