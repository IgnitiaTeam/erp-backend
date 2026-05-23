package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.TaxMaster;

public interface TaxMasterRepository extends JpaRepository<TaxMaster, String> {
	
	  @Query(value = "SELECT tax_id FROM tax_master ORDER BY CAST(SUBSTRING(tax_id FROM 2) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastTaxId();


}