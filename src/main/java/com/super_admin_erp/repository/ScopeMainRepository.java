package com.super_admin_erp.repository;

import com.super_admin_erp.model.ScopeMain;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScopeMainRepository extends JpaRepository<ScopeMain, Long> {

    // Find by PO number
    Optional<ScopeMain> findByPoNumber(String poNumber);

    // Check if exists by PO number
    boolean existsByPoNumber(String poNumber);

    // Get all saved POs ordered by date - UPDATED QUERY
    @Query("SELECT sm FROM ScopeMain sm WHERE " +
           "(SELECT COUNT(sd) FROM ScopeDetails sd WHERE sd.poNumber = sm.poNumber) > 0 " +
           "ORDER BY sm.poDate DESC")
    List<ScopeMain> findAllOrderByPoDateDesc();
}