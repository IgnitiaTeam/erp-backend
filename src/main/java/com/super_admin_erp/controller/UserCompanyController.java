//package com.super_admin_erp.controller;
//
//import java.util.Base64;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.super_admin_erp.config.DataSourceConfig;
//import com.super_admin_erp.model.UserCompany;
//import com.super_admin_erp.repository.UserCompanyRepository;
//
//import jakarta.servlet.http.HttpServletRequest;
//
//@RestController
//@RequestMapping("/admin/company-details")
//public class UserCompanyController extends BaseController {
//	
//	
//	@Autowired
//    private DataSourceConfig dataSourceConfig;
//	
//	
//	@Autowired
//	private UserCompanyRepository userCompanyRepository;
//	
////	 @GetMapping("/info")
////	    public ResponseEntity<Optional<UserCompany>> getCompanyInfo(HttpServletRequest request) {
////	        setDatabaseContextFromHeader(request);
//////	        System.out.println("db from request"+request);
////	        System.out.println("going to entere========================");
////	        Optional<UserCompany> optional = userCompanyRepository.findFirstByOrderByIdAsc();
////	        if (optional.isPresent()) {
////	        	
//////	        	System.out.println("present========================");
//////	            UserCompany company = optional.get();
//////	            Map<String, Object> response = new HashMap<>();
////	            
////	            
//////	            chang
//////	            response.put("companyName", company.getCompanyName());
//////	            response.put("logo", company.getLogo());
////
//////	            if (company.getLogo() != null) {
//////	                String base64Logo = Base64.getEncoder().encodeToString(company.getLogo());
//////	                response.put("companyLogo", base64Logo);
//////	            } else {
//////	                response.put("companyLogo", null);
//////	            }
//////	            return company != null ? ResponseEntity.ok(company) : ResponseEntity.notFound().build();
////	            return ResponseEntity.ok(optional);
////	        } else {
////	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
////	        }
////	    }
//	
//	
//	
//	 @GetMapping("/info")
//	    public ResponseEntity<String> getCompanyLogo(HttpServletRequest request) {
//	        setDatabaseContextFromHeader(request);
//
//	        Optional<UserCompany> optional = userCompanyRepository.findFirstByOrderByIdAsc();
//	        if (optional.isPresent()) {
//	            UserCompany company = optional.get();
//	            byte[] logoBytes = company.getLogo();
//
//	            if (logoBytes != null) {
//	                String base64Logo = Base64.getEncoder().encodeToString(logoBytes);
//	                String dataUri = "data:image/png;base64," + base64Logo; // You can change "png" to "jpeg" if needed
//	                return ResponseEntity.ok(dataUri);
//	            } else {
//	                return ResponseEntity.ok().body(null); // No logo found
//	            }
//	        } else {
//	            return ResponseEntity.notFound().build();
//	        }
//	    }
//	
//}






package com.super_admin_erp.controller;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.dto.UserCompanyInfoDTO;
import com.super_admin_erp.model.CompanyMaster;
import com.super_admin_erp.model.UserCompany;
import com.super_admin_erp.repository.UserCompanyRepository;
import com.super_admin_erp.service.CompanyMasterService;
import com.super_admin_erp.service.UserCompanyService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/admin/company-logo")
public class UserCompanyController extends BaseController {

    @Autowired
    private UserCompanyRepository userCompanyRepository;
    
    @Autowired
    private UserCompanyService userCompanyService;
    
    @Autowired
    private CompanyMasterService companyMasterService;

//    @GetMapping("/info")
//    	public ResponseEntity<Map<String, Object>>  getCompanyLogo(HttpServletRequest request) {
//        setDatabaseContextFromHeader(request);
//        try {
//            Map<String, Object> response = new HashMap<>();
//            UserCompany company = userCompanyRepository.findFirstByOrderByIdAsc(); // or findById if you use ID
//            response.put("companyName", company.getCompanyName());
//            if (company.getLogo() != null) {
//            	
//            	byte[] tempLogo=company.getLogo();
//            	System.out.println("tempppologo"+tempLogo);
//            	
//                String base64Logo = Base64.getEncoder().encodeToString(company.getLogo());
//                response.put("companyLogo", base64Logo);
//            } else {
//                response.put("companyLogo", null);
//            }
//
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            e.printStackTrace(); // <- Check this log
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
//        }
//        
//    }
    @GetMapping("/info")
    public ResponseEntity<CompanyMaster>  getCompanyLogo(HttpServletRequest request) {
    	
    	setDatabaseContextFromHeader(request);
    	String companyID=request.getHeader("X-Company-Id");
    	Long cid= Long.parseLong(companyID);
    	
    	  CompanyMaster company = companyMasterService.getCompanyById(cid);
          return company != null ? ResponseEntity.ok(company) : ResponseEntity.notFound().build();
////    	 UserCompany companyDetails = userCompanyService.getCompanyInfo();
//    	 UserCompanyInfoDTO companyDTO = userCompanyService.getCompanyInfoDTO();
//    	    return companyDTO != null ? ResponseEntity.ok(companyDTO) : ResponseEntity.notFound().build();
//    	 return companyDetails != null ? ResponseEntity.ok(companyDetails) : ResponseEntity.notFound().build();
    }
    	 
    	 
//    	try {
//    		Map<String, Object> response = new HashMap<>();
//    		UserCompany company = userCompanyRepository.findFirstByOrderByIdAsc(); // or findById if you use ID
//    		response.put("companyName", company.getCompanyName());
//    		if (company.getLogo() != null) {
//    			
//    			byte[] tempLogo=company.getLogo();
//    			System.out.println("tempppologo"+tempLogo);
//    			
//    			String base64Logo = Base64.getEncoder().encodeToString(company.getLogo());
//    			response.put("companyLogo", base64Logo);
//    		} else {
//    			response.put("companyLogo", null);
//    		}
//    		
//    		return ResponseEntity.ok(response);
//    	} catch (Exception e) {
//    		e.printStackTrace(); // <- Check this log
//    		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
//    	}
    	
//    }
    
    
   
}
