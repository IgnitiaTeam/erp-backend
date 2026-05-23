package com.super_admin_erp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import com.super_admin_erp.model.FinancialYear;
import com.super_admin_erp.repository.FinancialYearRepository;
import com.super_admin_erp.service.FinancialYearService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/financial-year")
public class FinancialYearController extends BaseController{

	

	 @Autowired
	    private DataSourceConfig dataSourceConfig;
	 
	 @Autowired
    private  FinancialYearService financialYearService;
    
	 @Autowired
	 private FinancialYearRepository financialYearRepository;
   

    public FinancialYearController(FinancialYearService service) {
        this.financialYearService = service;
    }

    @PostMapping
    public FinancialYear addYear(@RequestBody FinancialYear fy,HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
        return financialYearService.save(fy);
    }

    @GetMapping
    public List<FinancialYear> getAllYears(HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name")); 
        return financialYearService.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id,HttpServletRequest request) {
    	setDatabaseContextFromHeader(request);
    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
        
        financialYearRepository.deleteById(id);
    }
}