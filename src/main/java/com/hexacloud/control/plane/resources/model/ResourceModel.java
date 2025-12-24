package com.hexacloud.control.plane.resources.model;

import java.util.UUID;

import com.hexacloud.control.plane.environment.model.EnvironmentModel;
import com.hexacloud.control.plane.project.model.ProjectModel;
import com.hexacloud.control.plane.resources.enums.ResourceStatus;
import com.hexacloud.control.plane.resources.enums.ResourceType;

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
@Table(name = "resources")
@NoArgsConstructor
@Getter
@Setter

public class ResourceModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    private ResourceType type;

    private String name;

    @Enumerated(EnumType.STRING)
    private ResourceStatus status;

    @ManyToOne(optional = false)
    private ProjectModel project;

    @ManyToOne
    private EnvironmentModel environment;
    

}
