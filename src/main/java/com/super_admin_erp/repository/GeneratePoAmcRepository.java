package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.GeneratePoAmc;

public interface GeneratePoAmcRepository extends JpaRepository<GeneratePoAmc, String>{

	 @Query(value = "SELECT item_id FROM generate_po_amc ORDER BY CAST(SUBSTRING(item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	 String findLastAmcItemId();
}
