package com.super_admin_erp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.CompanyDbResponse;
import com.super_admin_erp.model.CompanyMaster;
import com.super_admin_erp.model.UserManagement;
import com.super_admin_erp.payLoad.ApiResponse;
import com.super_admin_erp.repository.CompanyMasterRepository;
import com.super_admin_erp.repository.UserManagementRepository;

import jakarta.transaction.Transactional;

@Service
public class CompanyMasterService {

	@Autowired
	private CompanyMasterRepository companyMasterRepository;
	
	@Autowired
	private UserManagementRepository userManagementRepository;
	
	
	
	
	public List<CompanyMaster> getAllCompany()
	{
		return companyMasterRepository.findAll();
	}
	
	
//	public ResponseEntity<ApiResponse> createCompany(CompanyMaster company) {
////        Optional<RolesMaster> existing = companyMasterRepo.findByRoleName(role.getRoleName());
//       
//        CompanyMaster saved = companyMasterRepo.save(company);
////        return ResponseEntity.ok(new ApiResponse("Role created successfully", true, saved));
//        return ResponseEntity.ok(new ApiResponse());
//    }


	public ResponseEntity<ApiResponse> createCompany(CompanyMaster company) throws Exception {
		
//		if (companyMasterRepository.existsByCompanyName(company.getCompanyName())) {
//            throw new Exception("Company Name already exists");
//        }
        if (companyMasterRepository.existsByCorporateOfficePhone(company.getCorporateOfficePhone())) {
            throw new Exception("Corporate Office PhoneNumber already exists");
        }
        if (companyMasterRepository.existsByRegisteredOfficePhone(company.getRegisteredOfficePhone())) {
        	throw new Exception("Registered Office PhoneNumber already exists");
        }
        
        
        if (companyMasterRepository.existsByPanNumber(company.getPanNumber())) {
            throw new Exception("PAN Number already exists");
        }
        if (companyMasterRepository.existsByEmail(company.getEmail())) {
            throw new Exception("Email already exists");
        }
        if (companyMasterRepository.existsByGstin(company.getGstin())) {
            throw new Exception("GSTIN already exists");
        }
        
//        if (companyMasterRepository.existsByETenderId(company.getETenderId())) {
//            throw new Exception("E-Tender ID already exists");
//        }
        
        
		
		 CompanyMaster saved = companyMasterRepository.save(company);
//       return ResponseEntity.ok(new ApiResponse("Role created successfully", true, saved));
       return ResponseEntity.ok(new ApiResponse());
	}
	
	
	
	
	
	
	// Update Company Status (Active/Deactivated)
    public boolean updateCompanyStatus(Long companyId, String status) {
        Optional<CompanyMaster> companyOpt = companyMasterRepository.findById(companyId);
        if (companyOpt.isPresent()) {
            CompanyMaster company = companyOpt.get();
            company.setActive(false);  // Update the status field
            companyMasterRepository.save(company);
            return true;
        }
        return false;
    }

    // Get Company by ID
    public CompanyMaster getCompanyById(Long companyId) {
        return companyMasterRepository.findById(companyId).orElse(null);
    }
	
    
    public void activateCompany(Long companyId) {
        CompanyMaster company = companyMasterRepository.findById(companyId)
            .orElseThrow(() -> new RuntimeException("Company not found"));
        company.setActive(true);
        companyMasterRepository.save(company);
        String cid=""+companyId;

//        UserManagement userManagement=userManagementRepository.findByCompanyId(cid)
//        		.orElseThrow(() -> new RuntimeException("Company not found"));
//        userManagement.setActive(true);
//        userManagementRepository.save(userManagement);
        List<UserManagement> userList = userManagementRepository.findByCompanyId(cid); // companyId is Long
        for (UserManagement user : userList) {
            user.setActive(true);
        }
        userManagementRepository.saveAll(userList);
        
    }

    public void deactivateCompany(Long companyId) {
        CompanyMaster company = companyMasterRepository.findById(companyId)
            .orElseThrow(() -> new RuntimeException("Company not found"));
        company.setActive(false);
        companyMasterRepository.save(company);
        
        String cid=""+companyId;
//        UserManagement userManagement=userManagementRepository.findByCompanyId(cid)
//        		.orElseThrow(() -> new RuntimeException("Company not found"));
//        userManagement.setActive(false);
//        userManagementRepository.save(userManagement);
        List<UserManagement> userList = userManagementRepository.findByCompanyId(cid); // companyId is Long
        for (UserManagement user : userList) {
            user.setActive(false);
        }
        userManagementRepository.saveAll(userList);
    
    }
	
    
    
    
//    @Transactional
//    public CompanyDbResponse selectCompanyDatabase(String companyName, String adminName) {
//        // Check if company and admin exist in the main database
//        Admin admin = adminRepository.findByAdminName(adminName);
//        CompanyMaster companyMaster = companyMasterRepository.findByCompanyName(companyName);
//
//        if (admin != null && companyMaster != null && companyMaster.isActive()) {
//            // If validation is successful, return the company database name and status
//            return new CompanyDbResponse(true, companyMaster.getDbName());
//        } else {
//            // Return an error if validation fails
//            return new CompanyDbResponse(false, "Invalid company or admin name, or company is inactive.");
//        }
//    }
    
    
}
