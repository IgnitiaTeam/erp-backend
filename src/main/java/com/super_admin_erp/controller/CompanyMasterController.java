package com.super_admin_erp.controller;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.hibernate.bytecode.internal.bytebuddy.PrivateAccessorException;
import org.modelmapper.internal.bytebuddy.dynamic.scaffold.MethodRegistry.Handler.ForAbstractMethod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.adobe.internal.xmp.impl.Base64;
import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.CompanyDbResponse;
import com.super_admin_erp.model.CompanyMaster;

import com.super_admin_erp.model.UserCompany;
import com.super_admin_erp.payLoad.ApiResponse;
import com.super_admin_erp.repository.CompanyMasterRepository;
import com.super_admin_erp.repository.UserCompanyRepository;
import com.super_admin_erp.service.CompanyManagementService;
import com.super_admin_erp.service.CompanyMasterService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/admin")
//@CrossOrigin(origins = "http://localhost:4200")
//@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
public class CompanyMasterController extends BaseController{

//	@Autowired
//	private DataSourceConfig dataSourceConfig;
	
	@Autowired
	private CompanyMasterService companyMasterService;
	
	@Autowired
	private CompanyMasterRepository companyMasterRepo;
	
	@Autowired
    private CompanyManagementService companyManagementService;
	
	
//	 @Autowired
//	    private UserCompanyRepository userCompanyRepository;
	
	@PostMapping("/create-company")
	public ResponseEntity<String> createCompany( 
			@RequestParam("companyName") String companyName,
			@RequestParam("registeredOfficeAdd1") String registeredOfficeAdd1,
	        @RequestParam("registeredOfficeAdd2") String registeredOfficeAdd2,
	        @RequestParam("registeredOfficeCountryCode") String registeredOfficeCountryCode,
	        @RequestParam("registeredOfficeCountryName") String registeredOfficeCountryName,
	        @RequestParam("registeredOfficeState") String registeredOfficeState,
	        @RequestParam("registeredOfficeDistrict") String registeredOfficeDistrict,
	        @RequestParam("registeredOfficePincode") String registeredOfficePincode,
	        @RequestParam("registeredOfficePhone") String registeredOfficePhone,
	        
	        
	        @RequestParam("corporateOfficeAdd1") String corporateOfficeAdd1,
	        @RequestParam("corporateOfficeAdd2") String corporateOfficeAdd2,
	        @RequestParam("corporateOfficeCountryCode") String corporateOfficeCountryCode,
	        @RequestParam("corporateOfficeCountryName") String corporateOfficeCountryName,
	        @RequestParam("corporateOfficeState") String corporateOfficeState,
	        @RequestParam("corporateOfficeDistrict") String corporateOfficeDistrict,
	        @RequestParam("corporateOfficePincode") String corporateOfficePincode,
	        @RequestParam("corporateOfficePhone") String corporateOfficePhone,
	      
	      
	        @RequestParam("gstin") String gstin,
	        @RequestParam("email") String email,
	        @RequestParam("panNumber") String panNumber,
	        @RequestParam("gemId") String gemId,
	        @RequestParam("etenderId") String etenderId,
	        
	        @RequestPart(value = "logo", required = false) MultipartFile logo
			)
			{
	    try {
	        CompanyMaster company = new CompanyMaster();
	        company.setCompanyName(companyName);
	        
	        company.setRegisteredOfficeAdd1(registeredOfficeAdd1);
	        company.setRegisteredOfficeAdd2(registeredOfficeAdd2);
	        company.setRegisteredOfficeCountryCode(registeredOfficeCountryCode);
	        company.setRegisteredOfficeCountryName(corporateOfficeCountryName);
	        company.setRegisteredOfficeState(registeredOfficeState);
	        company.setRegisteredOfficeDistrict(registeredOfficeDistrict);
	        company.setRegisteredOfficePincode(registeredOfficePincode);
	        company.setRegisteredOfficePhone(registeredOfficePhone);

	        company.setCorporateOfficeAdd1(corporateOfficeAdd1);
	        company.setCorporateOfficeAdd2(corporateOfficeAdd2);
	        company.setCorporateOfficeCountryCode(corporateOfficeCountryCode);
	        company.setCorporateOfficeCountryName(corporateOfficeCountryName);
	        company.setCorporateOfficeState(corporateOfficeState);
	        company.setCorporateOfficeDistrict(corporateOfficeDistrict);
	        company.setCorporateOfficePincode(corporateOfficePincode);
	        company.setCorporateOfficePhone(corporateOfficePhone);
	        company.setGstin(gstin);
	        company.setEmail(email);
	        company.setPanNumber(panNumber);
	        company.setGemId(gemId);
	        company.setETenderId(etenderId);
	        if (logo != null) {
	            System.out.println("Logo received: " + logo.getOriginalFilename() + ", Size: " + logo.getSize());
	        }
	        if (logo != null && !logo.isEmpty()) {
//	            company.setLogo(logo.getBytes());
	            try {
	                company.setLogo(logo.getBytes());
	            } catch (IOException e) {
	                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error reading logo file");
	            }
	        }
	        
	        company.setActive(true);

	        company.setDbName("comp"+company.getId());
	         
	        companyMasterService.createCompany(company);
	        
	     //  Now update dbName with ID
	        company.setDbName("comp" + company.getId());

	        //  Save again
	        companyMasterRepo.save(company);
	        
	        
	     // Assuming company object contains the companyId and companyName
	        Long compId = company.getId();
	        String compName = company.getCompanyName();
 
	        
	        byte[] logoBytes = logo.getBytes();
	        
//	        storing directly now 
	        
	        
	        
//	        storing direclty now ends here
	        
	        
	        
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        System.out.println("coming till here jajsdjasdhljahgfjladglad");
	        
	        companyManagementService.createCompanyDatabase(compId, compName,logoBytes,
	        	 registeredOfficeAdd1,
	     	        registeredOfficeAdd2,
	     	       registeredOfficeCountryCode,
	     	       registeredOfficeCountryName,
	     	       registeredOfficeState,
	     	         registeredOfficeDistrict,
	     	       registeredOfficePincode,
	     	        registeredOfficePhone,
	     	        
	     	        
	     	       corporateOfficeAdd1,
	     	        corporateOfficeAdd2,
	     	        corporateOfficeCountryCode,
	     	         corporateOfficeCountryName,
	     	         corporateOfficeState,
	     	        corporateOfficeDistrict,
	     	         corporateOfficePincode,
	     	        corporateOfficePhone,
	     	      
	     	      
	     	       gstin,
	     	       email,
	     	         panNumber,
	     	         gemId,
	     	         etenderId
	        		
	        		);
	        return ResponseEntity.ok( "Company and database created successfully!");
	        
	        
	        
	    } catch (Exception e) {
	    	return ResponseEntity.badRequest().body(e.getMessage()); 
//	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to save company.");
	    }    }

	
	@GetMapping("/all-companies")
	public ResponseEntity<List<CompanyMaster>> getAllCompanies() {
	    List<CompanyMaster> companies = companyMasterRepo.findAll();
	    return ResponseEntity.ok(companies);
	}
	
	
	
//	new activate and deactivate company
	@PutMapping("/company/activate/{companyId}")
	public ResponseEntity<?> activateCompany(@PathVariable Long companyId) {
		
//		System.out.println("coming here sasdas");
//		companyMasterService.activateCompany(companyId);
//	    return ResponseEntity.ok("Company activated successfully");
	    
	    
	    try {
	    	companyMasterService.activateCompany(companyId);
	        Map<String, Object> response = new HashMap<>();
	        response.put("message", "Company deactivated successfully");
	        return ResponseEntity.ok(response); // ✅ return proper JSON
	    } catch (Exception e) {
	        e.printStackTrace();
	        Map<String, Object> error = new HashMap<>();
	        error.put("error", e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	    }
	}

	@PutMapping("/company/deactivate/{companyId}")
	public ResponseEntity<?> deactivateCompany(@PathVariable Long companyId) {
//		System.out.println("coming here asda");
//		companyMasterService.deactivateCompany(companyId);
//	    return ResponseEntity.ok("Company deactivated successfully");
//	    
	    try {
	        companyMasterService.deactivateCompany(companyId);
	        Map<String, Object> response = new HashMap<>();
	        response.put("message", "Company deactivated successfully");
	        return ResponseEntity.ok(response); // ✅ return proper JSON
	    } catch (Exception e) {
	        e.printStackTrace();
	        Map<String, Object> error = new HashMap<>();
	        error.put("error", e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	    }
	    
	    
	}
	
    @GetMapping("/company/{companyId}")
    public ResponseEntity<CompanyMaster> viewCompany(@PathVariable Long companyId) {
        CompanyMaster company = companyMasterService.getCompanyById(companyId);
        return company != null ? ResponseEntity.ok(company) : ResponseEntity.notFound().build();
    }
	
    
//    @PostMapping("/select-db")
//    public CompanyDbResponse selectDatabase(@RequestParam String companyName, @RequestParam String adminName) {
//        return companyMasterService.selectCompanyDatabase(companyName, adminName);
//    }
//	
    
}
