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
import com.super_admin_erp.model.TaxMaster;
import com.super_admin_erp.repository.TaxMasterRepository;
import com.super_admin_erp.service.TaxMasterService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/tax-master")
public class TaxMasterController extends BaseController{
	@Autowired
    private DataSourceConfig dataSourceConfig;
	
@Autowired
private TaxMasterService taxMasterService;
	
	 @Autowired
	    private TaxMasterRepository repo;

	    @GetMapping
	    public List<TaxMaster> getAll(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        return repo.findAll();
	    }

	    @PostMapping
	    public TaxMaster add(@RequestBody TaxMaster tax,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        
	        
	        
	        System.out.println("Tax Active"+tax.getActive());
//	        tax.getId();
	        System.out.println("Tax Value"+tax.getTaxValue());
//	        return repo.save(tax);
	        // Delegate to service
	        return taxMasterService.saveTax(tax);
	    }

	    @PutMapping("/{id}")
	    public TaxMaster update(@PathVariable String id, @RequestBody TaxMaster tax,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        
	        tax.setTaxId(id);
	        return repo.save(tax);
	    }

	    @DeleteMapping("/{id}")
	    public void delete(@PathVariable String id,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        
	        repo.deleteById(id);
	    }

	    @GetMapping("/active")
	    public List<TaxMaster> getActiveTaxes(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        
	        return repo.findAll().stream().filter(TaxMaster::getActive).toList();
	    }
	
}
