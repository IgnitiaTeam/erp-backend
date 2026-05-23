package com.super_admin_erp.service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.AdminDto;
import com.super_admin_erp.dto.AdminWithCompanyStatus;
//import com.super_admin_erp.model.Admin;
import com.super_admin_erp.model.CompanyMaster;
import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.payLoad.ApiResponse;

import com.super_admin_erp.repository.CompanyMasterRepository;
import com.super_admin_erp.repository.UserManagementRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
public class AdminService {
	
	 
	  private final BCryptPasswordEncoder passwordEncoder;
	 
	 
	 @Autowired
	    private CompanyMasterRepository companyMasterRepository;

	    @PersistenceContext
	    private EntityManager entityManager;
	    
	    @Autowired
	    private JdbcTemplate jdbcTemplate; // To execute raw SQL when needed
	    
	    
	    @Autowired
	    private UserManagementRepository userManagementRepository;
	 
	    @Autowired
	    public AdminService(JdbcTemplate jdbcTemplate1) {
	        this.passwordEncoder = new BCryptPasswordEncoder();
			this.jdbcTemplate = jdbcTemplate1;
	    }
	    
	    
	    
	    
	    

	    String current_db_name="";
	    public void CurrentDatabaseName() {
	        String sql = "SELECT current_database()";
	        String databaseName = jdbcTemplate.queryForObject(sql, String.class);

	        current_db_name=databaseName;
	        System.out.println("✅ Current working database: " + databaseName);
	       
	    }
	    
	    
	    void printing_company_id()
	    {
	    	String comp_db_name="XOXOXOXO";
	    	 String query="select id from company_master where company_name='"+comp_db_name+"'";
	    	
	    	 String url = "jdbc:postgresql://localhost:5432/" + "test_db";
	         String db_username = "postgres";  // Your database username
	         String password = "S0ft@321";  // Your database password
	    	 
	    	 
	        try (Connection connection = DriverManager.getConnection(url, db_username, password);
	                java.sql.PreparedStatement ps = connection.prepareStatement(query))
	        {
	        	
	        		ResultSet r1=ps.executeQuery();
	        		while(r1.next())
	        		{
	        			System.out.println("company id"+r1.getInt(1));			
	        		}
	        
	        			
//	               ps.setString(1, companyDbName);
//	               
//	               ps.executeUpdate();
//	               System.out.println("Company ID =" + companyDbName);

	           } catch (Exception e) {
	               e.printStackTrace();
	               throw new RuntimeException("Error inserting admin into company database: " + comp_db_name, e);
	           }
	       	
	    }
	    
	    
	    
	    

	    //fresh code for saving in multiple databases
	    @Transactional
//	    public void saveAdminToMultipleDatabases(Admin admin, Long companyId) {
	    	public void saveAdminToMultipleDatabases(AdminDto admin, Long companyId) {
	        // Step 1: Save admin in current database (primary)
//	        adminRepository.save(admin);
	        CurrentDatabaseName();
//	        printing_company_id();
	        
	        
	        
	        // Step 2: Fetch company database name
	        Optional<CompanyMaster> optionalCompany = companyMasterRepository.findById(companyId);
	        if (!optionalCompany.isPresent()) {
	            throw new RuntimeException("Company not found with ID: " + companyId);
	        }
	        String companyDbName = optionalCompany.get().getDbName();

	        // Step 3: Save admin in company-specific database
	        saveAdminInCompanyDatabase(admin, companyDbName);
	    }

//	    private void saveAdminInCompanyDatabase(Admin admin, String companyDbName) {
	    	private void saveAdminInCompanyDatabase(AdminDto admin, String companyDbName) {
	       
	    	 // 1. Connection URL pointing to the correct database
	        String url = "jdbc:postgresql://localhost:5432/" + companyDbName;
	        String user = "postgres";  // Your database username
	        String password = "S0ft@321";  // Your database password

	        String sql = "INSERT INTO admin " +
	                     "(id, admin_name, company_name, password, admin_email, company_id) " +
	                     "VALUES (?, ?, ?, ?, ?, ?)";

	        try (Connection connection = DriverManager.getConnection(url, user, password);
	             java.sql.PreparedStatement ps = connection.prepareStatement(sql)) {

	            ps.setLong(1, admin.getId());
	            ps.setString(2, admin.getAdminName());
	            ps.setString(3, admin.getCompanyName());
	            ps.setString(4, admin.getPassword());
	            ps.setString(5, admin.getAdminEmail());
	            ps.setString(6, admin.getCompanyId());

	            ps.executeUpdate();
	            System.out.println("Admin inserted successfully into " + companyDbName);

	        } catch (Exception e) {
	            e.printStackTrace();
	            throw new RuntimeException("Error inserting admin into company database: " + companyDbName, e);
	        }
	    	
	    	
	    	
	    	
	    }
	    
	    
	    
	    
	    
	    
	    
	    public List<AdminWithCompanyStatus> getAdminsWithCompanyStatus() {
//	        String query = "SELECT a.id, a.admin_name, c.company_name, c.is_active FROM admin a JOIN company_master c ON a.company_id = c.id";
//	        String query = "SELECT a.id, a.admin_name, c.company_name, c.is_active FROM admin a JOIN company_master c ON CAST(a.company_id AS bigint) = c.id";

	    	String query="SELECT a.id, a.admin_name, c.company_name, c.is_active " +
            "FROM public.admin a " +
            "JOIN public.company_master c ON CAST(a.company_id AS bigint) = c.id";
	        
	        
	        try {
	            return jdbcTemplate.query(query, new BeanPropertyRowMapper<>(AdminWithCompanyStatus.class));
	        } catch (DataAccessException e) {
	            e.printStackTrace();
	            return null;
	        }
	    }
	    
	    

//	    public Admin createAdmin(Admin admin) {
//	        return adminRepository.save(admin);
//	    }
	    
	    
	    
	    @Transactional
//	    public Admin createAdmin(Admin admin,Long companyId) throws Exception {
	    	public void createAdmin(AdminDto admin,Long companyId) throws Exception {
	        // Save Admin first
	    	
	    	
	    	
//	    	if (adminRepository.existsByPhoneNumber(admin.getPhoneNumber())) {
//	            throw new Exception("Admin Phone Number already exists");
//	        }
//	        if (adminRepository.existsByAdminEmail(admin.getAdminEmail())) {
//	            throw new Exception("Admin Email already exists");
//	        }
//	       
	        
	        
	        
	        
//	        Admin savedAdmin = adminRepository.save(admin);

	        // Fetch dbName and isActive from CompanyMaster
	        Optional<CompanyMaster> companyOpt = Optional.of(companyMasterRepository.findByCompanyName(admin.getCompanyName()));

	        if (companyOpt.isPresent()) {
	            CompanyMaster company = companyOpt.get();

	            // Create UserManagement entity
	            UserManagement userManagement = new UserManagement();
	            userManagement.setUserName(admin.getAdminName());
	            userManagement.setUserEmail(admin.getAdminEmail());
	            userManagement.setUserType("Admin"); // Fixed value
//	            userManagement.setPassword(    admin.getPassword());
	            userManagement.setPassword(passwordEncoder.encode(admin.getPassword()));
	         
	            userManagement.setCompanyName(admin.getCompanyName());
	            userManagement.setCompanyId(admin.getCompanyId());
	            userManagement.setDbName(company.getDbName());
	            userManagement.setActive(company.isActive());
	            userManagement.setPhoneNumber(admin.getPhoneNumber());
	            userManagement.setDesignation("Admin");
	            userManagement.setFirstLogin(true);

	            // Save UserManagement
	            userManagementRepository.save(userManagement);
	            
	            
	            
	            
	       	 // 1. Connection URL pointing to the correct database
		        String url = "jdbc:postgresql://localhost:5432/" + company.getDbName();
		        String user = "postgres";  // Your database username
		        String password = "S0ft@321";  // Your database password

		        String sql = "INSERT INTO users " +
		                     "(user_name, designation, phone_code, email, phone_number,password,user_type) " +
		                     "VALUES (?, ?, ?, ?, ?,?,?)";

		        try (Connection connection = DriverManager.getConnection(url, user, password);
		             java.sql.PreparedStatement ps = connection.prepareStatement(sql)) {

//		            ps.setLong(1, admin.getId());
		            ps.setString(1, admin.getAdminName());
		            ps.setString(2, "");
		            ps.setString(3, "");
		            ps.setString(4, admin.getAdminEmail());
		            ps.setString(5, admin.getPhoneNumber());
		            ps.setString(6, admin.getPassword());
		            ps.setString(7, "admin");

		            ps.executeUpdate();
		            System.out.println("Admin inserted successfully into " + company.getDbName());

		        } catch (Exception e) {
		            e.printStackTrace();
		            throw new RuntimeException("Error inserting admin into company database: " + company.getDbName(), e);
		        }
		    	
		    	
	            

	        } else {
	            throw new RuntimeException("Company not found with name: " + admin.getCompanyName());
	        }

//	        return savedAdmin;
	    }
	    
	    
//	    public List<Admin> getAllAdmins() {
//	        return adminRepository.findAll(); // Make sure this repository exists and extends JpaRepository
//	    }
}
