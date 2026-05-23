package com.super_admin_erp.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.UserManagementApiResponse;
import com.super_admin_erp.dto.UserManagementDataResponse;
import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.model.UserMenu;
import com.super_admin_erp.service.UserManagementService;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/user-management-data")
public class UserManagementDataController extends BaseController {
	
	 @Autowired
	    private DataSourceConfig dataSourceConfig;
	 
	 @Autowired
	 private UserManagementService userManagementService;
	
	
	
	
	
	
	@GetMapping("/users/email/{email}")
	public ResponseEntity<UserManagementApiResponse<UserManagementDataResponse>> getUser(
			@PathVariable String email,HttpServletRequest request)
	{
		request.getHeader("X-DB-Name");
		setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
    	 DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
    	 
    	 UserManagement userManagement=userManagementService.getUserByEmail(email);
    	 if(userManagement == null)
    	 {
    		 return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
    				 new UserManagementApiResponse<>(false,"USer not found",null));
    	 }
    	 
    	 UserManagementDataResponse dto=new UserManagementDataResponse();
//    	 sdfksjdhf
    	 dto.setUserId(userManagement.getId());
    	 dto.setUserName(userManagement.getUserName());
    	 dto.setUserEmail(userManagement.getUserEmail());
    	    dto.setUserType(userManagement.getUserType());
    	    dto.setCompanyId(userManagement.getCompanyId());
    	    dto.setCompanyName(userManagement.getCompanyName());
    	    dto.setPassword(userManagement.getPassword());
    	    dto.setDbName(userManagement.getDbName());
    	    dto.setPhoneNumber(userManagement.getPhoneNumber());
    	    dto.setActive(userManagement.isActive());
    	    dto.setDesignation(userManagement.getDesignation());
    	    
    	    return ResponseEntity.ok(new UserManagementApiResponse<>(true, "Success", dto));
	}
	
	
	
	@GetMapping("/users/all")
	public ResponseEntity<UserManagementApiResponse<List<UserManagement>>> getAllUser(HttpServletRequest request) {
//		public ResponseEntity<UserManagementApiResponse<List<UserManagement>>> getAllUser() {
	   
//		String dbName = "ignitia_db";
	    setDatabaseContextFromHeader(request);
	    
	    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	    List<UserManagement> users = userManagementService.getAllUser();
	    if (users == null || users.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(new UserManagementApiResponse<>(false, "No users found", null));
	    }

	    return ResponseEntity.ok(new UserManagementApiResponse<>(true, "Success", users));
	}
	

}
