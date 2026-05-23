package com.super_admin_erp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.AdminDashboardStatsDTO;
import com.super_admin_erp.service.AdminDashboardService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/admin-dashboard")
//@CrossOrigin(origins = "http://localhost:4200")
//@CrossOrigin(origins = {"http://localhost:4200", "http://172.16.1.151:8080"})
public class AdminDashboardController extends BaseController {
	
	 @Autowired
	    private AdminDashboardService dashboardService;
	 
	 @Autowired
	    private DataSourceConfig dataSourceConfig;

	    @GetMapping("/stats")
	    public AdminDashboardStatsDTO getDashboardStats(HttpServletRequest request) {
	    	setDatabaseContextFromHeader(request);
	    	dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
	        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));
	        return dashboardService.getDashboardStats();
	    }

}
