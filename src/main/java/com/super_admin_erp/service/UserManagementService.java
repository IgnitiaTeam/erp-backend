package com.super_admin_erp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.UserManagementLoginRequest;
import com.super_admin_erp.dto.UserManagementLoginResponse;
import com.super_admin_erp.model.CompanyMaster;
import com.super_admin_erp.model.SuperAdmin;
import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.repository.UserManagementRepository;

@Service
public class UserManagementService {

	@Autowired
    private UserManagementRepository userManagementRepository;
	
	@Autowired
	  private  BCryptPasswordEncoder passwordEncoder;
	
	
	
	
    public UserManagementLoginResponse login(UserManagementLoginRequest request) {

//    	Optional<UserManagement> userOpt = userManagementRepository.findByUserEmailAndPassword(
//    			request.getUserEmail(), 
//    			request.getPassword()
//    			);
    	
    	
    	 
//
//	        Optional<SuperAdmin> optionalAdmin = repo.findBySuperAdminUsername(username);
//
//	        if (optionalAdmin.isPresent()) {
//	            SuperAdmin admin = optionalAdmin.get();
//
//	            if (passwordEncoder.matches(rawPassword, admin.getPassword())) {
//	                return ResponseEntity.ok("Login Success");
//	            } else {
//	                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid password");
//	            }
//	        } else {
//	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
//	        }
//    	
    	
	        String userEmail=request.getUserEmail();
    	 String rawPassword = request.getPassword();
//	        String rawPassword = request.get("password");
	        Optional<UserManagement> userManagement=userManagementRepository.findByUserEmail(userEmail);
	        if(userManagement.isPresent())
	        {
	        	UserManagement um=userManagement.get();
	        	 if (passwordEncoder.matches(rawPassword , um.getPassword())) {
	        		 if (!um.isActive()) {
	                     throw new RuntimeException("Please contact SuperAdmin.");
	                 }
	        		 UserManagementLoginResponse response = new UserManagementLoginResponse();
	                 response.setMessage("Login successful.");
	                 response.setUserType(um.getUserType());
	                 response.setDbName(um.getDbName());
	                 response.setUserName(um.getUserName());
	                 response.setUserEmail(um.getUserEmail());
	                
	                 return response;
	        		 
		            } else {
		            	throw new RuntimeException("Wrong credentials.");
		            	
		            }
	        	
	        }else {
	        	throw new RuntimeException("Please contact SuperAdmin.");
            	
			}
	        
//        Optional<UserManagement> userOpt = userManagementRepository.findByUserEmailAndPassword(
//                request.getUserEmail(),
//                passwordEncoder.de
//                passwordEncoder.matches(rawPassword)
//        );

       
//        
//        if (userOpt.isPresent()) {
//            UserManagement user = userOpt.get();
//
//            if (!user.isActive()) {
//                throw new RuntimeException("Please contact SuperAdmin.");
//            }
//
//            UserManagementLoginResponse response = new UserManagementLoginResponse();
//            response.setMessage("Login successful.");
//            response.setUserType(user.getUserType());
//            response.setDbName(user.getDbName());
//            response.setUserName(user.getUserName());
//            response.setUserEmail(user.getUserEmail());
//           
//            return response;
//
//        } else {
//            throw new RuntimeException("Wrong credentials.");
//        }
    }
    
    
//    public Map<String, Long> getCompanyStats() {
//        Map<String, Long> stats = new HashMap<>();
//        stats.put("total", userManagementRepository.countDistinctCompanies());
//        stats.put("active", userManagementRepository.countActiveCompanies());
//        stats.put("deactive", userManagementRepository.countDeactiveCompanies());
//        return stats;
//    }
    // Get Company by ID
    
    	


		public UserManagement getUserByEmail(String email) {
			// TODO Auto-generated method stub
			return userManagementRepository.findByUserEmail(email).orElse(null);
		}


		public List<UserManagement> getAllUser() {
			// TODO Auto-generated method stub
			return userManagementRepository.findAll();
		}
    
}
