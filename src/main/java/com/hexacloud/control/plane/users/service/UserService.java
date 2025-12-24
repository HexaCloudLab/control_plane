package com.hexacloud.control.plane.users.service;

import java.util.Optional;
import java.util.UUID;

import com.hexacloud.control.plane.users.model.UsersModel;
import com.hexacloud.control.plane.users.repository.UsersRepository;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UsersRepository repository;

    public UserService(UsersRepository repository) {
        this.repository = repository;
    }


    public UsersModel getByEmail(String email) {
        Optional<UsersModel> user = repository.findByEmail(email);
        return user.orElse(null);
    }

    public UsersModel getById(UUID id) {
        Optional<UsersModel> user = repository.findById(id);
        return user.orElse(null);
    }

}
