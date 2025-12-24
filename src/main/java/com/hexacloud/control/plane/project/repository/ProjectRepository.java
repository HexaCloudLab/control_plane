package com.hexacloud.control.plane.project.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexacloud.control.plane.project.model.ProjectModel;

public interface ProjectRepository extends JpaRepository<ProjectModel, UUID> {
}
