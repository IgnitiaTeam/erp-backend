package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.BillingCashItem;

public interface BillingCashItemRepository extends JpaRepository<BillingCashItem, String> {

    @Query("""
        SELECT i
        FROM BillingCashItem i
        WHERE i.billingCash.voucherNo = :voucherNo
    """)
    List<BillingCashItem> findByVoucherNo(@Param("voucherNo") String voucherNo);
    
    @Query(value = "select item_id from billing_cash_item order by item_id desc limit 1", nativeQuery = true)
    String findLastBillingCashItemId();
}