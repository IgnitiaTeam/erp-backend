package com.super_admin_erp.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.dto.UserMenuDashboardAssignmentDTO;
import com.super_admin_erp.model.UserMenu;
import com.super_admin_erp.model.UserMenuAssignment;
import com.super_admin_erp.model.UserMenuDashboardAssignment;
import com.super_admin_erp.repository.UserMenuAssignmentRepository;
import com.super_admin_erp.repository.UserMenuDashboardAssignmentRepository;
import com.super_admin_erp.repository.UserMenuRepository;
import com.super_admin_erp.repository.UserRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserMenuAssignmentService {

	private final UserMenuAssignmentRepository assignmentRepo;
    private final UserRepository userRepo;
    private final UserMenuRepository menuRepo;

    public ApiResponse assignMenusToUser(Long userId, List<Long> menuIds) {
        if (!userRepo.existsById(userId)) {
            return new ApiResponse("fail", "User not found", null);
        }

        for (Long menuId : menuIds) {
            if (!assignmentRepo.existsById(menuId)) {
                assignmentRepo.save(new UserMenuAssignment(null, userId, menuId));
            }
        }

        return new ApiResponse("success", "Menus assigned", null);
    }

    public ApiResponse getAssignedMenus(Long userId) {
        List<UserMenuAssignment> assignments = assignmentRepo.findByUserId(userId);
        List<UserMenu> menus = assignments.stream()
                .map(a -> menuRepo.findById(a.getMenuId()).orElse(null))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
        return new ApiResponse("success", "Assigned menus", menus);
    }

    public ApiResponse removeAssignedMenu(Long userId, Long menuId) {
        assignmentRepo.deleteByUserIdAndMenuId(userId, menuId);
        return new ApiResponse("success", "Menu removed from user", null);
    }

    public ApiResponse deleteAllAssignmentsOfUser(Long userId) {
        assignmentRepo.deleteByUserId(userId);
        return new ApiResponse("success", "All menu assignments deleted for user", null);
    }
    
    
    @Autowired
    private UserMenuDashboardAssignmentRepository dashboardAssignmentRepo;
    
//    [[[[[[[[[[[[[[[[[Monika New code 09-12]]]]]]]]]]]]]]]]]
    public List<UserMenuDashboardAssignmentDTO> getAllMenuDashboardAssignments() {
        System.out.println("========== FETCHING ALL MENU ASSIGNMENTS ==========");
        System.out.println("Executing query: findAllMenuAssignments()");

        List<Object[]> results = dashboardAssignmentRepo.findAllMenuAssignments();
        System.out.println("✓ Query returned " + results.size() + " rows from database");

        // Group by menuId using LinkedHashMap to maintain order
        Map<Long, UserMenuDashboardAssignmentDTO> menuMap = new LinkedHashMap<>();

        System.out.println("========== PROCESSING QUERY RESULTS ==========");
        for (Object[] row : results) {
            Long menuId = ((Number) row[0]).longValue();
            String menuName = (String) row[1];
            Long dashboardId = row[2] != null ? ((Number) row[2]).longValue() : null;

            System.out.println("Row: MenuID=" + menuId + " | MenuName='" + menuName + "' | DashboardID=" + dashboardId);

            // Get or create DTO for this menu
            UserMenuDashboardAssignmentDTO dto = menuMap.get(menuId);
            if (dto == null) {
                dto = new UserMenuDashboardAssignmentDTO();
                dto.setMenuId(menuId);
                dto.setMenuName(menuName);
                dto.setDashboardMenuIds(new ArrayList<>());
                menuMap.put(menuId, dto);
                System.out.println("  ✓ Created new DTO for menu: '" + menuName + "'");
            }

            // Add dashboard ID if exists
            if (dashboardId != null) {
                dto.getDashboardMenuIds().add(dashboardId);
                System.out.println("  ✓ Added dashboard ID " + dashboardId + " to menu '" + menuName + "'");
            }
        }

        List<UserMenuDashboardAssignmentDTO> result = new ArrayList<>(menuMap.values());
        System.out.println("========== GROUPING COMPLETE ==========");
        System.out.println("✓ Total menus with assignments: " + result.size());
        
        result.forEach(dto -> {
            System.out.println("  - Menu: '" + dto.getMenuName() + "' (ID=" + dto.getMenuId() + ") has " + 
                             dto.getDashboardMenuIds().size() + " dashboards: " + dto.getDashboardMenuIds());
        });

        return result;
    }
    
    @Transactional
    public void assignDashboardsToUserMenu(Long userMenuId, List<Long> dashboardMenuIds) {
        System.out.println("========== DELETING OLD ASSIGNMENTS ==========");
        System.out.println("Deleting existing assignments for menu ID: " + userMenuId);
        
        // Delete existing assignments for this menu
        dashboardAssignmentRepo.deleteByMenuId(userMenuId);
        
        System.out.println("========== SAVING NEW ASSIGNMENTS ==========");
        // Save new assignments
        for (Long dashboardMenuId : dashboardMenuIds) {
            UserMenuDashboardAssignment assignment = new UserMenuDashboardAssignment();
            assignment.setMenuId(userMenuId);
            assignment.setDashboardMenuId(dashboardMenuId);
            dashboardAssignmentRepo.save(assignment);
            System.out.println("  ✓ Saved: Menu ID " + userMenuId + " -> Dashboard ID " + dashboardMenuId);
        }
        
        System.out.println("✓ Total saved: " + dashboardMenuIds.size() + " dashboard assignments for menu ID: " + userMenuId);
    }
}