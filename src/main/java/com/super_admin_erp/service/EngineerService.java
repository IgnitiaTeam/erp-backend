package com.super_admin_erp.service;

import com.super_admin_erp.dto.EngineerRegistrationDto;
import com.super_admin_erp.model.Engineer;
import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.repository.EngineerRepository;

import jakarta.servlet.http.HttpServletRequest;

//import com.super_admin_erp.repository.UserManagementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

import org.springframework.util.StringUtils;
//
//@Service
//public class EngineerService {
//
//    private final EngineerRepository engineerRepository;
//    private final UserManagementRepository userManagementRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    @Value("${spring.datasource.username}")
//    private String dbUsername;
//
//    @Value("${spring.datasource.password}")
//    private String dbPassword;
//    
//    // We will no longer use the companyMasterRepository for simplicity as you are providing the company details directly
//    // private final CompanyMasterRepository companyMasterRepository;
//
//    @Autowired
//    public EngineerService(
//        EngineerRepository engineerRepository,
//        UserManagementRepository userManagementRepository,
//        PasswordEncoder passwordEncoder) {
//        this.engineerRepository = engineerRepository;
//        this.userManagementRepository = userManagementRepository;
//        this.passwordEncoder = passwordEncoder;
//    }
//    
////    @Transactional
//    public void registerUserManagement(EngineerRegistrationDto registrationDto) {
//        try {
//            String url = "jdbc:postgresql://localhost:5432/ignitia_db";
//            
//            // Check for existing user to prevent duplicates
//            Optional<UserManagement> existingUser = userManagementRepository.findByUserEmail(registrationDto.getEmail());
//            if (existingUser.isPresent()) {
//                throw new IllegalArgumentException("Email is already registered.");
//            }
//
//            String insertQuery = "INSERT INTO user_management (is_Active, password, company_id, company_name, db_name, phone_number, user_email, user_name, user_type, designation,first_login) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";
//            
//            try (Connection connection = DriverManager.getConnection(url, dbUsername, dbPassword);
//                 PreparedStatement ps = connection.prepareStatement(insertQuery)) {
//                
//                String hashedPassword = passwordEncoder.encode(registrationDto.getPassword());
//
//                ps.setBoolean(1, true);
//                ps.setString(2, hashedPassword);
//                ps.setString(3, registrationDto.getCompanyId());
//                ps.setString(4, registrationDto.getCompanyName());
//                ps.setString(5, registrationDto.getDbName());
//                ps.setString(6, registrationDto.getMobile());
//                ps.setString(7, registrationDto.getEmail());
//                ps.setString(8, registrationDto.getName());
//                ps.setString(9, "engineer");
//                ps.setString(10, registrationDto.getDesignation());
//                ps.setBoolean(11, true);
//                
//                
//                ps.executeUpdate();
//                System.out.println("UserManagement record inserted via direct JDBC.");
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw new RuntimeException("Failed to register user in ignitia_db.", e);
//        }
//    }
//
//    /**
//     * Saves the engineer's details to the company-specific database.
//     * This method is called only after successful user registration.
//     */
//    public void saveEngineerDetails(EngineerRegistrationDto registrationDto) {
//        try {
//            String companyDbName = registrationDto.getDbName();
//            String url = "jdbc:postgresql://localhost:5432/" + companyDbName;
//            
//            // Generate a new engineer ID (you may want to use a sequence in the DB instead)
//            String nextEngineerId = "ER1";
//            try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
//                 PreparedStatement ps = conn.prepareStatement("SELECT engineer_id FROM public.engineer ORDER BY engineer_id DESC LIMIT 1")) {
//                ResultSet rs = ps.executeQuery();
//                if (rs.next()) {
//                    String lastId = rs.getString("engineer_id");
//                    int lastNumber = Integer.parseInt(lastId.substring(2));
//                    nextEngineerId = "ER" + (lastNumber + 1);
//                }
//            }
//            
//            String insertEngineerQuery = "INSERT INTO public.engineer (engineer_id, designation, email, location, mobile, name, qualification, specialization) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
//            
//            try (Connection connection = DriverManager.getConnection(url, dbUsername, dbPassword);
//                 PreparedStatement ps = connection.prepareStatement(insertEngineerQuery)) {
//                
//                ps.setString(1, nextEngineerId);
//                ps.setString(2, registrationDto.getDesignation());
//                ps.setString(3, registrationDto.getEmail());
//                ps.setString(4, registrationDto.getLocation());
//                ps.setString(5, registrationDto.getMobile());
//                
//                ps.setString(6, registrationDto.getName());
//                ps.setString(7, registrationDto.getQualification());
//                ps.setString(8, registrationDto.getSpecialization());
//                
//                ps.executeUpdate();
//                System.out.println("Engineer record inserted successfully into " + companyDbName + ".");
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            throw new RuntimeException("Failed to save engineer details.", e);
//        }
//    }
//    // The rest of your methods will now need to be updated to use this manual connection method as well.
//    // However, to get you working, let's just focus on the core registration logic.
//    // For now, the below methods can remain as they are, but be aware they may not work as expected
//    // if the DataSourceConfig is not correctly configured for dynamic routing.
//
//    @Transactional(readOnly = true)
//    public List<Engineer> getAllEngineers() {
//        return engineerRepository.findAll();
//    }
//    
//    @Transactional(readOnly = true)
//    public Optional<Engineer> getEngineerById(String id) {
//        return engineerRepository.findById(id);
//    }
//    
//    @Transactional
//    public Engineer updateEngineer(String id, EngineerRegistrationDto updatedEngineerDto) {
//        Optional<Engineer> existingEngineerOpt = engineerRepository.findById(id);
//
//        if (existingEngineerOpt.isPresent()) {
//            Engineer engineerToUpdate = existingEngineerOpt.get();
//
//            if (updatedEngineerDto.getPassword() != null && !updatedEngineerDto.getPassword().isEmpty()) {
//                // This part would also need a direct JDBC connection to update the password in ignitia_db
//            }
//            
//            engineerToUpdate.setName(updatedEngineerDto.getName());
//            engineerToUpdate.setQualification(updatedEngineerDto.getQualification());
//            engineerToUpdate.setSpecialization(updatedEngineerDto.getSpecialization());
//            engineerToUpdate.setDesignation(updatedEngineerDto.getDesignation());
//            engineerToUpdate.setMobile(updatedEngineerDto.getMobile());
//            engineerToUpdate.setLocation(updatedEngineerDto.getLocation());
//            engineerToUpdate.setEmail(updatedEngineerDto.getEmail());
//            
//            return engineerRepository.save(engineerToUpdate);
//        } else {
//            throw new RuntimeException("Engineer not found with ID: " + id);
//        }
//    }
//    
//    @Transactional
//    public void deleteEngineer(String id) {
//        engineerRepository.deleteById(id);
//    }
//}






@Service
public class EngineerService {

    private final EngineerRepository engineerRepository;
//    private final UserManagementRepository userManagementRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${spring.datasource.username}")
    private String dbUsername;

    @Value("${spring.datasource.password}")
    private String dbPassword;
    
    // We will no longer use the companyMasterRepository for simplicity as you are providing the company details directly
    // private final CompanyMasterRepository companyMasterRepository;

    @Autowired
    public EngineerService(
        EngineerRepository engineerRepository,
//        UserManagementRepository userManagementRepository,
        PasswordEncoder passwordEncoder) {
        this.engineerRepository = engineerRepository;
//        this.userManagementRepository = userManagementRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
//    @Transactional
    public void registerUserManagement(EngineerRegistrationDto registrationDto) {

        String url = "jdbc:postgresql://localhost:5432/ignitia_db";

        try (Connection connection = DriverManager.getConnection(url, dbUsername, dbPassword)) {

            // 1️⃣ CHECK EMAIL EXISTS (CENTRAL DB)
            String checkQuery = "SELECT 1 FROM user_management WHERE user_email = ?";
            try (PreparedStatement checkPs = connection.prepareStatement(checkQuery)) {
                checkPs.setString(1, registrationDto.getEmail());

                ResultSet rs = checkPs.executeQuery();
                if (rs.next()) {
                    throw new IllegalArgumentException("Email is already registered.");
                }
            }

            // 2️⃣ INSERT USER
            String insertQuery = """
                INSERT INTO user_management
                (is_active, password, company_id, company_name, db_name,
                 phone_number, user_email, user_name, user_type, designation, first_login)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

            try (PreparedStatement ps = connection.prepareStatement(insertQuery)) {

                ps.setBoolean(1, true);
                ps.setString(2, passwordEncoder.encode(registrationDto.getPassword()));
                ps.setString(3, registrationDto.getCompanyId());
                ps.setString(4, registrationDto.getCompanyName());
                ps.setString(5, registrationDto.getDbName());
                ps.setString(6, registrationDto.getMobile());
                ps.setString(7, registrationDto.getEmail());
                ps.setString(8, registrationDto.getName());
                ps.setString(9, "engineer");
                ps.setString(10, registrationDto.getDesignation());
                ps.setBoolean(11, true);

                ps.executeUpdate();
            }

            System.out.println("User registered in ignitia_db successfully");

        } catch (IllegalArgumentException e) {
            throw e;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to register user in ignitia_db", e);
        }
    }


    /**
     * Saves the engineer's details to the company-specific database.
     * This method is called only after successful user registration.
     */
    public void saveEngineerDetails(
        EngineerRegistrationDto registrationDto,
        HttpServletRequest request) {

    String companyDbName = request.getHeader("X-DB-Name");

    if (companyDbName == null || companyDbName.isBlank()) {
        throw new RuntimeException("X-DB-Name header is missing");
    }

    String url = "jdbc:postgresql://localhost:5432/" + companyDbName;

    try {
        // 🔍 1. CHECK EMAIL EXISTS (COMPANY DB)
        String checkSql =
                "SELECT 1 FROM public.engineer WHERE LOWER(email) = LOWER(?)";

        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
             PreparedStatement checkPs = conn.prepareStatement(checkSql)) {

            checkPs.setString(1, registrationDto.getEmail());
            ResultSet rs = checkPs.executeQuery();

            if (rs.next()) {
                throw new RuntimeException(
                        "Engineer already exists in company DB: " + companyDbName
                );
            }
        }

        // 🔢 2. GENERATE ENGINEER ID USING SEQUENCE
        long seqValue;

        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
             PreparedStatement ps = conn.prepareStatement(
                     "SELECT nextval('engineer_seq')")) {

            ResultSet rs = ps.executeQuery();
            rs.next();
            seqValue = rs.getLong(1);
        }

        String nextEngineerId = "ER" + seqValue;

        // ➕ 3. INSERT ENGINEER
        String insertSql = """
            INSERT INTO public.engineer
            (engineer_id, designation, email, location, mobile, name, qualification, specialization)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
             PreparedStatement ps = conn.prepareStatement(insertSql)) {

            ps.setString(1, nextEngineerId);
            ps.setString(2, registrationDto.getDesignation());
            ps.setString(3, registrationDto.getEmail().trim().toLowerCase());
            ps.setString(4, registrationDto.getLocation());
            ps.setString(5, registrationDto.getMobile());
            ps.setString(6, registrationDto.getName());
            ps.setString(7, registrationDto.getQualification());
            ps.setString(8, registrationDto.getSpecialization());

            ps.executeUpdate();
        }

        System.out.println("Engineer " + nextEngineerId +
                " inserted successfully into " + companyDbName);

    } catch (Exception e) {
        e.printStackTrace();
        throw new RuntimeException("Failed to save engineer details", e);
    }
}


    
//  public void registerUserManagement(EngineerRegistrationDto registrationDto) {
//  try {
//      String url = "jdbc:postgresql://localhost:5432/ignitia_db";
//      
//      // Check for existing user to prevent duplicates
//      Optional<UserManagement> existingUser = userManagementRepository.findByUserEmail(registrationDto.getEmail());
//      if (existingUser.isPresent()) {
//          throw new IllegalArgumentException("Email is already registered.");
//      }
//
//      String insertQuery = "INSERT INTO user_management (is_Active, password, company_id, company_name, db_name, phone_number, user_email, user_name, user_type, designation,first_login) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?,?)";
//      
//      try (Connection connection = DriverManager.getConnection(url, dbUsername, dbPassword);
//           PreparedStatement ps = connection.prepareStatement(insertQuery)) {
//          
//          String hashedPassword = passwordEncoder.encode(registrationDto.getPassword());
//
//          ps.setBoolean(1, true);
//          ps.setString(2, hashedPassword);
//          ps.setString(3, registrationDto.getCompanyId());
//          ps.setString(4, registrationDto.getCompanyName());
//          ps.setString(5, registrationDto.getDbName());
//          ps.setString(6, registrationDto.getMobile());
//          ps.setString(7, registrationDto.getEmail());
//          ps.setString(8, registrationDto.getName());
//          ps.setString(9, "engineer");
//          ps.setString(10, registrationDto.getDesignation());
//          ps.setBoolean(11, true);
//          
//          
//          ps.executeUpdate();
//          System.out.println("UserManagement record inserted via direct JDBC.");
//      }
//  } catch (Exception e) {
//      e.printStackTrace();
//      throw new RuntimeException("Failed to register user in ignitia_db.", e);
//  }
//}
//
///**
//* Saves the engineer's details to the company-specific database.
//* This method is called only after successful user registration.
//*/
//public void saveEngineerDetails(EngineerRegistrationDto registrationDto) {
//  try {
//      String companyDbName = registrationDto.getDbName();
//      String url = "jdbc:postgresql://localhost:5432/" + companyDbName;
//      
//      // Generate a new engineer ID (you may want to use a sequence in the DB instead)
//      String nextEngineerId = "ER1";
//      try (Connection conn = DriverManager.getConnection(url, dbUsername, dbPassword);
//           PreparedStatement ps = conn.prepareStatement("SELECT engineer_id FROM public.engineer ORDER BY engineer_id DESC LIMIT 1")) {
//          ResultSet rs = ps.executeQuery();
//          if (rs.next()) {
//              String lastId = rs.getString("engineer_id");
//              int lastNumber = Integer.parseInt(lastId.substring(2));
//              nextEngineerId = "ER" + (lastNumber + 1);
//          }
//      }
//      
//      String insertEngineerQuery = "INSERT INTO public.engineer (engineer_id, designation, email, location, mobile, name, qualification, specialization) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
//      
//      try (Connection connection = DriverManager.getConnection(url, dbUsername, dbPassword);
//           PreparedStatement ps = connection.prepareStatement(insertEngineerQuery)) {
//          
//          ps.setString(1, nextEngineerId);
//          ps.setString(2, registrationDto.getDesignation());
//          ps.setString(3, registrationDto.getEmail());
//          ps.setString(4, registrationDto.getLocation());
//          ps.setString(5, registrationDto.getMobile());
//          
//          ps.setString(6, registrationDto.getName());
//          ps.setString(7, registrationDto.getQualification());
//          ps.setString(8, registrationDto.getSpecialization());
//          
//          ps.executeUpdate();
//          System.out.println("Engineer record inserted successfully into " + companyDbName + ".");
//      }
//  } catch (Exception e) {
//      e.printStackTrace();
//      throw new RuntimeException("Failed to save engineer details.", e);
//  }
//}
    // The rest of your methods will now need to be updated to use this manual connection method as well.
    // However, to get you working, let's just focus on the core registration logic.
    // For now, the below methods can remain as they are, but be aware they may not work as expected
    // if the DataSourceConfig is not correctly configured for dynamic routing.

    @Transactional(readOnly = true)
    public List<Engineer> getAllEngineers() {
        return engineerRepository.findAll();
    }
    
    @Transactional(readOnly = true)
    public Optional<Engineer> getEngineerById(String id) {
        return engineerRepository.findById(id);
    }
    
    @Transactional
    public Engineer updateEngineer(String id, EngineerRegistrationDto updatedEngineerDto) {
        Optional<Engineer> existingEngineerOpt = engineerRepository.findById(id);

        if (existingEngineerOpt.isPresent()) {
            Engineer engineerToUpdate = existingEngineerOpt.get();

            if (updatedEngineerDto.getPassword() != null && !updatedEngineerDto.getPassword().isEmpty()) {
                // This part would also need a direct JDBC connection to update the password in ignitia_db
            }
            
            engineerToUpdate.setName(updatedEngineerDto.getName());
            engineerToUpdate.setQualification(updatedEngineerDto.getQualification());
            engineerToUpdate.setSpecialization(updatedEngineerDto.getSpecialization());
            engineerToUpdate.setDesignation(updatedEngineerDto.getDesignation());
            engineerToUpdate.setMobile(updatedEngineerDto.getMobile());
            engineerToUpdate.setLocation(updatedEngineerDto.getLocation());
            engineerToUpdate.setEmail(updatedEngineerDto.getEmail());
            
            return engineerRepository.save(engineerToUpdate);
        } else {
            throw new RuntimeException("Engineer not found with ID: " + id);
        }
    }
    
    @Transactional
    public void deleteEngineer(String id) {
        engineerRepository.deleteById(id);
    }
    
    public String getEngineerIdByEmail(String userEmail) {

        if (!StringUtils.hasText(userEmail)) {
            throw new IllegalArgumentException("Email must not be empty");
        }

        String cleanedEmail = userEmail.trim().toLowerCase();

        return engineerRepository.findByEmailIgnoreCase(cleanedEmail)
                .map(Engineer::getId)
                .orElseThrow(() ->
                        new RuntimeException("Engineer profile not found for email: " + cleanedEmail)
                );
    }
}