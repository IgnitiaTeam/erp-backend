package com.super_admin_erp.controller;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.dto.CompanyDetailsDto;
import com.super_admin_erp.dto.CompanyDetailsWithUserCountDto;
import com.super_admin_erp.dto.DashboardStatsDTO;
import com.super_admin_erp.model.CompanyMaster;
import com.super_admin_erp.repository.CompanyMasterRepository;
import com.super_admin_erp.repository.UserManagementRepository;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

	 @Autowired
	    private CompanyMasterRepository companyMasterRepository;

	  
	    
	    @Autowired
	    private UserManagementRepository userManagementRepository;
	    

	    @GetMapping("/stats")
	    public DashboardStatsDTO getDashboardStats() {
	        long totalCompanies = companyMasterRepository.count();
//	        long totalAdmins = adminRepository.count();
	        long totalAdmins = 10000;
	        long activeCompanies = companyMasterRepository.countByIsActiveTrue();
	        long inactiveCompanies = companyMasterRepository.countByIsActiveFalse();

	        return new DashboardStatsDTO(totalCompanies, totalAdmins, activeCompanies, inactiveCompanies);
	    }
	    
	    @GetMapping("/companydetails")
	    public List<CompanyDetailsWithUserCountDto> getCompanyDetails() {
	    	 List<CompanyDetailsWithUserCountDto> responseList = new ArrayList<>();
	    	    List<CompanyMaster> companies = companyMasterRepository.findAll();

	    	    for (CompanyMaster company : companies) {
	    	        String companyIdAsString = String.valueOf(company.getId());

	    	        int adminCount = userManagementRepository.countByCompanyIdAndUserType(companyIdAsString, "Admin");
	    	        int userCount = userManagementRepository.countByCompanyIdAndUserType(companyIdAsString, "User");

	    	        String logoBase64 = null;
	    	        if (company.getLogo() != null) {
	    	            logoBase64 = Base64.getEncoder().encodeToString(company.getLogo());
	    	        }

	    	        CompanyDetailsWithUserCountDto dto = new CompanyDetailsWithUserCountDto(
	    	            company.getId(),
	    	            company.getCompanyName(),
	    	            company.getEmail(),
	    	            adminCount,
	    	            userCount,
	    	            logoBase64,
	    	            company.isActive()
	    	        );

	    	        responseList.add(dto);
	    	    }

	    	    return responseList;
	    }
}
