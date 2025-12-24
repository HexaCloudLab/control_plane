package com.hexacloud.control.plane.users.model;

import java.time.Instant;
import java.util.UUID;

import com.hexacloud.control.plane.users.enums.UserRole;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@NoArgsConstructor
@Getter
@Setter
public class UsersModel {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID) 
    private UUID id;

    @Column(unique = true, nullable = false)
    private String email;

    private String paswordHash;

    private String name;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    private Instant createdAt = Instant.now();

    
}
