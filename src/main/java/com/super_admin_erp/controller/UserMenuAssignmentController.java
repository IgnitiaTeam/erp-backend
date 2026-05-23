package com.super_admin_erp.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.model.UserMenuAssignment;
import com.super_admin_erp.repository.UserMenuAssignmentRepository;
import com.super_admin_erp.service.UserMenuAssignmentService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/usermenuassignment")
//@RequiredArgsConstructor
//@CrossOrigin("http://localhost:4200")
//@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
public class UserMenuAssignmentController extends BaseController{
		
	@Autowired
	private  UserMenuAssignmentService service;
	
	@Autowired
	private UserMenuAssignmentRepository userMenuAssignmentRepository;
	
	@Autowired
	 private  DataSourceConfig dataSourceConfig;

	
	
	
	
//	===========================
	
	
//	
//    @PostMapping("/assign/{userId}")
//    public ApiResponse assignMenus(@PathVariable Long userId, @RequestBody List<Long> menuIds) {
//    	// First, delete existing assignments to avoid duplication
//        userMenuAssignmentRepository.deleteByUserId(userId);
//
//        // Save new assignments
//        List<UserMenuAssignment> assignments = menuIds.stream()
//                .map(menuId -> new UserMenuAssignment(null, userId, menuId))
//                .collect(Collectors.toList());
//
//        userMenuAssignmentRepository.saveAll(assignments);
//
//        return new ApiResponse("true", "Menus assigned successfully", null);
//    	
//    	
//    	
////    	return service.assignMenusToUser(userId, menuIds);
//    }
//    
//    
//    
// // 2. PUT - Update Menu Assignments (Delete old + save new)
//    
//    @PutMapping("/update/{userId}")
//    @Transactional
//    public ApiResponse updateMenuAssignments(@PathVariable Long userId, @RequestBody List<Long> menuIds) {
//        if (userId == null || menuIds == null) {
//            return new ApiResponse("false", "Invalid request data", null);
//        }
//
//        userMenuAssignmentRepository.deleteByUserId(userId);
//
//        List<UserMenuAssignment> assignments = menuIds.stream()
//                .map(menuId -> new UserMenuAssignment(null, userId, menuId))
//                .collect(Collectors.toList());
//        System.out.println("NEW MENU IDS"+assignments);
//        userMenuAssignmentRepository.saveAll(assignments);
//        return new ApiResponse("true", "Menu assignments updated successfully", null);
//    }
//
//    
//    
//    
//
////    @GetMapping("/get/{userId}")
////    public ApiResponse getMenus(@PathVariable Long userId) {
////        return service.getAssignedMenus(userId);
////    }
//    
// // Get all assigned menu IDs for a user
//    @GetMapping("/get/{userId}")
//    public ApiResponseAssignment<List<Long>> getAssignedMenus(@PathVariable Long userId) {
//        List<Long> menuIds = userMenuAssignmentRepository.findMenuIdsByUserId(userId);
//        return new ApiResponseAssignment<List<Long>>(true, "Assigned menus fetched successfully", menuIds);
//    }
//
////    @DeleteMapping("/remove/{userId}/{menuId}")
////    public ApiResponse remove(@PathVariable Long userId, @PathVariable Long menuId) {
////        return service.removeAssignedMenu(userId, menuId);
////    }
//    
// // Delete all menu assignments for a user
//    @DeleteMapping("/clear/{userId}")
//    @Transactional
//    public ApiResponseAssignment<String> clearAssignments(@PathVariable Long userId) {
//        userMenuAssignmentRepository.deleteByUserId(userId);
//        return new ApiResponseAssignment(true, "All menu assignments cleared", null);
//    }
//    
//
////    @DeleteMapping("/clear/{userId}")
////    public ApiResponse clearAll(@PathVariable Long userId) {
////        return service.deleteAllAssignmentsOfUser(userId);
////    }
//
//    
//    
    
    
    
    
    
    
//    ----------%%%%%%%%%%%%%%%%%%%%%%%%%%%%%

    @PostMapping("/assign/{userId}")
    @Transactional
    public ResponseEntity<ApiResponse> assignMenus(@PathVariable Long userId,
                                                   @RequestBody List<Long> menuIds,
                                                   HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);

        userMenuAssignmentRepository.deleteByUserId(userId);

        List<UserMenuAssignment> assignments = menuIds.stream()
                .map(menuId -> new UserMenuAssignment(null, userId, menuId))
                .collect(Collectors.toList());

        userMenuAssignmentRepository.saveAll(assignments);

        return ResponseEntity.ok(new ApiResponse("true", "Menus assigned successfully", null));
    }

    // 2. Update Menu Assignments (Delete old, Save new)
    @PutMapping("/update/{userId}")
    @Transactional
    public ResponseEntity<ApiResponse> updateMenus(@PathVariable Long userId,
                                                   @RequestBody List<Long> menuIds,
                                                   HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);

        if (userId == null || menuIds == null) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse("false", "Invalid request data", null));
        }

        userMenuAssignmentRepository.deleteByUserId(userId);

        List<UserMenuAssignment> newAssignments = menuIds.stream()
                .map(menuId -> new UserMenuAssignment(null, userId, menuId))
                .collect(Collectors.toList());

        userMenuAssignmentRepository.saveAll(newAssignments);

        return ResponseEntity.ok(new ApiResponse("true", "Menu assignments updated successfully", null));
    }

    // 3. Get Assigned Menu IDs for a User
    @GetMapping("/get/{userId}")
    public ResponseEntity<ApiResponseAssignment<List<Long>>> getAssignedMenus(@PathVariable Long userId,
                                                                              HttpServletRequest request) {
    	
    	
    	setDatabaseContextFromHeader(request);

        List<Long> menuIds = userMenuAssignmentRepository.findMenuIdsByUserId(userId);

        return ResponseEntity.ok(
                new ApiResponseAssignment<>(true, "Assigned menus fetched successfully", menuIds)
        );
    }
    
    
    
    @GetMapping("/getUserMenu/{userId}")
    public ResponseEntity<ApiResponseAssignment<List<Long>>> getAssigneduserMenus(@PathVariable Long userId,
                                                                              HttpServletRequest request) {
    	
    
//    	setDatabaseContextFromHeader(request);
    	 setDatabaseContextFromHeader(request);
//       dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
       dataSourceConfig.registerNewDataSource(request.getHeader("X-Calling-DB-Name"));
       
       DatabaseContextHolder.setCurrentDb(request.getHeader("X-Calling-DB-Name"));

        List<Long> menuIds = userMenuAssignmentRepository.findMenuIdsByUserId(userId);

        return ResponseEntity.ok(
                new ApiResponseAssignment<>(true, "Assigned menus fetched successfully", menuIds)
        );
    }

    // 4. Clear All Menu Assignments for a User
    @DeleteMapping("/clear/{userId}")
    @Transactional
    public ResponseEntity<ApiResponseAssignment<String>> clearAssignments(@PathVariable Long userId,
                                                                          HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);

        userMenuAssignmentRepository.deleteByUserId(userId);

        return ResponseEntity.ok(
                new ApiResponseAssignment<>(true, "All menu assignments cleared", null)
        );
    }
    
    
    
    
}
