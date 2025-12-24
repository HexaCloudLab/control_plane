package com.hexacloud.control.plane.auth.model;

import java.time.Instant;
import java.util.UUID;

import com.hexacloud.control.plane.users.model.UsersModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "sessions")
@NoArgsConstructor
@Getter
@Setter
public class AuthSession {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(optional = false)
    private UsersModel user;

    @Column(nullable = false)
    private String tokenHash;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    @Column(nullable = false)
    private long expiresAt ;

    private long revokedAt;

    private long lastUsedAt;

    private String userAgent;

    private String ip;

    private String device;

}
