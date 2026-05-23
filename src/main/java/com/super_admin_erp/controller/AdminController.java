package com.super_admin_erp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.dto.AdminDto;
import com.super_admin_erp.dto.AdminWithCompanyStatus;
import com.super_admin_erp.dto.ApiResponseAdmin;
import com.super_admin_erp.payLoad.ApiResponse;
import com.super_admin_erp.service.AdminService;

@RestController
@RequestMapping("/admin")
//@CrossOrigin(origins = "http://localhost:4200")
//@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
//@CrossOrigin(origins = "*")
public class AdminController {

//	 @Autowired
//	    private AdminDetailsRepository repo;
//
//	    @Autowired
//	    private DataSource dataSource;
//
//	    @PostMapping("/create")
//	    public ResponseEntity<String> createAdmin(@RequestBody AdminDetails admin) {
//	        repo.save(admin);
//
//	        // create DB with company name logic
//	        String dbName = admin.getAdminCompanyName().substring(0, 4).toLowerCase() + "agray";
//
//	        try (Connection conn = dataSource.getConnection()) {
//	            Statement stmt = conn.createStatement();
//	            stmt.executeUpdate("CREATE DATABASE " + dbName);
//	        } catch (Exception e) {
//	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
//	        }
//
//	        return ResponseEntity.ok("Admin Created and DB Created: " + dbName);
//	    }
//
//	    @GetMapping("/view/{id}")
//	    public ResponseEntity<AdminDetails> viewAdmin(@PathVariable Long id) {
//	        return repo.findById(id)
//	                .map(ResponseEntity::ok)
//	                .orElse(ResponseEntity.notFound().build());
//	    }
//
//	    @PutMapping("/edit/{id}")
//	    public ResponseEntity<AdminDetails> editAdmin(@PathVariable Long id, @RequestBody AdminDetails updatedAdmin) {
//	        return repo.findById(id).map(admin -> {
//	            admin.setAdminCompanyName(updatedAdmin.getAdminCompanyName());
//	            admin.setAdminName(updatedAdmin.getAdminName());
//	            admin.setAdminEmail(updatedAdmin.getAdminEmail());
//	            admin.setAdminUsername(updatedAdmin.getAdminUsername());
//	            admin.setAdminPassword(updatedAdmin.getAdminPassword());
//	            return ResponseEntity.ok(repo.save(admin));
//	        }).orElse(ResponseEntity.notFound().build());
//	    }
//
//	    @DeleteMapping("/delete/{id}")
//	    public ResponseEntity<String> deleteAdmin(@PathVariable Long id) {
//	        repo.deleteById(id);
//	        return ResponseEntity.ok("Admin Deleted");
//	    }
//
//	    @GetMapping("/ids")
//	    public List<Long> getAllIds() {
//	        return repo.findAll().stream().map(AdminDetails::getId).collect(Collectors.toList());
//	    }
	
	
	
	@Autowired
    private AdminService adminService;
	@Autowired
    private DataSource dataSource;

	
//	saving only to current db
//    @PostMapping("/create-admin")
//    public ResponseEntity<String> createAdmin(@RequestBody Admin admin) {
//        adminService.createAdmin(admin);
//        return ResponseEntity.ok("Admin created successfully");    
//    }
    
    
////	saving to dyanmaic db
//	@PostMapping("/create-admin")
//  public ResponseEntity<String> createAdmin(@RequestBody Admin admin, @RequestParam Long companyId) {
//		public ResponseEntity<String> createAdmin(@RequestBody Admin admin, @RequestParam Long companyId)
//	{
     
//		adminService.saveAdminToMultipleDatabases(admin, companyId);
//		adminService.createAdmin(admin,companyId);
		
		
//      return ResponseEntity.ok("Admin created successfully");
		
//		new response 
//		return ResponseEntity.ok(new ApiResponseAdmin(true, "Admin created successfully"));
		@PostMapping("/create-admin")
//		public ResponseEntity<Map<String, String>> createAdmin(@RequestBody Admin admin, @RequestParam Long companyId)
		public ResponseEntity<Map<String, String>> createAdmin(@RequestBody AdminDto admin, @RequestParam Long companyId)
		{Map<String, String> response = new HashMap<>();
		try {
			adminService.createAdmin(admin,companyId);
			
			
			
		    response.put("message", "Admin created successfully");
		    
		    return ResponseEntity.ok(response);
//			return ResponseEntity.ok("Admin created successfully");
			
		} catch (Exception e) {
			
			 response.put("message", "Admin not created ");
			 return ResponseEntity.ok(response);
//			return ResponseEntity.badRequest().body(e.getMessage()); 
			// TODO: handle exception
		}
		
		
		
  }
    
    
	
	@GetMapping("/admins-with-company-status")
    public List<AdminWithCompanyStatus> getAdminsWithCompanyStatus() {
        return adminService.getAdminsWithCompanyStatus();
    }
	
	
	
//    @GetMapping("/all-admins")
//    public ResponseEntity<ApiResponse> getAllAdmins() {
//        try {
//            List<Admin> admins = adminService.getAllAdmins();
//            ApiResponse response = new ApiResponse("success", "Admin list fetched successfully", admins);
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        	}
//        	catch (Exception e)
//        	{
//            ApiResponse errorResponse = new ApiResponse("error", "Failed to fetch admin list", null);
//            return new ResponseEntity<>(errorResponse, HttpStatus.INTERNAL_SERVER_ERROR);
//        	}
//    }
    
   
	
	
}
