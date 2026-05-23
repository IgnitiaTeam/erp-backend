package com.super_admin_erp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.AuthService;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.UserManagementDataResponse;
import com.super_admin_erp.dto.UserManagementLoginRequest;
import com.super_admin_erp.dto.UserManagementLoginResponse;
import com.super_admin_erp.model.UserMenu;
import com.super_admin_erp.service.UserManagementService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/user-management")
//@CrossOrigin(origins =  "http://localhost:4200")
//@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
public class UserManagementController {

	 @Autowired
	    private UserManagementService userManagementService;

	 @Autowired
	    private AuthService authService;
	 
	 
//	 @PostMapping("/login")
//	    public ResponseEntity<UserManagementLoginResponse> login(@RequestBody UserManagementLoginRequest request) {
//	        return ResponseEntity.ok(authService.login(request));
//	    }
	 
	 
	 @PostMapping("/login")
	 public ResponseEntity<UserManagementLoginResponse> login(
	         @RequestBody UserManagementLoginRequest request,
	         HttpServletRequest httpRequest) {

	     return ResponseEntity.ok(authService.login(request, httpRequest));
	 }

	 @PostMapping("/logout")
	 public ResponseEntity<?> logout(HttpServletRequest request) {
	     request.getSession().invalidate(); // clear session
	     return ResponseEntity.ok("Logout successful");
	 }

//	    @PostMapping("/logout")
//	    public ResponseEntity<?> logout() {
//	        authService.logout();
//	        return ResponseEntity.ok().body("Logout successful");
//	    }
	 
	 
	 	
	 	
	 	
	 	
	 	 
	   
	 	
	 	
	 	
	 	
	 	
//	    @PostMapping("/login")
//	    public ResponseEntity<UserManagementLoginResponse> login(@RequestBody UserManagementLoginRequest request) {
//	        UserManagementLoginResponse response = userManagementService.login(request);
//	        return ResponseEntity.ok(response);
//	    }
}
