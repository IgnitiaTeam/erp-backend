package com.super_admin_erp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.GeneratePoViewDto;
import com.super_admin_erp.dto.PoAnalysisUpdatingDTO;
import com.super_admin_erp.dto.PurchaseOrderAllDto;
import com.super_admin_erp.model.VendorPoInvoice;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.service.AllDetailService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/all-detail")
public class AllDetailController extends BaseController {

    @Autowired
    private DataSourceConfig dataSourceConfig;

    @Autowired
    private AllDetailService allDetailService;

    @Autowired
    private PurchaseOrderRepository poRepository;


    // =====================================
    // 1️⃣ FETCH PO NUMBERS (MULTI-TENANT)
    // =====================================
    @GetMapping("/po-numbers")
    public ResponseEntity<List<String>> getPoNumbers(HttpServletRequest request) {

        // ✅ MULTI TENANT SETUP (same as your other controllers)
        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        System.out.println("Current DB set to: " + request.getHeader("X-DB-Name"));

        List<String> poNumbers = allDetailService.getPoNumbers();

        return ResponseEntity.ok(poNumbers);
    }


    // =====================================
    // 2️⃣ FETCH PO TYPE + MOVE TO
    // =====================================
    @GetMapping("/details")
    public ResponseEntity<Map<String, Object>> getPoDetails(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        System.out.println("PO RECEIVED: " + poNumber);

        Map<String, Object> response = allDetailService.getPoDetails(poNumber);

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/full-details")
    public ResponseEntity<PurchaseOrderAllDto> getFullDetails(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        PurchaseOrderAllDto dto = allDetailService.getFullPoDetails(poNumber);

        return ResponseEntity.ok(dto);
    }
    
//    [[[[[[[[[[[[[[[[[[[[[[Analysis Detail]]]]]]]]]]]]]]]]]]]]]]
    
    @GetMapping("/analysis-details")
    public ResponseEntity<PoAnalysisUpdatingDTO> getAnalysisDetails(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        PoAnalysisUpdatingDTO dto = allDetailService.getAnalysisDetails(poNumber);

        return ResponseEntity.ok(dto);
    }

//    [[[[[[[[[[[[[[[[[generate po details]]]]]]]]]]]]]]]]]
    
    @GetMapping("/generated-po-summary")
public ResponseEntity<List<GeneratePoViewDto>> getGeneratedPoSummary(
        @RequestParam String poNumber,
        HttpServletRequest request) {

    setDatabaseContextFromHeader(request);
    dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
    DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

    return ResponseEntity.ok(
        allDetailService.getGeneratedPoSummary(poNumber)
    );
}
    
    @GetMapping("/generated-po-details")
    public ResponseEntity<GeneratePoViewDto> getGeneratedPoDetails(
            @RequestParam String vendorPoNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        GeneratePoViewDto dto =
                allDetailService.getGeneratedPoDetails(vendorPoNumber);

        return ResponseEntity.ok(dto);
    }
    
//    [[[[[[[[[[[[[[[[[[Invoice Receiving]]]]]]]]]]]]]]]]]]
    
    @GetMapping("/vendor-invoice")
    public ResponseEntity<List<Map<String, Object>>> getVendorInvoices(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        return ResponseEntity.ok(
                allDetailService.getVendorInvoices(poNumber)
        );
    }
    
//    [[[[[[[[[[[[[[[[[[[[[Inspection Details]]]]]]]]]]]]]]]]]]]]]
    
    @GetMapping("/inspection")
    public ResponseEntity<List<Map<String,Object>>> getInspectionDetails(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        return ResponseEntity.ok(
                allDetailService.getInspectionDetails(poNumber)
        );
    }
    
//    [[[[[[[[[[[[[[Delivery challan Details]]]]]]]]]]]]]]
    
    @GetMapping("/delivery-challan")
    public ResponseEntity<List<Map<String,Object>>> getDeliveryChallans(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        return ResponseEntity.ok(
                allDetailService.getDeliveryChallans(poNumber)
        );
    }
    
//    [[[[[[[[[[[[[[[[[[[[Installation Details]]]]]]]]]]]]]]]]]]]]

    @GetMapping("/installation")
    public ResponseEntity<Map<String,Object>> getInstallationDetails(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        return ResponseEntity.ok(
                allDetailService.getInstallationDetails(poNumber)
        );
    }
    
//    [[[[[[[[[[[[billing Details]]]]]]]]]]]]
    
    @GetMapping("/billing")
    public ResponseEntity<List<Map<String,Object>>> getBillingDetails(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        return ResponseEntity.ok(
                allDetailService.getBillingDetails(poNumber)
        );
    }
    
//    [[[[[[[[[[[[payment Details]]]]]]]]]]]]
    
    @GetMapping("/payments")
    public ResponseEntity<List<Map<String,Object>>> getPaymentDetails(
            @RequestParam String poNumber,
            HttpServletRequest request) {

        setDatabaseContextFromHeader(request);
        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));

        return ResponseEntity.ok(
                allDetailService.getPaymentDetails(poNumber)
        );
    }

}