package com.hexacloud.control.plane.domain.model;

import java.time.Instant;
import java.util.UUID;

import com.hexacloud.control.plane.domain.enums.DomainStatus;
import com.hexacloud.control.plane.domain.enums.DomainType;
import com.hexacloud.control.plane.project.model.ProjectModel;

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
@Table(name = "domains")
@NoArgsConstructor
@Getter
@Setter
public class DomainModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String host;

    @Enumerated(EnumType.STRING)
    private DomainType type;

    @Enumerated(EnumType.STRING)
    private DomainStatus status;

    @ManyToOne(optional = false)
    private ProjectModel project;

    private Instant createdAt = Instant.now();
    

}
