package com.super_admin_erp.controller;

import java.time.LocalDate;
import java.util.Map;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.service.InstallationReportService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/installation-report")
@RequiredArgsConstructor
public class InstallationReportController
        extends BaseController {


    private final InstallationReportService installationReportService;


    // =========================================================
    // INSTALLATION REPORT
    // =========================================================

    @GetMapping
	public ResponseEntity<?> getInstallationReports(
	        HttpServletRequest request,
	
	        @RequestParam(required = false)
	        String serialNumber,
	
	        @RequestParam(required = false)
	        String poNumber,
	
	        @RequestParam(required = false)
	        String customerName,
	
	        @RequestParam(required = false)
	        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	        LocalDate fromDate,
	
	        @RequestParam(required = false)
	        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	        LocalDate toDate) {
	
	    try {
	
	        setDatabaseContextFromHeader(request);
	
	        return ResponseEntity.ok(
	            installationReportService.getInstallationReports(
	                serialNumber,
	                poNumber,
	                customerName,
	                fromDate,
	                toDate
	            )
	        );
	
	    } catch (Exception e) {
	
	        e.printStackTrace();
	
	        return ResponseEntity.internalServerError().body(
	            Map.of(
	                "status", "error",
	                "message",
	                "Error fetching installation reports: "
	                    + e.getMessage()
	            )
	        );
	
	    } finally {
	
	        clearDatabaseContext();
	
	    }
	}
}