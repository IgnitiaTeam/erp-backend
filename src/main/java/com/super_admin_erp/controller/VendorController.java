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
import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.dto.ApiResponseDistributorRegister;
import com.super_admin_erp.dto.DistributorRegisterDto;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.repository.VendorRepository;
import com.super_admin_erp.service.DistributorRegisterService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/distributor_register")
@RequiredArgsConstructor
public class VendorController extends BaseController{
//
	private final DistributorRegisterService service;
//	
	@Autowired
	private VendorRepository distributorRegisterRepository;
//
	 @Autowired
	    private DataSourceConfig dataSourceConfig;
//
//    
    @PostMapping("/save")
    @Transactional
    public ResponseEntity<ApiResponseDistributorRegister> saveDistributor(@RequestBody Vendor distributor, HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
//    	distributorRegisterRepository.save(distributor);
     // delegate to service
        System.out.println("BCBCBCBCBCBCBCBCBCB cCOMING TILL HERE");
        service.saveDistributor(distributor);
        return ResponseEntity.ok(new ApiResponseDistributorRegister(true, "Distributor saved successfully"));
    }
    	
    @GetMapping("/view-all")
//    @Transactional
    public List<Vendor> viewAll(HttpServletRequest request) {
    	System.out.println("coming till here for all disti");
    	
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
    	System.out.println("coming till here from amc distri list");
        return service.getAllDistributors();
    }
//    
    
    // ✅ Fetch by ID
    @GetMapping("/{id}")
    public ResponseEntity<Vendor> getDistributorById(@PathVariable String id) {
    	Vendor distributor = service.getDistributorById(id);
        return ResponseEntity.ok(distributor);
    }
    
    // ✅ Update Distributor
//    @PutMapping("/{id}")
//    public ResponseEntity<DistributorRegister> updateDistributor(
//            @PathVariable Long id,
//            @RequestBody DistributorRegister updatedDistributor) {
//
//    	DistributorRegister distributor = service.updateDistributor(id, updatedDistributor);
//        return ResponseEntity.ok(distributor);
//    }
    
    
    
    // ✅ Update Distributor (including contacts)
    @PutMapping("/{id}")
    public Vendor updateDistributor(
            @PathVariable String id,
            @RequestBody Vendor distributorRegister) {
        return service.updateDistributor(id, distributorRegister);
    }
    
 // ✅ Delete OEM
    @DeleteMapping("/{id}")
    @Transactional
    public ResponseEntity<String> deleteVendor(
            @PathVariable String id,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        service.deleteVendor(id);
        return ResponseEntity.ok("Vendor deleted successfully with ID: " + id);
    }
}
