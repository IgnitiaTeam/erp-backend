//package com.super_admin_erp.controller;
//
//import com.super_admin_erp.config.AuthService;
//import com.super_admin_erp.config.DataSourceConfig;
//import com.super_admin_erp.config.DatabaseContextHolder;
//import com.super_admin_erp.dto.ApiResponse;
//import com.super_admin_erp.dto.EngineerRegistrationDto;
//import com.super_admin_erp.service.EngineerService;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import com.super_admin_erp.model.Engineer;
//import com.super_admin_erp.repository.EngineerRepository;
//
//import java.util.List;
//import java.util.Optional;
//
//@RestController
//@RequestMapping("/api/engineers")
//public class EngineerController {
//    
//    private final EngineerService engineerService;
//    private final DataSourceConfig dataSourceConfig;
//    @Autowired
//    private AuthService authService;
//
//    @Autowired
//    private EngineerRepository engineerRepository;
//    
//    @Autowired
//    public EngineerController(EngineerService engineerService, DataSourceConfig dataSourceConfig) {
//        this.engineerService = engineerService;
//        this.dataSourceConfig = dataSourceConfig;
//    }
//    
//    private void setDatabaseContextFromHeader(HttpServletRequest request) {
//        String dbName = request.getHeader("X-DB-Name");
//        if (dbName != null && !dbName.isEmpty()) {
//            dataSourceConfig.registerNewDataSource(dbName);
//            DatabaseContextHolder.setCurrentDb(dbName);
//        }
//    }
//
//    @PostMapping("/register")
//    public ResponseEntity<ApiResponse> registerEngineer(@RequestBody EngineerRegistrationDto registrationDto, HttpServletRequest request) {
//        try {
//            // Step 1: Register the user's credentials in the central database.
//            // This is a separate method call to avoid duplication.
//            engineerService.registerUserManagement(registrationDto);
//            
//            // Step 2: Save the engineer's details in the company-specific database.
//            // This is another separate method call.
//            engineerService.saveEngineerDetails(registrationDto);
//
//            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse("success", "Engineer registered successfully", null));
//        } catch (IllegalArgumentException e) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("error", e.getMessage(), null));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse("error", "Registration failed due to an internal error.", null));
//        }
//    }
//    
//    @GetMapping("/view-all")
//    public ResponseEntity<List<Engineer>> getAllEngineers(HttpServletRequest request) {
//        setDatabaseContextFromHeader(request);
//        List<Engineer> engineers = engineerService.getAllEngineers();
//        return ResponseEntity.ok(engineers);
//    }
//    
//    @GetMapping("/{id}")
//    public ResponseEntity<Engineer> getEngineerById(@PathVariable String id, HttpServletRequest request) {
//        setDatabaseContextFromHeader(request);
//        Optional<Engineer> engineer = engineerService.getEngineerById(id);
//        return engineer.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
//    }
//    
//    @PutMapping("/{id}")
//    public ResponseEntity<Engineer> updateEngineer(@PathVariable String id, @RequestBody EngineerRegistrationDto updatedEngineerDto, HttpServletRequest request) {
//        setDatabaseContextFromHeader(request);
//        try {
//            Engineer updatedEngineer = engineerService.updateEngineer(id, updatedEngineerDto);
//            return ResponseEntity.ok(updatedEngineer);
//        } catch (RuntimeException e) {
//            e.printStackTrace();
//            return ResponseEntity.notFound().build();
//        }
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<ApiResponse> deleteEngineer(@PathVariable String id, HttpServletRequest request) {
//        setDatabaseContextFromHeader(request);
//        try {
//            engineerService.deleteEngineer(id);
//            return ResponseEntity.ok(new ApiResponse("success", "Engineer deleted successfully with ID: " + id, null));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse("error", "Error deleting engineer.", null));
//        }
//    }
//    
//    @GetMapping("/get-id")
//    public ResponseEntity<String> getEngineerIdByEmail(@RequestParam String userEmail, HttpServletRequest request) {
//        // 1. Set the database context (this method must be defined elsewhere in the class)
//        setDatabaseContextFromHeader(request);
//
//        try {
//            // Normalize the email for the lookup
//            String cleanedEmail = userEmail.trim().toLowerCase();
//
//            // 2. Lookup the Engineer object
//            Optional<Engineer> engineerOpt = engineerRepository.findByEmailIgnoreCase(cleanedEmail);
//
//            if (engineerOpt.isPresent()) {
//                // 3. Extract the ID from the found Engineer object
//                String engineerId = engineerOpt.get().getId();
//                return ResponseEntity.ok(engineerId);
//            } else {
//                // 4. Handle Not Found Case
//                throw new RuntimeException("Engineer profile not found in company database.");
//            }
//        } catch (RuntimeException e) {
//            // Catches the exception thrown above or any other runtime error
//            return ResponseEntity.badRequest().body(e.getMessage());
//        } finally {
//            // Crucial: Clear the context after the operation is complete
//            DatabaseContextHolder.clear();
//        }
//    }
//}

//[[[[[[[[[[[[[[[[[[[[[[new code 19 jan 2026]]]]]]]]]]]]]]]]]]]]]]
		
package com.super_admin_erp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.dto.EngineerRegistrationDto;
import com.super_admin_erp.model.Engineer;
import com.super_admin_erp.service.EngineerService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/engineers")
public class EngineerController extends BaseController {

    private final EngineerService engineerService;

    public EngineerController(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    /**
     * REGISTER ENGINEER
     * 1. Save user credentials in CENTRAL DB (ignitia_db)
     * 2. Save engineer profile in COMPANY DB (from X-DB-Name)
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse> registerEngineer(
            @RequestBody EngineerRegistrationDto registrationDto,
            HttpServletRequest request) {

        String email = registrationDto.getEmail();

        try {
            // 1️⃣ CENTRAL DB (ignitia_db) – NO tenant context
            engineerService.registerUserManagement(registrationDto);

            // 2️⃣ COMPANY DB – DB name comes ONLY from header
            setDatabaseContextFromHeader(request);
            engineerService.saveEngineerDetails(registrationDto, request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse("success", "Engineer registered successfully", null));

        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse("error", e.getMessage(), null));

        } catch (Exception e) {
            e.printStackTrace();

            // 🔥 OPTIONAL (strongly recommended)
            // engineerService.rollbackCentralUser(email);

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("error", "Registration failed due to internal error", null));

        } finally {
            clearDatabaseContext();
        }
    }


    /**
     * VIEW ALL ENGINEERS (COMPANY DB)
     */
    @GetMapping("/view-all")
    public ResponseEntity<List<Engineer>> getAllEngineers(HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
        try {
            return ResponseEntity.ok(engineerService.getAllEngineers());
        } finally {
        	clearDatabaseContext();
        }
    }

    /**
     * GET ENGINEER BY ID (COMPANY DB)
     */
    @GetMapping("/{id}")
    public ResponseEntity<Engineer> getEngineerById(
            @PathVariable String id,
            HttpServletRequest request) {

    	setDatabaseContextFromHeader(request);
        try {
            return engineerService.getEngineerById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } finally {
        	clearDatabaseContext();
        }
    }

    /**
     * UPDATE ENGINEER (COMPANY DB)
     */
    @PutMapping("/{id}")
    public ResponseEntity<Engineer> updateEngineer(
            @PathVariable String id,
            @RequestBody EngineerRegistrationDto updatedDto,
            HttpServletRequest request) {

    	setDatabaseContextFromHeader(request);
        try {
            return ResponseEntity.ok(engineerService.updateEngineer(id, updatedDto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } finally {
        	clearDatabaseContext();
        }
    }

    /**
     * DELETE ENGINEER (COMPANY DB)
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteEngineer(
            @PathVariable String id,
            HttpServletRequest request) {

    	setDatabaseContextFromHeader(request);
        try {
            engineerService.deleteEngineer(id);
            return ResponseEntity.ok(
                    new ApiResponse("success", "Engineer deleted successfully", null));
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("error", "Error deleting engineer", null));
        } finally {
        	clearDatabaseContext();
        }
    }

    /**
     * GET ENGINEER ID BY EMAIL (COMPANY DB)
     */
    @GetMapping("/get-id")
    public ResponseEntity<String> getEngineerIdByEmail(
            @RequestParam String userEmail,
            HttpServletRequest request) {

    	setDatabaseContextFromHeader(request);
        try {
            String engineerId = engineerService.getEngineerIdByEmail(userEmail);
            return ResponseEntity.ok(engineerId);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } finally {
        	clearDatabaseContext();
        }
    }
}
		
