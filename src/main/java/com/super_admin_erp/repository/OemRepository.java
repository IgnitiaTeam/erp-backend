package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.Oem;

public interface OemRepository extends JpaRepository<Oem, String>{
//	26-08-2025 commented 12:50PM
//	@Query("SELECT MAX(CAST(SUBSTRING(o.oemId, 2) AS long)) FROM OemRegister o")
//    Long findMaxCounter();
	
	
	 @Query(value = "SELECT oem_id FROM oem ORDER BY CAST(SUBSTRING(oem_id FROM 2) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastOemId();
}
