package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.super_admin_erp.dto.UserDashboardMenuResponseDTO;
import com.super_admin_erp.model.DashboardMenu;
import com.super_admin_erp.model.UserMenuDashboardAssignment;

@Repository
public interface UserMenuDashboardAssignmentRepository  extends JpaRepository<UserMenuDashboardAssignment, Long>{

	
	List<UserMenuDashboardAssignment> findByMenuId(Long menuId);

	  void deleteByMenuId(Long menuId);

			
			
			
			@Query("""
				  SELECT new com.super_admin_erp.dto.UserDashboardMenuResponseDTO(
        dm.id, dm.menu_item_name, dm.path, dm.parent_id, dm.priority
    )
    FROM DashboardMenu dm
    WHERE dm.id IN (
        SELECT a.dashboardMenuId
        FROM UserMenuDashboardAssignment a
        JOIN UserMenuAssignment b ON a.menuId = b.menuId
        WHERE b.userId = :userId
    )
    ORDER BY dm.priority ASC
				""")
				List<UserDashboardMenuResponseDTO> findUserDashboardMenusssEarlier(@Param("userId") Long userId);
			
			
			 @Query(value = """
				        SELECT dm.id, dm.menu_item_name, dm.path, dm.parent_id, dm.priority
				        FROM dashboard_menu dm
				        WHERE dm.id IN (
				            SELECT a.dashboard_menu_id
				            FROM user_menu_dashboard_assignment a
				            WHERE a.menu_id IN (
				                SELECT b.menu_id
				                FROM user_menu_assignment b
				                WHERE b.user_id = :userId
				            )
				        )
				        ORDER BY dm.priority ASC
				        """, nativeQuery = true)
				    List<Object[]> findUserDashboardMenusss(@Param("userId") Long userId);
				    
				    
//				    [[[[[[[[[[[[[[[[Monika New code 09-12]]]]]]]]]]]]]]]]
				    
				  //new code  Monika>>>>>>>>>>>>>>>>
					  @Query(value = """
						        SELECT 
						            um.id as menu_id,
						            um.menu_name,
						            umda.dashboard_menu_id
						        FROM user_menu um
						        LEFT JOIN user_menu_dashboard_assignment umda ON um.id = umda.menu_id
						        ORDER BY um.id, umda.dashboard_menu_id
						        """, nativeQuery = true)
						    List<Object[]> findAllMenuAssignments();
					    
}
