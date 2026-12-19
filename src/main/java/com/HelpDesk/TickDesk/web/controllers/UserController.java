package com.HelpDesk.TickDesk.web.controllers;

import com.HelpDesk.TickDesk.domain.dto.user.AgentUserDto;
import com.HelpDesk.TickDesk.domain.dto.user.UpdateSupUserDto;
import com.HelpDesk.TickDesk.domain.dto.user.UpdateUserDto;
import com.HelpDesk.TickDesk.domain.dto.user.UserDto;
import com.HelpDesk.TickDesk.domain.services.UserService;
import com.HelpDesk.TickDesk.persistance.entities.enums.Role;
import com.HelpDesk.TickDesk.persistance.entityRepositories.upsertStatus.UpsertResult;
import com.HelpDesk.TickDesk.persistance.entityRepositories.upsertStatus.UpsertStatus;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Page<UserDto>> getAllUsers(@RequestParam int page, @RequestParam(required = false) Role role, @RequestParam(required = false) Boolean active){
        return ResponseEntity.ok(this.userService.getUsers(role, active, page, 10));
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getById(@PathVariable UUID id){
        return ResponseEntity.ok(this.userService.getUserById(id));
    }
    @GetMapping("/{id}/{agent}")
    public ResponseEntity<AgentUserDto> getById(@PathVariable UUID id, @PathVariable String agent){
        return ResponseEntity.ok(this.userService.getUserById(id, agent));
    }

    @PostMapping
    public ResponseEntity<UserDto> addUser(@RequestBody UserDto userDto){
        UpsertResult result = this.userService.addUser(userDto);
        if(result.status() == UpsertStatus.CREATED) return ResponseEntity.status(HttpStatus.CREATED).body(result.entity());
        return ResponseEntity.ok(result.entity());
    }
    @PutMapping
    public ResponseEntity<UserDto> updateUser(@RequestBody UpdateUserDto user, @RequestParam UUID id){
        UpsertResult result = this.userService.updateUser(user, id);
        if(result.status() == UpsertStatus.CREATED) return ResponseEntity.status(HttpStatus.CREATED).body(result.entity());
        return ResponseEntity.ok(result.entity());
    }
    @PatchMapping("/{id}")
    public ResponseEntity<UserDto> changeRolStatus(@PathVariable UUID id, @RequestBody UpdateSupUserDto updateSupUserDto){
        return ResponseEntity.ok(this.userService.changeRolStatus(id, updateSupUserDto));
    }
}
