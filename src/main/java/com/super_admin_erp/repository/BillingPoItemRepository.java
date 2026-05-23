package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.BillingPoItem;

public interface BillingPoItemRepository extends JpaRepository<BillingPoItem, String >{

	
	 @Query(value = "SELECT item_id FROM billing_po_item ORDER BY CAST(SUBSTRING(item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastBillingPoItemId();
}
