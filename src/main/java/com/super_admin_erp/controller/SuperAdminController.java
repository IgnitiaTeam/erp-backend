package com.super_admin_erp.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.model.SuperAdmin;
import com.super_admin_erp.repository.SuperAdminRepository;

//

@RestController
@RequestMapping("/admin/superadmin") 
//@CrossOrigin(origins = "http://localhost:4200")
//@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
//@CrossOrigin(origins = "*")
public class SuperAdminController {

	 

//	    @PostMapping("/login")
//	    public ResponseEntity<String> login(@RequestBody Map<String, String> creds) {
//	        String username = creds.get("superAdminUsername");
//	        String password = creds.get("password");
//	        System.out.println("username"+username);
//	        System.out.println("password"+password);
//	        return repo.findBySuperAdminUsernameAndPassword(username, password)
//	                .map(admin -> ResponseEntity.ok("Login Success"))
//	                .orElse(ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login Failed"));
//	    }
	
	@Autowired
    private SuperAdminRepository repo;
	 @Autowired
	    private PasswordEncoder passwordEncoder;
	    @PostMapping("/login")
	    public ResponseEntity<String> login(@RequestBody Map<String, String> creds) {
	        String username = creds.get("superAdminUsername");
	        String rawPassword = creds.get("password");

	        Optional<SuperAdmin> optionalAdmin = repo.findBySuperAdminUsername(username);

	        if (optionalAdmin.isPresent()) {
	            SuperAdmin admin = optionalAdmin.get();

	            if (passwordEncoder.matches(rawPassword, admin.getPassword())) {
	                return ResponseEntity.ok("Login Success");
	            } else {
	                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password");
	            }
	        } else {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
	        }
	    }
	}

	    

