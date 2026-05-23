package com.super_admin_erp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.CustomerMaster;

public interface CustomerMasterRepository extends JpaRepository<CustomerMaster, String>{
	 
//	@Query(value = "SELECT customer_id FROM customer_master ORDER BY customer_id DESC LIMIT 1", nativeQuery = true)
//	    String findLastCustomerId();
	
	  @Query(value = "SELECT customer_id FROM customer_master ORDER BY CAST(SUBSTRING(customer_id FROM 2) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastCustomerId();
	
	// Check if customer already exists
//    Optional<CustomerMaster> findByCustomerNameAndCustomerTypeAndCustomerDistrict(
//            String customerName, String customerType, String customerDistrict);

//    // To get last inserted CID
//    @Query("SELECT c.customerID FROM CustomerMaster c ORDER BY c.customerID DESC LIMIT 1")
//    String findLastCustomerId();
}
