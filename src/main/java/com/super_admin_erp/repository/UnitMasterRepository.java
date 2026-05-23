package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.UnitMaster;

public interface UnitMasterRepository extends JpaRepository< UnitMaster, String>{

	
	  @Query(value = "SELECT unit_id FROM unit_master ORDER BY CAST(SUBSTRING(unit_id FROM 2) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastUnitId();
}
