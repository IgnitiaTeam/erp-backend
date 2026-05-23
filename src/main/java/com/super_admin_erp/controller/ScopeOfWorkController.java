package com.super_admin_erp.controller;

import com.super_admin_erp.dto.ScopeDetailsRequest;
import com.super_admin_erp.dto.ScopeMainDTO;
import com.super_admin_erp.dto.ScopeDetailsDTO;
import com.super_admin_erp.dto.PODropdownDTO;
import com.super_admin_erp.service.ScopeOfWorkService;
import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/scope-of-work")
@CrossOrigin(
    originPatterns = "*",
    allowCredentials = "true",
    allowedHeaders = "*",
    methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS}
)
public class ScopeOfWorkController {

    @Autowired
    private ScopeOfWorkService scopeOfWorkService;
    
    @Autowired
    private DataSourceConfig dataSourceConfig;

    // Helper method to set database context
    private void setDatabaseContext(HttpServletRequest request) {
        String dbName = request.getHeader("X-DB-Name");
        dataSourceConfig.registerNewDataSource(dbName);
        DatabaseContextHolder.setCurrentDb(dbName);
        System.out.println("Current DB set to: " + dbName);
    }

    // 1. Get all PO numbers for dropdown (project type, not completed)
    @GetMapping("/po-list")
    public ResponseEntity<List<PODropdownDTO>> getPOList(HttpServletRequest request) {
        setDatabaseContext(request);
        List<PODropdownDTO> poList = scopeOfWorkService.getAvailablePOs();
        return ResponseEntity.ok(poList);
    }

    // 2. Get all details for a specific PO (when user selects PO)
    @GetMapping("/po/{poNumber}")
    public ResponseEntity<ScopeMainDTO> getPOWithDetails(
            @PathVariable String poNumber,
            HttpServletRequest request) {
        setDatabaseContext(request);
        ScopeMainDTO scopeMain = scopeOfWorkService.getPOWithDetails(poNumber);
        return ResponseEntity.ok(scopeMain);
    }

    // 3. Save new detail entry (Add Row + Save)
    @PostMapping("/details")
    public ResponseEntity<ScopeDetailsDTO> saveDetail(
            @Valid @RequestBody ScopeDetailsRequest request,
            HttpServletRequest httpRequest) {
        setDatabaseContext(httpRequest);
        ScopeDetailsDTO savedDetail = scopeOfWorkService.saveDetail(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDetail);
    }

    // 4. Upload PDF file - FIXED TO RETURN JSON
    @PostMapping("/upload-pdf")
    public ResponseEntity<Map<String, String>> uploadPDF(
            @RequestParam("file") MultipartFile file,
            @RequestParam("poNumber") String poNumber,
            HttpServletRequest request) {
        setDatabaseContext(request);
        String filePath = scopeOfWorkService.uploadPDF(file, poNumber);
        
        // Return JSON response instead of plain string
        Map<String, String> response = new HashMap<>();
        response.put("filePath", filePath);
        response.put("message", "PDF uploaded successfully");
        
        return ResponseEntity.ok(response);
    }

    // 5. Update existing detail entry (Edit functionality)
    @PutMapping("/details/{id}")
    public ResponseEntity<ScopeDetailsDTO> updateDetail(
            @PathVariable Long id,
            @Valid @RequestBody ScopeDetailsRequest request,
            HttpServletRequest httpRequest) {
        setDatabaseContext(httpRequest);
        ScopeDetailsDTO updatedDetail = scopeOfWorkService.updateDetail(id, request);
        return ResponseEntity.ok(updatedDetail);
    }

    // 6. Delete detail entry
    @DeleteMapping("/details/{id}")
    public ResponseEntity<Map<String, String>> deleteDetail(
            @PathVariable Long id,
            HttpServletRequest request) {
        setDatabaseContext(request);
        scopeOfWorkService.deleteDetail(id);
        
        Map<String, String> response = new HashMap<>();
        response.put("message", "Detail deleted successfully");
        
        return ResponseEntity.ok(response);
    }

    // 7. Get all saved PO records (List View)
    @GetMapping("/all-records")
    public ResponseEntity<List<ScopeMainDTO>> getAllSavedPOs(HttpServletRequest request) {
        setDatabaseContext(request);
        List<ScopeMainDTO> allRecords = scopeOfWorkService.getAllSavedPOs();
        return ResponseEntity.ok(allRecords);
    }

    // 8. Download PDF file
    @GetMapping("/download-pdf/{id}")
    public ResponseEntity<byte[]> downloadPDF(
            @PathVariable Long id,
            HttpServletRequest request) {
        setDatabaseContext(request);
        byte[] pdfData = scopeOfWorkService.downloadPDF(id);
        return ResponseEntity.ok()
                .header("Content-Type", "application/pdf")
                .header("Content-Disposition", "attachment; filename=document.pdf")
                .body(pdfData);
    }
}
//
//package com.super_admin_erp.controller;
//
//import com.super_admin_erp.dto.ScopeDetailsRequest;
//import com.super_admin_erp.dto.ScopeMainDTO;
//import com.super_admin_erp.dto.ScopeDetailsDTO;
//import com.super_admin_erp.dto.PODropdownDTO;
//import com.super_admin_erp.service.ScopeOfWorkService;
//import com.super_admin_erp.config.DataSourceConfig;
//import com.super_admin_erp.config.DatabaseContextHolder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import org.springframework.web.multipart.MultipartFile;
//
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.validation.Valid;
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/scope-of-work")
//@CrossOrigin(
//    originPatterns = "*",
//    allowCredentials = "true",
//    allowedHeaders = "*",
//    methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE, RequestMethod.OPTIONS}
//)
//public class ScopeOfWorkController {
//
//    @Autowired
//    private ScopeOfWorkService scopeOfWorkService;
//    
//    @Autowired
//    private DataSourceConfig dataSourceConfig;
//
//    // Helper method to set database context
//    private void setDatabaseContext(HttpServletRequest request) {
//        String dbName = request.getHeader("X-DB-Name");
//        dataSourceConfig.registerNewDataSource(dbName);
//        DatabaseContextHolder.setCurrentDb(dbName);
//        System.out.println("Current DB set to: " + dbName);
//    }
//
//    // 1. Get all PO numbers for dropdown (project type, not completed)
//    @GetMapping("/po-list")
//    public ResponseEntity<List<PODropdownDTO>> getPOList(HttpServletRequest request) {
//        setDatabaseContext(request);
//        List<PODropdownDTO> poList = scopeOfWorkService.getAvailablePOs();
//        return ResponseEntity.ok(poList);
//    }
//
//    // 2. Get all details for a specific PO (when user selects PO)
//    @GetMapping("/po/{poNumber}")
//    public ResponseEntity<ScopeMainDTO> getPOWithDetails(
//            @PathVariable String poNumber,
//            HttpServletRequest request) {
//        setDatabaseContext(request);
//        ScopeMainDTO scopeMain = scopeOfWorkService.getPOWithDetails(poNumber);
//        return ResponseEntity.ok(scopeMain);
//    }
//
//    // 3. Save new detail entry (Add Row + Save)
//    @PostMapping("/details")
//    public ResponseEntity<ScopeDetailsDTO> saveDetail(
//            @Valid @RequestBody ScopeDetailsRequest request,
//            HttpServletRequest httpRequest) {
//        setDatabaseContext(httpRequest);
//        ScopeDetailsDTO savedDetail = scopeOfWorkService.saveDetail(request);
//        return ResponseEntity.status(HttpStatus.CREATED).body(savedDetail);
//    }
//
//    // 4. Upload PDF file
//    @PostMapping("/upload-pdf")
//    public ResponseEntity<String> uploadPDF(
//            @RequestParam("file") MultipartFile file,
//            @RequestParam("poNumber") String poNumber,
//            HttpServletRequest request) {
//        setDatabaseContext(request);
//        String filePath = scopeOfWorkService.uploadPDF(file, poNumber);
//        return ResponseEntity.ok(filePath);
//    }
//
//    // 5. Update existing detail entry (Edit functionality)
//    @PutMapping("/details/{id}")
//    public ResponseEntity<ScopeDetailsDTO> updateDetail(
//            @PathVariable Long id,
//            @Valid @RequestBody ScopeDetailsRequest request,
//            HttpServletRequest httpRequest) {
//        setDatabaseContext(httpRequest);
//        ScopeDetailsDTO updatedDetail = scopeOfWorkService.updateDetail(id, request);
//        return ResponseEntity.ok(updatedDetail);
//    }
//
//    // 6. Delete detail entry
//    @DeleteMapping("/details/{id}")
//    public ResponseEntity<String> deleteDetail(
//            @PathVariable Long id,
//            HttpServletRequest request) {
//        setDatabaseContext(request);
//        scopeOfWorkService.deleteDetail(id);
//        return ResponseEntity.ok("Detail deleted successfully");
//    }
//
//    // 7. Get all saved PO records (List View)
//    @GetMapping("/all-records")
//    public ResponseEntity<List<ScopeMainDTO>> getAllSavedPOs(HttpServletRequest request) {
//        setDatabaseContext(request);
//        List<ScopeMainDTO> allRecords = scopeOfWorkService.getAllSavedPOs();
//        return ResponseEntity.ok(allRecords);
//    }
//
//    // 8. Download PDF file
//    @GetMapping("/download-pdf/{id}")
//    public ResponseEntity<byte[]> downloadPDF(
//            @PathVariable Long id,
//            HttpServletRequest request) {
//        setDatabaseContext(request);
//        byte[] pdfData = scopeOfWorkService.downloadPDF(id);
//        return ResponseEntity.ok()
//                .header("Content-Type", "application/pdf")
//                .header("Content-Disposition", "attachment; filename=document.pdf")
//                .body(pdfData);
//    }
//}
////
////import jakarta.validation.Valid;
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/scope-of-work")
////@CrossOrigin(origins = "*")
////public class ScopeOfWorkController {
////
////    @Autowired
////    private ScopeOfWorkService scopeOfWorkService;
////
////    // 1. Get all PO numbers for dropdown (project type, not completed)
////    @GetMapping("/po-list")
////    public ResponseEntity<List<PODropdownDTO>> getPOList() {
////        List<PODropdownDTO> poList = scopeOfWorkService.getAvailablePOs();
////        return ResponseEntity.ok(poList);
////    }
////
////    // 2. Get all details for a specific PO (when user selects PO)
////    @GetMapping("/po/{poNumber}")
////    public ResponseEntity<ScopeMainDTO> getPOWithDetails(@PathVariable String poNumber) {
////        ScopeMainDTO scopeMain = scopeOfWorkService.getPOWithDetails(poNumber);
////        return ResponseEntity.ok(scopeMain);
////    }
////
////    // 3. Save new detail entry (Add Row + Save)
////    @PostMapping("/details")
////    public ResponseEntity<ScopeDetailsDTO> saveDetail(
////            @Valid @RequestBody ScopeDetailsRequest request) {
////        ScopeDetailsDTO savedDetail = scopeOfWorkService.saveDetail(request);
////        return ResponseEntity.status(HttpStatus.CREATED).body(savedDetail);
////    }
////
////    // 4. Upload PDF file
////    @PostMapping("/upload-pdf")
////    public ResponseEntity<String> uploadPDF(
////            @RequestParam("file") MultipartFile file,
////            @RequestParam("poNumber") String poNumber) {
////        String filePath = scopeOfWorkService.uploadPDF(file, poNumber);
////        return ResponseEntity.ok(filePath);
////    }
////
////    // 5. Update existing detail entry (Edit functionality)
////    @PutMapping("/details/{id}")
////    public ResponseEntity<ScopeDetailsDTO> updateDetail(
////            @PathVariable Long id,
////            @Valid @RequestBody ScopeDetailsRequest request) {
////        ScopeDetailsDTO updatedDetail = scopeOfWorkService.updateDetail(id, request);
////        return ResponseEntity.ok(updatedDetail);
////    }
////
////    // 6. Delete detail entry
////    @DeleteMapping("/details/{id}")
////    public ResponseEntity<String> deleteDetail(@PathVariable Long id) {
////        scopeOfWorkService.deleteDetail(id);
////        return ResponseEntity.ok("Detail deleted successfully");
////    }
////
////    // 7. Get all saved PO records (List View)
////    @GetMapping("/all-records")
////    public ResponseEntity<List<ScopeMainDTO>> getAllSavedPOs() {
////        List<ScopeMainDTO> allRecords = scopeOfWorkService.getAllSavedPOs();
////        return ResponseEntity.ok(allRecords);
////    }
////
////    // 8. Download PDF file
////    @GetMapping("/download-pdf/{id}")
////    public ResponseEntity<byte[]> downloadPDF(@PathVariable Long id) {
////        byte[] pdfData = scopeOfWorkService.downloadPDF(id);
////        return ResponseEntity.ok()
////                .header("Content-Type", "application/pdf")
////                .header("Content-Disposition", "attachment; filename=document.pdf")
////                .body(pdfData);
////    }
////}
