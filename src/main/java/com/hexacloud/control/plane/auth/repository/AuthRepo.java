package com.hexacloud.control.plane.auth.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexacloud.control.plane.auth.model.AuthSession;

@Repository
public interface AuthRepo extends JpaRepository<AuthSession, UUID>{
    
}
