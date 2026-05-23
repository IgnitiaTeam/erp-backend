//package com.super_admin_erp.repository;
//
//import java.util.List;
//
//import org.springframework.data.jpa.repository.JpaRepository;
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.query.Param;
//
//import com.super_admin_erp.model.CustomerOfficeMaster;
//
//public interface CustomerOfficeMasterRepository extends JpaRepository<CustomerOfficeMaster, String>{
//
//	
////	@Query(value = "SELECT customer_office_id FROM customer_office_master ORDER BY customer_id DESC LIMIT 1", nativeQuery = true)
////    String findLastCustomerOfficeId();
//	
//	  @Query(value = "SELECT customer_office_id FROM customer_office_master ORDER BY CAST(SUBSTRING(customer_office_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
//	  String findLastCustomerOfficeId();
//	  
//	  @Query(value = "SELECT * FROM customer_office_master c where c.customer_id = :customerId",nativeQuery = true)
//	  List<CustomerOfficeMaster> findListByCustomerId(@Param("customerId") String customerID);
//
//}


package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.CustomerOfficeMaster;

public interface CustomerOfficeMasterRepository extends JpaRepository<CustomerOfficeMaster, String>{

	
//	@Query(value = "SELECT customer_office_id FROM customer_office_master ORDER BY customer_id DESC LIMIT 1", nativeQuery = true)
//    String findLastCustomerOfficeId();
	
	  @Query(value = "SELECT customer_office_id FROM customer_office_master ORDER BY CAST(SUBSTRING(customer_office_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastCustomerOfficeId();
	  
	  @Query(value = "SELECT * FROM customer_office_master c where c.customer_id = :customerId",nativeQuery = true)
	  List<CustomerOfficeMaster> findListByCustomerId(@Param("customerId") String customerID);
	  
	  @Query("SELECT DISTINCT co.officeDistrict " +
		       "FROM CustomerOfficeMaster co " +
		       "WHERE co.customerOfficeId IN :officeIds")
		List<String> findDistrictsForOffices(@Param("officeIds") List<String> officeIds);

	  @Query("SELECT co.customerOfficeId " +
		       "FROM CustomerOfficeMaster co " +
		       "WHERE co.officeDistrict = :district " +
		       "AND co.customerOfficeId IN :officeIds")
		List<String> findOfficeIdsByDistrict(
		        @Param("district") String district,
		        @Param("officeIds") List<String> officeIds);


}
