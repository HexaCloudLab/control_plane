package com.hexacloud.control.plane.environment.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexacloud.control.plane.environment.model.EnvironmentModel;

public interface EnvironmentRepository extends JpaRepository<EnvironmentModel, UUID> {
}
