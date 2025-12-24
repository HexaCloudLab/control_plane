package com.hexacloud.control.plane.account.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hexacloud.control.plane.account.model.AccountModel;

public interface AccountRepository extends JpaRepository<AccountModel, UUID> {
}
