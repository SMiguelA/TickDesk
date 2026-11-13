package com.HelpDesk.TickDesk.web.controllers;

import com.HelpDesk.TickDesk.domain.services.UserService;
import com.HelpDesk.TickDesk.persistance.entities.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<Page<UserEntity>> getAllUsers(@RequestParam int page, @RequestParam int elements){
        return ResponseEntity.ok(this.userService.getUsers(page, elements));
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserEntity> getById(@PathVariable Long id){
        return ResponseEntity.ok(this.userService.getUserById(id));
    }

    @PostMapping
    public ResponseEntity<Boolean> addUser(@RequestBody UserEntity user){
        boolean created = this.userService.addUser(user);
        if(!created) return ResponseEntity.status(409).body(false);
        return ResponseEntity.ok(true);
    }
}
