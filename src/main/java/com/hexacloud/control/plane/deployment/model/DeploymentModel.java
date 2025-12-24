package com.hexacloud.control.plane.deployment.model;

import java.time.Instant;
import java.util.UUID;

import com.hexacloud.control.plane.deployment.enums.DeploymentStatus;

import com.hexacloud.control.plane.resources.model.ResourceModel;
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
@Table(name = "deployments")
@NoArgsConstructor
@Getter
@Setter
public class DeploymentModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;


    @ManyToOne(optional = false)
    private ResourceModel resource;

    private String version;

    @Enumerated(EnumType.STRING)
    private DeploymentStatus status;

    private Instant createdAt = Instant.now();
    
}
