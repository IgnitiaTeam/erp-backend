package com.super_admin_erp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.dto.DashboardStatsDTO;
import com.super_admin_erp.repository.CompanyMasterRepository;
import com.super_admin_erp.repository.VendorRepository;
import com.super_admin_erp.repository.OemRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;

@RestController
@RequestMapping("/api/user-dashboard")
//@CrossOrigin("http://localhost:4200")  // Allow frontend to call
//@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
public class UserDashboardController {
//
//	 @Autowired
//	    private CompanyMasterRepository companyMasterRepository;
//
//	 @Autowired
//	 private PurchaseOrderRepository purchaseOrderRepository;
//	 
////	 
////	 @Autowired
////	 private D purchaseOrderRepository;
//	 
//	 @Autowired
//	 private DistributorRegisterRepository distributorRegisterRepository;
//	 
//	 @Autowired
//	 private OemRegisterRepository oemRegisterRepository;
//	 
//	 @Autowired
//	    private AdminRepository adminRepository;
//
//	    @GetMapping("/stats")
//	    public DashboardStatsDTO getDashboardStats() {
//	        long totalCompanies = companyMasterRepository.count();
//	        long totalAdmins = adminRepository.count();
//	        long activeCompanies = companyMasterRepository.countByIsActiveTrue();
//	        long inactiveCompanies = companyMasterRepository.countByIsActiveFalse();
//	        
//	        long totalOems=oemRegisterRepository.count();
//	        long totalDistributors=distributorRegisterRepository.count();
//System.out.println("Oem "+totalOems);
//
//
////	        return new DashboardStatsDTO(totalCompanies, totalAdmins, activeCompanies, inactiveCompanies);
//	        return new DashboardStatsDTO(totalCompanies, totalAdmins, totalDistributors, totalOems);
//	    }
//	    
}
