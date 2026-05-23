package com.super_admin_erp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.dto.CompanyDetailsWithUserCountDto;
import com.super_admin_erp.model.CompanyMaster;

public interface CompanyMasterRepository extends JpaRepository<CompanyMaster, Long>{
	Optional<CompanyMaster> findById(Long companyId);
	CompanyMaster findByCompanyName(String companyName);
//	Optional<CompanyMaster> findById(Long companyId);
	
	 	long countByIsActiveTrue();
	    long countByIsActiveFalse();
	    
	    
//	    boolean existsByCompanyName(String companyName);
	    boolean existsByRegisteredOfficePhone(String phoneNumber);
	    boolean existsByCorporateOfficePhone(String phoneNumber);
	    boolean existsByPanNumber(String panNo);
	    boolean existsByEmail(String email);
	    boolean existsByGstin(String gstin);
//	    boolean existsByETenderId(String etenderId);
	    
	    
//	    @Query(value = """
//		        SELECT dm.id, dm.menu_item_name, dm.path, dm.parent_id, dm.priority
//		        FROM dashboardmenu dm
//		        WHERE dm.id IN (
//		            SELECT a.dashboard_menu_id
//		            FROM user_menu_dashboard_assignment a
//		            WHERE a.menu_id IN (
//		                SELECT b.menu_id
//		                FROM user_menu_assignment b
//		                WHERE b.user_id = :userId
//		            )
//		        )
//		        ORDER BY dm.priority ASC
//		        """, nativeQuery = true)
//		    List<Object[]> findUserDashboardMenusss(@Param("userId") Long userId);
		    
		    
//	    List<CompanyDetailsWithUserCountDto> findByCompanyAndUsersCount();
	    
	    
	    
	    
}
