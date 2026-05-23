package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.BillingCashLineItem;

public interface BillingCashLineItemRepository extends JpaRepository<BillingCashLineItem, String> {

    @Query("""
        SELECT li
        FROM BillingCashLineItem li
        WHERE li.billingCash.voucherNo = :voucherNo
    """)
    List<BillingCashLineItem> findByVoucherNo(@Param("voucherNo") String voucherNo);

    @Query(value = "select line_item_id from billing_cash_line_item order by line_item_id desc limit 1", nativeQuery = true)
    String findLastBillingCashLineItemId();
}