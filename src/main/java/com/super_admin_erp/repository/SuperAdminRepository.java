package com.super_admin_erp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.super_admin_erp.model.SuperAdmin;

public interface SuperAdminRepository extends JpaRepository<SuperAdmin, Long> {
    Optional<SuperAdmin> findBySuperAdminUsernameAndPassword(String username, String password);
    Optional<SuperAdmin> findBySuperAdminUsername(String superAdminUsername);
}