package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.FinancialYear;

public interface FinancialYearRepository extends JpaRepository<FinancialYear, String> {

    @Query(value = """
        SELECT fy_id
        FROM financial_year
        ORDER BY CAST(SUBSTRING(fy_id FROM 3) AS INTEGER) DESC 
        LIMIT 1
    """, nativeQuery = true)
    String findLastFyId();

    Optional<FinancialYear> findByEndDate(LocalDate endDate);


    // ✅ Correct way to fetch previous FY based on start date
    @Query(value = """
        SELECT * 
        FROM financial_year 
        WHERE start_date < :currentStart 
        ORDER BY start_date DESC 
        LIMIT 1
    """, nativeQuery = true)
    FinancialYear findPreviousFy(LocalDate currentStart);
    
    Optional<FinancialYear> findByDisplayName(String displayName);
}
