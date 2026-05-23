//package com.super_admin_erp.service;
//
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.util.List;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.jdbc.core.JdbcTemplate;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import org.springframework.stereotype.Service;
//
//import com.super_admin_erp.dto.ApiResponse;
//import com.super_admin_erp.model.CompanyMaster;
//import com.super_admin_erp.model.User;
//import com.super_admin_erp.model.UserManagement;
//import com.super_admin_erp.repository.CompanyMasterRepository;
//import com.super_admin_erp.repository.UserManagementRepository;
//import com.super_admin_erp.repository.UserRepository;
//
//import jakarta.transaction.Transactional;
//import lombok.RequiredArgsConstructor;
//
//@Service
//@RequiredArgsConstructor
//public class UserServiceCopy {
//
//
//	
//	private final UserRepository userRepository;
//	
//	@Autowired
//	private final UserManagementRepository userManagementRepository;
//	
//
//	
//	
////	@Autowired
//    private JdbcTemplate jdbcTemplate;
//	
//	
//    String current_db_name="";
//    public void CurrentDatabaseName() {
//        String sql = "SELECT current_database()";
//        String databaseName = jdbcTemplate.queryForObject(sql, String.class);
//
//        current_db_name=databaseName;
//    }
//        
//    private final BCryptPasswordEncoder passwordEncoder;
//    
//    @Transactional
//	public ApiResponse createUser(User user,String company_id,String company_name,String dbName) {
//        	
//    	System.out.println("=========================================");
//    	System.out.println("=========================================");
//    	System.out.println("=========================================");
//    	System.out.println("=========================================");
//    	System.out.println("=========================================");
//        String url = "jdbc:postgresql://localhost:5432/" + "ignitia_db";
//        String dbuser = "postgres";
//        String password = "S0ft@321";
//
//        String insertQuery = "INSERT INTO user_management (is_Active,password,"
//        		+ "company_id,company_name,db_name,phone_number,"
//        		+ "user_email,user_name,user_type,designation,first_login) VALUES (?, ?, ?,?,?,?,?,?,?,?,?)";
//
//        try (Connection connection = DriverManager.getConnection(url, dbuser, password);
//             PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
//        System.out.println("==========connection established=============");
//            preparedStatement.setBoolean(1, true);
//            preparedStatement.setString(2, user.getPassword());
////            preparedStatement.setString(2,  passwordEncoder.encode(user.getPassword()));
//            preparedStatement.setString(3, company_id);
//            preparedStatement.setString(4, company_name);
//            preparedStatement.setString(5, dbName);
//            preparedStatement.setString(6, user.getPhoneNumber());
//            preparedStatement.setString(7, user.getEmail());
//            preparedStatement.setString(8, user.getUserName());
//            preparedStatement.setString(9, "User");
//            preparedStatement.setString(10, user.getDesignation());
//            preparedStatement.setBoolean(11, true);
//            preparedStatement.executeUpdate();
//            try {
//                if (preparedStatement != null) preparedStatement.close();
//                if (connection != null) connection.close();
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//            System.out.println("Company basic info inserted into new database: " + dbName);
//            
//        } catch (Exception e) {
//        	System.out.println("==================Not succesfull for main db ignita===========");
//            e.printStackTrace();
//            System.out.println("Error inserting basic company info into new database: " + e.getMessage());
//        }
////        finally {
////            try {
////                if (preparedStatement != null) preparedStatement.close();
////                if (connection != null) connection.close();
////            } catch (Exception e) {
////                e.printStackTrace();
////            }
////        }
//       
//        return new ApiResponse("success", "User created", userRepository.save(user));
//        
//    }
//    @Transactional
//    public List<User> getAllUsers() {
//        return userRepository.findAll();
//    }
//    
//    @Transactional
//    public List<User> getUserByEmail(String email) {
//    	System.out.println("services user email id"+userRepository.findByEmail(email));
//        return userRepository.findByEmail(email);
//    }
//    
////    @Transactional
////    public List<MasterMenu> getAllUsersMenus() {
////        return masterMenuRepository.findAll();
////    }
////    @Transactional
////    public ApiResponse updateUser(Long id, User updatedUser) {
////        User user = userRepository.findById(id).orElseThrow();
////        user.setUserName(updatedUser.getUserName());
////        user.setPhoneCode(updatedUser.getPhoneCode());
////        user.setPhoneNumber(updatedUser.getPhoneNumber());
////        user.setDesignation(updatedUser.getDesignation());
////        
////        
////        
//////        Optional<CompanyMaster> companyOpt = Optional.of(companyMasterRepository.findByCompanyName(admin.getCompanyName()));
//////
//////        if (companyOpt.isPresent()) {
//////            CompanyMaster company = companyOpt.get();
//////
//////            // Create UserManagement entity
//////            UserManagement userManagement = new UserManagement();
//////            userManagement.setUserName(admin.getAdminName());
//////            userManagement.setUserEmail(admin.getAdminEmail());
//////            userManagement.setUserType("Admin"); // Fixed value
//////            userManagement.setPassword(admin.getPassword());
//////            userManagement.setCompanyName(admin.getCompanyName());
//////            userManagement.setCompanyId(admin.getCompanyId());
//////            userManagement.setDbName(company.getDbName());
//////            userManagement.setActive(company.isActive());
//////            userManagement.setPhoneNumber(admin.getPhoneNumber());
//////
//////            // Save UserManagement
//////            userManagementRepository.save(userManagement);
//////            
//////
//////        }
////        
////        return new ApiResponse("success", "User updated", userRepository.save(user));    
////    }
//    
//    
//    
//    @Transactional
//    public void deleteUser(Long id) {
//        userRepository.deleteById(id);
//    }
//	
//    
//    @Autowired
//    private CompanyMasterRepository companyMasterRepository;
//
//	
//    @Transactional
//    public void saveAdminToMultipleDatabases(User user, Long companyId) {
//        // Step 1: Save admin in current database (primary)
//    	userRepository.save(user);
//
//        // Step 2: Fetch company database name
//        Optional<CompanyMaster> optionalCompany = companyMasterRepository.findById(companyId);
//        if (!optionalCompany.isPresent()) {
//            throw new RuntimeException("Company not found with ID: " + companyId);
//        }
//        String companyDbName = optionalCompany.get().getDbName();
//
//        // Step 3: Save admin in company-specific database
//        companyDbName="test_db";
//        saveAdminInSuperAdminDatabase(user, companyDbName);
//    }
//
//    private void saveAdminInSuperAdminDatabase(User user, String companyDbName) {
//       
//    	
//    	
//    	 // 1. Connection URL pointing to the correct database
//        String url = "jdbc:postgresql://localhost:5432/" + companyDbName;
//        String db_username = "postgres";  // Your database username
//        String password = "S0ft@321";  // Your database password
//
//        String company_id_sql="Select company_id from company_management where company_name=?";
//        
//        
//        String query="select id from company_master where company_name='"+companyDbName+"'";
////        ResultSet resultSet=
//          
////        ResultSet set= t.executeQuery();
//
//        
//        try (Connection connection = DriverManager.getConnection(url, db_username, password);
//                java.sql.PreparedStatement ps = connection.prepareStatement(company_id_sql))
//        {
//        		ResultSet r1=ps.executeQuery();
//        		while(r1.next())
//        		{
//        			System.out.println("company id"+r1.getInt(1));			
//        		}
//        
//        			
////               ps.setString(1, companyDbName);
////               
////               ps.executeUpdate();
////               System.out.println("Company ID =" + companyDbName);
//
//           } catch (Exception e) {
//               e.printStackTrace();
//               throw new RuntimeException("Error inserting admin into company database: " + companyDbName, e);
//           }
//       	
//
//        
//        
//        String sql = "INSERT INTO user_management " +
//        		"(company_id,company_name,db_name,is_active,password,"
//        		+ "user_email,user_name,user_type) " +
//        		"VALUES ( ?, ?, ?, ?, ? ,? ,? ,?)";
//        
//        
//        
//
//        try (Connection connection = DriverManager.getConnection(url, db_username, password);
//             java.sql.PreparedStatement ps = connection.prepareStatement(sql)) {
//
//            ps.setLong(1, user.getId());
//            ps.setString(2, user.getUserName());
//            ps.setString(3, user.getPassword());
//            ps.setString(4, user.getEmail());
////            ps.setString(5, admin.getAdminEmail());
////            ps.setString(6, admin.getCompanyId());
//
//            ps.executeUpdate();
//            System.out.println("Admin inserted successfully into " + companyDbName);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw new RuntimeException("Error inserting admin into company database: " + companyDbName, e);
//        }
//    	
//    }
//    
//    
//    public ApiResponse updateUser(Long id, UserManagement updatedUser) {
//    	System.out.println("coming in 1st line after entering user service");
//    	
//        Optional<UserManagement> existingUserOpt = userManagementRepository.findById(id);
//        if (existingUserOpt.isEmpty()) {
//            return new ApiResponse("error", "User not found", null);
//        }
//
//        System.out.println("coming till herererererere in user service");
//        UserManagement existingUser = existingUserOpt.get();
//
//        
//        // Update only the fields that are allowed to be changed
//        existingUser.setUserName(updatedUser.getUserName());
//        existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
////        existingUser.setPhoneNumber(updatedUser.getPhoneNumber());
//        existingUser.setDesignation(updatedUser.getDesignation());
//        String companyId=existingUser.getCompanyId();
//        String companyName=existingUser.getCompanyName();
//        String companyDbName=existingUser.getDbName();
//        boolean companyActive=existingUser.isActive();
//        String beforePassword=existingUser.getPassword();
//        String userEmail=existingUser.getUserEmail();
//        String userType=existingUser.getUserType();
//        
//        
//        
////        now remaining columns
//        existingUser.setCompanyId(companyId);
//        existingUser.setCompanyName(companyName);
//        existingUser.setDbName(companyDbName);
//        existingUser.setActive(companyActive);
//        existingUser.setPassword(updatedUser.getPassword());
//        existingUser.setUserEmail(userEmail);
//        existingUser.setUserType(userType);
//        
//        
//        
//        
//        // Preserve old password if not changed
//        if (updatedUser.getPassword() == null || updatedUser.getPassword().isEmpty()) {
////            updatedUser.setPassword(existingUser.getPassword());
//            existingUser.setPassword(updatedUser.getPassword());
//        }
//
//        updatedUser.setId(id);
//        
//        
////        existingUserOpt.setUserName(updatedUser.getUserName());
////      existingUserOpt.setPhoneCode(updatedUser.getPhoneCode());
////      existingUserOpt.setPhoneNumber(updatedUser.getPhoneNumber());
////      existingUserOpt.setDesignation(updatedUser.getDesignation());
////        
//        
//        
//        UserManagement savedUser = null;
//		try {
//			savedUser = userManagementRepository.save(existingUser);
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//
//        return new ApiResponse("success", "User updated successfully", savedUser);
//    }
//	
//    
//    
//    
//    
//    
//    
//    
//	
//}
