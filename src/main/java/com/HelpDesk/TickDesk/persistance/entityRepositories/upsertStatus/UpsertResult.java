package com.HelpDesk.TickDesk.persistance.entityRepositories.upsertStatus;

import com.HelpDesk.TickDesk.domain.dto.user.UserDto;

public record UpsertResult(UserDto entity, UpsertStatus status){
}
