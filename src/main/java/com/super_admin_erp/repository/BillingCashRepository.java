package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.BillingCash;

public interface BillingCashRepository extends JpaRepository<BillingCash, String> {

    BillingCash findByVoucherNo(String voucherNo);

    @Query("""
        SELECT DISTINCT b
        FROM BillingCash b
        LEFT JOIN FETCH b.items
        WHERE b.customerId.customerID = :customerId
    """)
    List<BillingCash> findByCustomerId(@Param("customerId") String customerId);

    @Query("""
        SELECT DISTINCT b
        FROM BillingCash b
        LEFT JOIN FETCH b.items
        WHERE b.customerOfficeId.customerOfficeId = :officeId
    """)
    List<BillingCash> findByCustomerOfficeId(@Param("officeId") String officeId);
}