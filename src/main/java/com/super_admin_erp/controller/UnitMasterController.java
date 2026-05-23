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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.model.UnitMaster;

import com.super_admin_erp.repository.UnitMasterRepository;

import com.super_admin_erp.service.UnitMasterService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/unit-master")
public class UnitMasterController extends BaseController{
	@Autowired
    private DataSourceConfig dataSourceConfig;
	
@Autowired
private UnitMasterService unitMasterService;
	
	 @Autowired
	    private UnitMasterRepository unitMasterRepository;

	    @GetMapping
	    public List<UnitMaster> getAll(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        return unitMasterRepository.findAll();
	    }

	    @PostMapping("/save/{unitValue}")
//	    public UnitMaster add(@RequestBody UnitMaster unit,HttpServletRequest request) {
	    	public UnitMaster add(@PathVariable String unitValue,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	
	        System.out.println("unitValue"+unitValue);
	        return unitMasterService.saveUnit(unitValue);
	    }

//	    @PutMapping("/{id}")
//	    public TaxMaster update(@PathVariable String id, @RequestBody TaxMaster tax,HttpServletRequest request) {
//	    	setDatabaseContextFromHeader(request);
//	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        
//	        tax.setTaxId(id);
//	        return unitMasterRepository.save(tax);
//	    }

	    @DeleteMapping("/{id}")
	    public void delete(@PathVariable String id,HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        
	        unitMasterRepository.deleteById(id);
	    }

	   
	
}
