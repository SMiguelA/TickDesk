package com.HelpDesk.TickDesk.domain.services;

import com.HelpDesk.TickDesk.persistance.entities.UserEntity;
import com.HelpDesk.TickDesk.persistance.entityRepositories.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public Page<UserEntity> getUsers(int page, int elements){
        PageRequest pageRequest = PageRequest.of(page, elements);
        return this.userRepository.findAll(pageRequest);
    }
    public UserEntity getUserById(Long id){
        return this.userRepository.findById(id).orElse(null);
    }

    public boolean addUser(UserEntity user) {
        boolean emailExists = this.userRepository.findFirstByEmail(user.getEmail());
        if (!emailExists) {
            this.userRepository.save(user);
        }

        return !emailExists;
    }
}
