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
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.service.CustomerMasterService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/customers")
public class CustomerMasterController extends BaseController{

	 @Autowired
	    private DataSourceConfig dataSourceConfig;

    @Autowired
    private CustomerMasterService service;

    // Create or Update Customer
    @PostMapping
    public ResponseEntity<CustomerMaster> saveCustomer(@RequestBody CustomerMaster customer, HttpServletRequest request) {
        
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
        return ResponseEntity.ok(service.saveCustomer(customer));
    }

    @PutMapping
    public ResponseEntity<CustomerMaster> updateCustomer(@RequestBody CustomerMaster customer, HttpServletRequest request) {
        
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
        return ResponseEntity.ok(service.updateCustomer(customer));
    }

//    @PutMapping
//    public ResponseEntity<CustomerMaster> updateCustomer(@RequestBody CustomerMaster customer, HttpServletRequest request) {
//        
//    	setDatabaseContextFromHeader(request);
//    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
//        return ResponseEntity.ok(service.updateCustomer(customer));
//    }
    
    // Get All Customers
    @GetMapping
    public ResponseEntity<List<CustomerMaster>> getAllCustomers( HttpServletRequest request) {
    	
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
        System.out.println("Shubham getting here for all customers ");
     
    	return ResponseEntity.ok(service.getAllCustomers());
    }

    // Get Customer By ID
    @GetMapping("/{id}")
    public ResponseEntity<CustomerMaster> getCustomerById(@PathVariable String id, HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
        
    	return service.getCustomerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Delete Customer
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable String id, HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
        service.deleteCustomer(id);
        return ResponseEntity.ok("Customer deleted successfully with ID: " + id);
    }
}