package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, String> {


	List<Vendor> findByName(String name);
	
	
	
////	26-08-2025 commented 12:50PM
//	@Query("SELECT MAX(CAST(SUBSTRING(d.distributorId, 2) AS long)) FROM DistributorRegister d")
//    Long findMaxCounter();
	
	  @Query(value = "SELECT vendor_id FROM vendor ORDER BY CAST(SUBSTRING(vendor_id FROM 2) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastVendorId();
	  
	  
	  Vendor findByVendorId(String VendorId);
}
