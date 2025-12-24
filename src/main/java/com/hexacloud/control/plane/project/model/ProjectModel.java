package com.hexacloud.control.plane.project.model;

import java.time.Instant;
import java.util.UUID;

import com.hexacloud.control.plane.account.model.AccountModel;
import com.hexacloud.control.plane.project.enums.ProjectStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "projects")
@NoArgsConstructor
@Getter
@Setter
public class ProjectModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @ManyToOne(optional = false)
    private AccountModel account;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status;

    private Instant createdAt = Instant.now();
    
}
