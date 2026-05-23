package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.model.SuperAdmin;
import com.super_admin_erp.model.UserManagement;

@Repository
public interface UserManagementRepository extends JpaRepository<UserManagement, Long>{
	
	Optional<UserManagement> findByUserEmailAndPassword(String username, String password);
	
	Optional<UserManagement> findByUserEmail(String email);
	
//	  @Query("SELECT COUNT(DISTINCT u.companyName) FROM UserManagement u")
//    long countDistinctCompanies();

//    @Query("SELECT COUNT(DISTINCT u.companyName) FROM UserManagement u WHERE u.isActive = true")
//    long countActiveCompanies();

//    @Query("SELECT COUNT(DISTINCT u.companyName) FROM UserManagement u WHERE u.isActive = false")
//    long countDeactiveCompanies();
	

	List<UserManagement>  findByCompanyId(String id);
//	Optional<UserManagement> findByUserEmail(String userEmail);
	
//	 @Query("SELECT ")
//   int countDeactiveCompanies();
	 
	int countByCompanyIdAndUserType(String companyId, String userType);
	
}
