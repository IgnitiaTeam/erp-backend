package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.UserMenuAssignment;

public interface UserMenuAssignmentRepository extends JpaRepository<UserMenuAssignment, Long>  {

	 List<UserMenuAssignment> findByUserId(Long userId);
	    void deleteByUserId(Long userId);
	    void deleteByUserIdAndMenuId(Long userId, Long menuId);


	    // Custom query to fetch only menu IDs assigned to a user
	    @Query("SELECT u.menuId FROM UserMenuAssignment u WHERE u.userId = :userId")
	    List<Long> findMenuIdsByUserId(Long userId);
	    
	    void deleteByMenuId(Long menuId);
//	    List<UserMenuAssignment> findByUserEmail(String userEmail);
}
