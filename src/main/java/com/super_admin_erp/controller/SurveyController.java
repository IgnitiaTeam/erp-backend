//package com.super_admin_erp.controller;
//
//import com.super_admin_erp.config.DataSourceConfig;
//import com.super_admin_erp.config.DatabaseContextHolder;
//import com.super_admin_erp.dto.SurveyDTO;
//import com.super_admin_erp.service.*;
//
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api/survey")
//public class SurveyController {
//
//    @Autowired
//    private DataSourceConfig dataSourceConfig;
//
//    @Autowired
//    private SurveyService surveyService;
//
//    @PostMapping("/save")
//    public ResponseEntity<String> saveSurvey(@RequestBody SurveyDTO surveyDTO, HttpServletRequest request) {
//        try {
//            setTenantDb(request);
//            surveyService.saveSurvey(surveyDTO);
//            return ResponseEntity.ok("Survey saved successfully.");
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500).body("Error saving survey: " + e.getMessage());
//        }
//    }
//
//    private void setTenantDb(HttpServletRequest request) {
//        String dbName = request.getHeader("X-DB-Name");
//        if (dbName != null && !dbName.trim().isEmpty()) {
//            dataSourceConfig.registerNewDataSource(dbName);
//            DatabaseContextHolder.setCurrentDb(dbName);
//        } else {
//            throw new RuntimeException("Missing required header: X-DB-Name");
//        }
//    }
//}
