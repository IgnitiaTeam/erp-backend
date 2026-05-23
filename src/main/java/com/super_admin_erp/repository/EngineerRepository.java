package com.super_admin_erp.repository;

import com.super_admin_erp.model.Engineer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EngineerRepository extends JpaRepository<Engineer, String> {

    // Case-insensitive email lookup (PostgreSQL safe)
    Optional<Engineer> findByEmailIgnoreCase(String email);

    // Fetch engineer name by ID
    @Query("SELECT e.name FROM Engineer e WHERE e.id = :engineerId")
    String findEngineerName(@Param("engineerId") String engineerId);
}
