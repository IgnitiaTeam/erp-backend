package com.super_admin_erp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.ApiResponseDistributorRegister;
import com.super_admin_erp.dto.OemRegisterDto;
import com.super_admin_erp.dto.OemRegisterResponseDto;
import com.super_admin_erp.model.Oem;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.service.OemRegisterService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

@RestController
@RequestMapping("/api/oem_register")
public class OemController extends BaseController {
	 @Autowired
	    private DataSourceConfig dataSourceConfig;
	
	 private final OemRegisterService service;

	    public OemController(OemRegisterService service) {
	        this.service = service;
	    }

//	    @PostMapping("/register")
//	    public OemRegister registerOEM(@RequestBody OemRegisterDto dto) {
//	        return service.saveOEM(dto);
//	    }
//	    @PostMapping("/register")
//	    public OemRegisterResponseDto registerOEM(@RequestBody OemRegisterDto dto,HttpServletRequest request) {
//	    	
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
//	        return service.saveOEM(dto);
//	    }
	    
	    @PostMapping("/register")
//	    public OemRegisterResponseDto registerOEM(@RequestBody Oem oem,HttpServletRequest request) {
	    public ResponseEntity<ApiResponseDistributorRegister> saveDistributor(@RequestBody Oem oem,HttpServletRequest request) {  	
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
	         service.saveOEM(oem);
	         return ResponseEntity.ok(new ApiResponseDistributorRegister(true, "OEM saved successfully"));
//			return null;
	    }
	    
	    
	 
	    
	    

	    @GetMapping("/all")
	    @Transactional
	    public List<Oem> getAllOEMs(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        return service.getAllOEMs();
	    }
	    @GetMapping("/view-all")
	    @Transactional
	    public List<OemRegisterResponseDto> viewAllOEMs(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        return service.getAllOEMsWithContacts();
	    }
	    
	    
	    // ✅ Fetch by ID
	    @GetMapping("/{id}")
	    @Transactional
//	    public OemRegisterResponseDto getOEMById(@PathVariable Long id, HttpServletRequest request) {
	    	public Oem getOEMById(@PathVariable String id, HttpServletRequest request) {
	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        return service.getOEMById(id);
	    }

	    // ✅ Update OEM
	    @PutMapping("/{id}")
	    @Transactional
	    public Oem updateOEM(
	            @PathVariable String id,
	            @RequestBody Oem dto,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        return service.updateOEM(id, dto);
	    }
	    
	 // ✅ Delete OEM
	    @DeleteMapping("/{id}")
	    @Transactional
	    public ResponseEntity<String> deleteOEM(
	            @PathVariable String id,
	            HttpServletRequest request) {

	        setDatabaseContextFromHeader(request);
	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

	        service.deleteOEM(id);
	        return ResponseEntity.ok("OEM deleted successfully with ID: " + id);
	    }
}
