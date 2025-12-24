package com.hexacloud.control.plane.resources.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexacloud.control.plane.resources.model.ResourceModel;

public interface ResourceRepository extends JpaRepository<ResourceModel, UUID> {
}
