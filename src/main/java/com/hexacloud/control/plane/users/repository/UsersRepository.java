package com.hexacloud.control.plane.users.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexacloud.control.plane.users.model.UsersModel;

public interface UsersRepository extends JpaRepository<UsersModel, UUID> {

    Optional<UsersModel> findByEmail(String email);
}
