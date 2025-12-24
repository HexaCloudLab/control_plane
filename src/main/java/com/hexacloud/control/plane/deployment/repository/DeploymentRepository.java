package com.hexacloud.control.plane.deployment.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexacloud.control.plane.deployment.model.DeploymentModel;

public interface DeploymentRepository extends JpaRepository<DeploymentModel, UUID> {
}
