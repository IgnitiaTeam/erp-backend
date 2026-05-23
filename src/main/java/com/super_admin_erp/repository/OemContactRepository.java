package com.super_admin_erp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.OemContacts;

public interface OemContactRepository extends JpaRepository<OemContacts, String>{
	
//	26-08-2025 commented 12:50PM
//	@Query("SELECT MAX(CAST(SUBSTRING(o.oemPersonId, 3) AS long)) FROM OemContactPerson o")
//	    Long findMaxCounter();
	
	  @Query(value = "SELECT oem_person_id FROM oem_contacts ORDER BY CAST(SUBSTRING(OEM_person_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastOemContactId();
	 

}
