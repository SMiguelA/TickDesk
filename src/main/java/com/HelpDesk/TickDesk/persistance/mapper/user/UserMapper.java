package com.HelpDesk.TickDesk.persistance.mapper.user;

import com.HelpDesk.TickDesk.domain.dto.user.UserDto;
import com.HelpDesk.TickDesk.persistance.entities.user.UserEntity;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;



@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "name", target = "name")
    @Mapping(source = "lastName", target = "lastName")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "password", target = "password")
    @Mapping(source = "role", target = "role")
    @Mapping(source = "avatarUrl", target = "avatarUrl")
    @Mapping(source = "createdAt", target = "createdAt")
    @Mapping(source = "active", target = "isActive")
    UserDto toDto(UserEntity userEntity);

    default Page<UserDto> toDtoPage(Page<UserEntity> userEntityPage) {
        return userEntityPage.map(this::toDto);
    }

    @InheritInverseConfiguration
    @Mapping(target = "userId", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    UserEntity toEntity(UserDto userDto);
}
