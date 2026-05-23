package com.super_admin_erp.config;

import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.datasource.LazyConnectionDataSourceProxy;
import org.springframework.orm.jpa.EntityManagerFactoryAccessor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.super_admin_erp.config.SecurityConfig;
//org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.UserManagementLoginRequest;
import com.super_admin_erp.dto.UserManagementLoginResponse;
import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.repository.UserManagementRepository;

import jakarta.servlet.http.HttpServletRequest;

import com.super_admin_erp.config.SecurityConfig.*;


@Service
public class AuthService {

	
	 
	@Autowired
    private UserManagementRepository userRepo;
//	@Autowired
//	  private  BCryptPasswordEncoder passwordEncoder;


    @Autowired
    private PasswordEncoder passwordEncoder;  // Spring injects the bean

  
	
	
	@Autowired
    private RoutingDataSource routingDataSource; // ✅ Add this

	
	public UserManagementLoginResponse login(UserManagementLoginRequest request, HttpServletRequest httpRequest) {
		
		// Step 1: Ensure using DEFAULT DB (ignitia_db) for login
	    DatabaseContextHolder.setCurrentDb("ignitia_db"); // explicitly set default
	    
	    
	 // Step 2: Validate user from default DB
	    
//	    changes 6:34 PM login  01-09-2025
	    String userEmail=request.getUserEmail();
	    userEmail=userEmail.trim();
   	 String rawPassword = request.getPassword();
   	 rawPassword=rawPassword.trim();

	        Optional<UserManagement> userManagement=userRepo.findByUserEmail(userEmail);
	        System.out.println("USer email"+userEmail);
	        System.out.println("user password"+rawPassword);
	        if(userManagement.isPresent())
	        {
	        	System.out.println("user preesent");
	        }
	        if(userManagement.isPresent())
	        {
	        	UserManagement um=userManagement.get();
	        	
	        	System.out.println("Raw Password"+rawPassword);
	        	
	        	System.out.println("DB PASSWORD"+um.getPassword());
	        	System.out.println("Check match test: " +
	        		    passwordEncoder.matches("Ok@123123", "$2a$10$7HQQLFP964grhuDFMirTre6xTn27glIcp7EYmoYuNELOrCUOQBI2S"));
	        	
	        	 if (passwordEncoder.matches(rawPassword , um.getPassword())) {
	        		 
	        		 if (!um.isActive()) {
	                     throw new RuntimeException("Please contact SuperAdmin.");
	                 }
	        		 
	        		 UserManagementLoginResponse response = new UserManagementLoginResponse();
	        		 String userDb = um.getDbName();
	                 response.setMessage("Login successful.");
	                 response.setUserType(um.getUserType());
	                 response.setDbName(um.getDbName());
	                 response.setUserName(um.getUserName());
	                 response.setUserEmail(um.getUserEmail());
	                 
	                 httpRequest.getSession().setAttribute("userDb", userDb);
	                 DatabaseContextHolder.setCurrentDb(userDb);
	                
	                 return new UserManagementLoginResponse(
	                         "Login successful",
	                         um.getUserType(),
	                         um.getDbName(),
	                         um.getUserName(),
	                         um.getUserEmail(),
	                         um.getCompanyId(),
	                         um.getCompanyName(),
	                         um.isFirstLogin()
	                         
	                 );
	        		 
		            } else {
		            	throw new RuntimeException("Wrong credentials.");
		            	
		            }
	        	
	        }else {
	        	throw new RuntimeException("Please contact SuperAdmin.");
           	
			}
//	    changes 6:43 Pm login ends here 1-9-25
	    
//	    
//	    
//	    
//	    
//        UserManagement user = userRepo.findByUserEmail(request.getUserEmail())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//        
//               System.out.println("user db name "+user.getDbName());
//      
//
//        if (!user.isActive()) {
//            throw new RuntimeException("User is not active");
//        }
//
//        if (!user.getPassword().equals(request.getPassword())) {
//            throw new RuntimeException("Invalid credentials");
//        }
//
// 
//        
//        String userDb = user.getDbName();
//        
////        if (!DataSourceConfig.allDataSources.containsKey(userDb)) {
////        	System.out.println("entered in if condition as not cotaining this db this userdb-> "+userDb);
////            DataSource userDataSource = DataSourceConfig.createDataSource(userDb);
////            DataSourceConfig.allDataSources.put(userDb, userDataSource);
////            
////            // Update the routingDataSource
////            routingDataSource.setTargetDataSources(DataSourceConfig.allDataSources);
////            routingDataSource.afterPropertiesSet(); // ✅ important
////        }
//
//        httpRequest.getSession().setAttribute("userDb", userDb);
//     // Set DB context
//        
//        
//        DatabaseContextHolder.setCurrentDb(userDb);
//        
//
//        return new UserManagementLoginResponse(
//                "Login successful",
//                user.getUserType(),
//                user.getDbName(),
//                user.getUserName(),
//                user.getUserEmail(),
//                user.getCompanyId(),
//                user.getCompanyName()
//                
//        );
    }

    public void logout() {
        DatabaseContextHolder.clear();
    }
	
	
	
}
