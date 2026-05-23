package com.super_admin_erp.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.DashboardAssignmentRequest;
import com.super_admin_erp.dto.DashboardMenuDTO;
import com.super_admin_erp.dto.UserDashboardMenuResponseDTO;
import com.super_admin_erp.dto.UserMenuDashboardAssignmentDTO;
import com.super_admin_erp.model.DashboardMenu;
import com.super_admin_erp.model.User;
import com.super_admin_erp.model.UserMenuDashboardAssignment;
import com.super_admin_erp.repository.DashboardMenuRepository;
import com.super_admin_erp.repository.UserMenuDashboardAssignmentRepository;
import com.super_admin_erp.repository.UserRepository;
import com.super_admin_erp.service.AssignmentService;
import com.super_admin_erp.service.UserMenuAssignmentService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user-menu-dashboard-assignment")
@RequiredArgsConstructor
public class UserMenuDashboardAssignmentController extends BaseController {

	@Autowired
	 private  DataSourceConfig dataSourceConfig;
	
	private final UserRepository userRepository;
	private final UserMenuDashboardAssignmentRepository assignmentRepository;
	private final DashboardMenuRepository dashboardMenuRepository;
	
	

	@GetMapping("/users")
	@Transactional
	public List<User> getAllUsers(HttpServletRequest request) {
		System.out.println("yaaayyyyyyyyyyy coming till here");
		setDatabaseContextFromHeader(request);
		dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
        userRepository.findAll().forEach(System.out::print);
		return userRepository.findAll();
	}

	
	@GetMapping("/dashboard-menus")
	public List<DashboardMenu> getAllDashboardMenus(HttpServletRequest request) {
		
		
		setDatabaseContextFromHeader(request);
		dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
		return dashboardMenuRepository.findAll();
	}
	
	@GetMapping("/dashboard-menus-all")
	public List<UserMenuDashboardAssignment> getAllDashboardMenusAll(HttpServletRequest request) {
		
		
		setDatabaseContextFromHeader(request);
		dataSourceConfig.registerNewDataSource(request.getHeader("X-Calling-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-Calling-DB-Name"));
        System.out.println("Current DB set to dashboard-menus-all: " + request.getHeader("X-Calling-DB-Name"));
        System.out.println(assignmentRepository.findAll());
		return assignmentRepository.findAll();
//		return null;
	}

	@PostMapping("/assign")
	@Transactional
	public ResponseEntity<?> assignMenusToUser(@RequestBody UserMenuDashboardAssignmentDTO dto,HttpServletRequest request) {
		// Optional: clear old assignments
		setDatabaseContextFromHeader(request);
		System.out.println(dto);
		
		dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
        
        // Delete existing assignments for that user & menuId
//        assignmentRepository.deleteByUserIdAndMenuId(dto.getUserId(), dto.getMenuId());

        
//		List<UserMenuDashboardAssignment> assignments = dto.getDashboardMenuIds().stream()
//			.map(menuId -> new UserMenuDashboardAssignment(null, dto.getUserId(), dto.getMenuId(), menuId))
//			.collect(Collectors.toList());

        List<UserMenuDashboardAssignment> assignments = dto.getDashboardMenuIds().stream()
        	    .map(menuId -> {
        	        DashboardMenu dashboardMenu = dashboardMenuRepository.findById(menuId).orElse(null);
        	        return new UserMenuDashboardAssignment(null, dto.getMenuId(), menuId, dashboardMenu);
        	    })
        	    .collect(Collectors.toList());
		
		
		assignmentRepository.saveAll(assignments);

//		return ResponseEntity.ok("Assignments saved");
		
		
		Map<String, String> body = new HashMap<>();
	    body.put("message", "Assignments saved");
	    return ResponseEntity.ok(body);
	    
	}
	 private final AssignmentService assignmentService;
//	@PostMapping("/assign-menus")
//	@Transactional
////	public ResponseEntity<?> assignMenusToUsers(@RequestBody UserMenuDashboardAssignmentDTO dto,HttpServletRequest request) {
//		public ResponseEntity<?> assignMenusToUsers(@RequestBody List<DashboardAssignmentRequest> dto,HttpServletRequest request) {
//	
//		setDatabaseContextFromHeader(request);
//
//		dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
//  
//        
//        dto.forEach(System.out::println);
//        for (DashboardAssignmentRequest request11 : dto) {
//            System.out.print(request11.getDashboardMenuId());
//        	if (request11.getDashboardMenuId() != null) {
//        		assignmentService.assignDashboardsToUserMenu(request11.getMenuId(), request11.getDashboardMenuId());
//            }
////        	
//        }
//
//		Map<String, String> body = new HashMap<>();
//	    body.put("message", "Assignments saved");
//	    return ResponseEntity.ok(body);
//	    
//	}
	
	@DeleteMapping("/delete/{userId}/{menuId}")
	@Transactional
    public ResponseEntity<Map<String, String>> deleteAssignments(
            @PathVariable Long userId,
            @PathVariable Long menuId,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        assignmentRepository.deleteByUserIdAndMenuId(userId, menuId);

        Map<String, String> response = new HashMap<>();
        response.put("message", "Assignments deleted successfully.");
        return ResponseEntity.ok(response);
    }
	
//	@GetMapping("/assigned-dashboard-menu-ids/{userId}")
//	@Transactional
//	public ResponseEntity<List<Long>> getAssignedDashboardMenuIds(
//	        @PathVariable Long userId,
//	        HttpServletRequest request) {
//
//	    setDatabaseContextFromHeader(request);
//	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	    List<Long> menuIds = assignmentRepository.findDashboardMenuIdsByUserId(userId);
//	    return ResponseEntity.ok(menuIds);
//	}
	
	
//	@GetMapping("/user-dashboard-menus")
//	public ResponseEntity<List<UserDashboardMenuResponseDTO>> getUserDashboardMenus(
//	        @RequestParam Long userId,
//	        @RequestParam Long menuId,
//	        HttpServletRequest request) {
//
//	    setDatabaseContextFromHeader(request);
//	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//
//	    List<UserDashboardMenuResponseDTO> menus =
//	        assignmentRepository.findUserDashboardMenus(userId, menuId);
//
//	    return ResponseEntity.ok(menus);
//	}
	
	
	
	@GetMapping("/user-menuss/{userId}")
	public ResponseEntity<List<UserDashboardMenuResponseDTO>> getDashboardRoleMenus(@PathVariable Long userId, HttpServletRequest request) {
	    
		 // Set DB context
		System.out.println("coming till@GetMapping(/user-menus/{userId}"+userId);
		setDatabaseContextFromHeader(request);
		dataSourceConfig.registerNewDataSource(request.getHeader("X-Calling-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-Calling-DB-Name"));
        System.out.println("Current DB set to dashboard-menus-all: " + request.getHeader("X-Calling-DB-Name"));
	    System.out.println(" coming till@GetMapping(/user-menus/{userId}"+userId+" Current DB set toto: " + request.getHeader("X-Calling-DB-Name"));
	    System.out.println("user id"+userId);
//		List<UserMenuDashboardAssignment> assignments = assignmentRepository.findByUserId(userId);
	
	    // Fetch from native query
        List<Object[]> rows = assignmentRepository.findUserDashboardMenusss(userId);
   
       
        List<UserDashboardMenuResponseDTO> dtoList = rows.stream()
            .map(r -> new UserDashboardMenuResponseDTO(
                r[0] != null ? ((Number) r[0]).longValue() : null,
                r[1] != null ? r[1].toString() : null,
                r[2] != null ? r[2].toString() : null,
                r[3] != null ? r[3].toString() : null,
                r[4] != null ? r[4].toString() : null
            ))
            .toList();
        for (Object[] r : rows) {
            System.out.println("Row: " + Arrays.toString(r));
        }
        return ResponseEntity.ok(dtoList);
    }
	
	

	
//	[[[[[[[[[[[[[[[[[[[[[monika new code 09-12]]]]]]]]]]]]]]]]]]]]]
	
	//..................monika............
	@Autowired
	private UserMenuAssignmentService userMenuAssignmentService;

	@GetMapping("/all-menu-assignments")
	@Transactional
	public ResponseEntity<?> getAllMenuAssignments(HttpServletRequest request) {
	    
	    System.out.println("=".repeat(60));
	    System.out.println("========== API CALLED: /all-menu-assignments ==========");
	    System.out.println("=".repeat(60));
	    
	    setDatabaseContextFromHeader(request);
	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	    
	    System.out.println("✓ Database: " + request.getHeader("X-DB-Name"));
	    System.out.println();
	    
	    try {
	        System.out.println("Calling userMenuAssignmentService.getAllMenuDashboardAssignments()...");
	        
	        List<UserMenuDashboardAssignmentDTO> savedAssignments = 
	            userMenuAssignmentService.getAllMenuDashboardAssignments();
	        
	        System.out.println("✓ SUCCESS: Returning " + savedAssignments.size() + " assignments");
	        System.out.println("=".repeat(60));
	        System.out.println();
	        
	        return ResponseEntity.ok(savedAssignments);
	        
	    } catch (Exception e) {
	        System.err.println("=".repeat(60));
	        System.err.println("❌ ERROR in /all-menu-assignments");
	        System.err.println("=".repeat(60));
	        System.err.println("Error message: " + e.getMessage());
	        System.err.println("Stack trace:");
	        e.printStackTrace();
	        System.err.println("=".repeat(60));
	        
	        Map<String, String> errorResponse = new HashMap<>();
	        errorResponse.put("error", e.getMessage());
	        return ResponseEntity.status(500).body(errorResponse);
	    }
	}
	
	@PostMapping("/assign-menus")
	@Transactional
	public ResponseEntity<?> assignMenusToUsers(
	        @RequestBody List<DashboardAssignmentRequest> dto,
	        HttpServletRequest request) {

	    setDatabaseContextFromHeader(request);
	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	    System.out.println("========== SAVING ASSIGNMENTS ==========");
	    
	    // Save all assignments
	    for (DashboardAssignmentRequest req : dto) {
	        if (req.getDashboardMenuId() != null && !req.getDashboardMenuId().isEmpty()) {
	            userMenuAssignmentService.assignDashboardsToUserMenu(
	                req.getMenuId(), 
	                req.getDashboardMenuId()
	            );
	        }
	    }
	    
	    // *** IMPORTANT: Fetch and return saved data ***
	    List<UserMenuDashboardAssignmentDTO> savedAssignments = 
	        userMenuAssignmentService.getAllMenuDashboardAssignments();
	    
	    Map<String, Object> response = new HashMap<>();
	    response.put("message", "Assignments saved successfully");
	    response.put("savedData", savedAssignments); // ← Return saved data
	    
	    return ResponseEntity.ok(response);
	}
}