package com.hexacloud.control.plane.domain.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexacloud.control.plane.domain.model.DomainModel;

public interface DomainRepository extends JpaRepository<DomainModel, UUID> {
}
