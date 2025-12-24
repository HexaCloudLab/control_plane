package com.hexacloud.control.plane.environment.model;

import java.util.UUID;

import com.hexacloud.control.plane.environment.enums.EnvironmentType;
import com.hexacloud.control.plane.project.model.ProjectModel;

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
@Table(name = "environments")
@NoArgsConstructor
@Getter
@Setter
public class EnvironmentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private EnvironmentType type;

    @ManyToOne(optional = false)
    private ProjectModel project;
}
