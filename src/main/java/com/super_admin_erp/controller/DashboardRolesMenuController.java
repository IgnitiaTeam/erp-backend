package com.super_admin_erp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.model.DashboardMenu;
import com.super_admin_erp.model.UserMenu;
import com.super_admin_erp.repository.UserMenuRepository;
import com.super_admin_erp.service.DashboardMenuService;
import com.super_admin_erp.service.UserMenuService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/roles-usermenu")
@RequiredArgsConstructor
//@CrossOrigin("http://localhost:4200")
//@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
public class DashboardRolesMenuController extends BaseController{
	
	
	 @Autowired
	    private DataSourceConfig dataSourceConfig;

	private final UserMenuRepository userMenuRepository;
	private final UserMenuService userMenuService;
	private final DashboardMenuService dashboardMenuService;


    
    @GetMapping("/all")
    public ResponseEntity<List<UserMenu>> getAllMenus(HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));  // Log the current database
        List<UserMenu> menus = userMenuService.getAllMenus(); // use service instead of repo directly
        return ResponseEntity.ok(menus);
    }

    @PostMapping("/create")
//    public ResponseEntity<String> createMenu(@RequestBody UserMenu userMenu, HttpServletRequest request) {
    	public ResponseEntity<Map<String, String>> createMenu(@RequestBody UserMenu userMenu, HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));  // Log the current database
        userMenuService.createMenu(userMenu); // use service instead of repo directly
        
        Map<String, String> response = new HashMap<>();
        response.put("message", "User menu created successfully");
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
        
//        return new ResponseEntity<>("User menu created successfully", HttpStatus.CREATED);
    }
    
    @DeleteMapping("/delete/{menuId}")
    public ResponseEntity<ApiResponse> deleteMenu(@PathVariable Long menuId, HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Deleting menu from DB: " + request.getHeader("X-DB-Name"));

        // Delete user menu and related assignments
        ApiResponse response = userMenuService.deleteMenuWithAssignments(menuId);
        return ResponseEntity.ok(response);
    }
    
    
    @GetMapping("/all-roles-menu")
//    public ResponseEntity<List<UserMenu>> getAllRolesMenus(HttpServletRequest request) {
    	public ResponseEntity<List<DashboardMenu>> getAllRolesMenus(HttpServletRequest request) {
    	
    	System.out.println("coming till all role menu");
    	System.out.println("coming till all role menu");
    	System.out.println("coming till all role menu");
    	System.out.println("coming till all role menu");
    	System.out.println("coming till all role menu");
    	System.out.println("coming till all role menu");
    	System.out.println("coming till all role menu");
    	System.out.println("coming till all role menu");
    	System.out.println("coming till all role menu");
    	setDatabaseContextFromHeader(request);
//    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-Calling-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-Calling-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-Calling-DB-Name"));  // Log the current database
        List<DashboardMenu> menus = dashboardMenuService.getAllMenus(); // use service instead of repo directly
        return ResponseEntity.ok(menus);
    }
    
}
