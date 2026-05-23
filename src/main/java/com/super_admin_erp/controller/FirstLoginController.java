package com.super_admin_erp.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.model.ChangePasswordRequest;
import com.super_admin_erp.service.FirstLoginService;

@RestController
@RequestMapping("/api/first-login")
public class FirstLoginController {

	  @Autowired
	    private FirstLoginService firstLoginService;

//	    @PostMapping("/change-password")
//	    public String changePassword(@RequestBody ChangePasswordRequest request) {
//	    	firstLoginService.changePassword(request);
//	        return "Password updated successfully!";
//	    }
	    
	    @PostMapping("/change-password")
	    public ResponseEntity<?> changePassword(@RequestBody ChangePasswordRequest request) {
	        try {
	        	firstLoginService.changePassword(request);
	            return ResponseEntity.ok(Map.of("message", "Password updated successfully!"));
	        } catch (RuntimeException e) {
	            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
	        }
	    }
	    
	    
}
