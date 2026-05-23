package com.super_admin_erp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.model.DashboardMenu;
import com.super_admin_erp.model.UserMenu;
import com.super_admin_erp.model.UserMenuAssignment;
import com.super_admin_erp.repository.DashboardMenuRepository;
import com.super_admin_erp.repository.UserMenuAssignmentRepository;
import com.super_admin_erp.repository.UserMenuRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class DashboardMenuService {
	
	private final DashboardMenuRepository dashboardMenuRepository;
	
	
	 @Autowired
	    private UserMenuAssignmentRepository userMenuAssignmentRepository;
//	    public List<UserMenuAssignment> getMenusByUserEmail(String email) {
//	        return userMenuAssignmentRepository.findByUserEmail(email);
//	    }
	    
//	    
//	    @Transactional
//    public ApiResponse createMenu(UserMenu menu) {
//        if (userMenuRepository.existsByMenuName(menu.getMenuName())) {
//            return new ApiResponse("fail", "Menu already exists", null);
//        }
//        UserMenu saved = userMenuRepository.save(menu);
//        return new ApiResponse("success", "Menu created", saved);
//    }
	    @Transactional(readOnly = true)
    public List<DashboardMenu> getAllMenus() {
        return dashboardMenuRepository.findAll();
    }
	    
//	    @Transactional(readOnly = true)
//	    public List<UserMenu> getAllMenus() {
//	        return userMenuRepository.findAll();
//	    }
	    
//
//	    @Transactional
//    public ApiResponse deleteMenu(Long id) {
//        userMenuRepository.deleteById(id);
//        return new ApiResponse("success", "Menu deleted", null);
//    }
//	    
//	    @Transactional
//	    public ApiResponse deleteMenuWithAssignments(Long menuId) {
//	        if (!userMenuRepository.existsById(menuId)) {
//	            return new ApiResponse("fail", "Menu not found", null);
//	        }
//
//	        // Step 1: Delete all assignments where this menu is used
//	        userMenuAssignmentRepository.deleteByMenuId(menuId);
//
//	        // Step 2: Delete the menu itself
//	        userMenuRepository.deleteById(menuId);
//
//	        return new ApiResponse("success", "Menu and its assignments deleted", null);
//	    }
}
