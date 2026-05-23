package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.VendorContacts;

public interface VendorContactRepository extends JpaRepository<VendorContacts, String>{
//26-08-2025 commented 12:50PM
//	 @Query("SELECT MAX(CAST(SUBSTRING(d.distributorPersonId, 3) AS long)) FROM VendorContacts d")
//	    Long findMaxCounter();
	
	
	  @Query(value = "SELECT vendor_person_id FROM vendor_contacts ORDER BY CAST(SUBSTRING(vendor_person_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastVendorContactId();
	 
	 
}
