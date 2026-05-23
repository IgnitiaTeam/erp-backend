package com.super_admin_erp.controller;

//import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.GeneratePoRequestDto;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.VendorPoInvoice;
import com.super_admin_erp.repository.VendorPoInvoiceRepository;
import com.super_admin_erp.service.GeneratePoService;
import com.super_admin_erp.service.VendorPoInvoiceService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/poc")
public class PocController  extends BaseController{
	
//	  
		@Autowired
		    private GeneratePoService generatePoService;
		@Autowired
	    private DataSourceConfig dataSourceConfig;
		@Autowired
		 private  VendorPoInvoiceService vendorPoInvoiceService;
		
		 @PostMapping("/save-edd")
		    public ResponseEntity<?> updateEDD(@RequestBody Map<String, Object> requestData ,HttpServletRequest requesthttp) {
		    	setDatabaseContextFromHeader(requesthttp);
		    	dataSourceConfig.registerNewDataSource(requesthttp.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(requesthttp.getHeader("X-DB-Name"));
		        System.out.println("Current DB set to: " + requesthttp.getHeader("X-DB-Name"));
		    	GeneratePo updated = generatePoService.saveupdateEdd(requestData);
//		      
		        return ResponseEntity.ok(Map.of("message", "Edd dates saved succes.."));
		        
		    }
	 
		 @PostMapping(value = "/save-issued-po-challan", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
		    public ResponseEntity<?> saveIssuedPoChallan(@RequestPart("data") String jsonData,
		                                                 @RequestPart(name = "invoiceFile", required = false) MultipartFile invoiceFile,
		                                                 @RequestPart(name = "billFile", required = false) MultipartFile billFile,
		                                                 HttpServletRequest request) {
			
			    System.out.println("JSON payload : " + jsonData);
		        setDatabaseContextFromHeader(request);
		        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
		        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

		        try {
		            VendorPoInvoice saved = vendorPoInvoiceService.saveIssuedPoChallan(jsonData, invoiceFile, billFile);
//		          
		            return ResponseEntity.ok(Map.of("id", saved.getInvoiceId(), "message", "Saved successfully"));
//		            
		        } catch (Exception ex) {
		            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
		                    .body(Map.of("error", ex.getMessage()));
		        }
//		        return ResponseEntity.ok(Map.of("id", "s", "message", "Saved successfully"));
		    }
//		 
//		 
//		 
//		 @Autowired
//		 private IssuedPoChallanRepository challanRepo;
//
//		    @GetMapping("/all")
//		    public List<IssuedPoChallan> getAllChallans() {
//		    	
//		    	System.out.println("hitting backednd");
//		    	System.out.println("hitting backednd");
//		    	System.out.println("hitting backednd");
//		    	System.out.println("hitting backednd");
//		    	System.out.println("hitting backednd");
//		    	System.out.println("hitting backednd");
//		    	System.out.println("hitting backednd");
//		        return challanRepo.findAll();
//		    }
//
//		    @GetMapping("/{id}")
//		    public ResponseEntity<IssuedPoChallan> getById(@PathVariable Long id) {
//		        return challanRepo.findById(id)
//		                .map(ResponseEntity::ok)
//		                .orElse(ResponseEntity.notFound().build());
//		    }
}
