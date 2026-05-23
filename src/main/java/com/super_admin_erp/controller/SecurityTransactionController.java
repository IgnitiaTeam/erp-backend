package com.super_admin_erp.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.dto.ApiResponse;
import com.super_admin_erp.dto.EmdConversionPayload; // <--- NEW DTO IMPORT
import com.super_admin_erp.dto.SecurityTransactionDTO; // Unified DTO
import com.super_admin_erp.dto.SecurityTransactionReturnDTO;
import com.super_admin_erp.exceptions.DuplicateFieldException;
import com.super_admin_erp.service.SecurityTransactionService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/deposits")
// NOTE: Assuming BaseController provides the setDatabaseContextFromHeader method
public class SecurityTransactionController extends BaseController {
	
	@Autowired
    private DataSourceConfig dataSourceConfig;
	
    private final SecurityTransactionService service;

    // Use constructor injection
    @Autowired
    public SecurityTransactionController(SecurityTransactionService service) {
        this.service = service;
    }

    // Helper method for setting DB context (assuming setDatabaseContextFromHeader is in BaseController)
    private void setDatabaseContext(HttpServletRequest request) {
        String dbName = request.getHeader("X-DB-Name");
        if (dbName != null) {
            // Assuming setDatabaseContextFromHeader is defined in BaseController
            // This method might set the context and validate the header.
            setDatabaseContextFromHeader(request); 
            dataSourceConfig.registerNewDataSource(dbName);
            DatabaseContextHolder.setCurrentDb(dbName);
            System.out.println("Current DB set to: " + dbName);
        }
    }

    // -------------------------------------------------------------------
    //                       1. SAVE DEPOSIT (POST)
    // -------------------------------------------------------------------
    
    @PostMapping("/deposit")
    public ResponseEntity<ApiResponse> saveDeposit(@RequestBody SecurityTransactionDTO dto, HttpServletRequest request) {
    	
    	setDatabaseContext(request);
        
        // Logging based on the category and relevant key fields
        String categoryName = dto.getDepositCategory() == 0 ? "EMD" : "Security";
        String keyIdentifier = dto.getDepositCategory() == 0 ? dto.getBidNo() : dto.getPoNumber();

        System.out.println("Saving " + categoryName + " deposit. Key: " + keyIdentifier + ", Txn ID: " + dto.getTransactionId());
        
        try {
            // Service now accepts and processes the DTO
        	service.saveDeposit(dto);
        	return ResponseEntity.ok(new ApiResponse(true, categoryName + " deposit saved successfully."));
        } catch (DuplicateFieldException e) {
        	// Handles duplicate Bid No. (EMD) or Composite Key (Security)
            return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse(false, e.getMessage()));
        } catch (IllegalArgumentException e) {
             // Catches invalid category errors or missing required deposit fields from the service
             return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, e.getMessage()));
          } catch (Exception e) {
            System.err.println("Error saving deposit: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, "Failed to save deposit: " + e.getMessage()));
        }
    }

    // -------------------------------------------------------------------
    //                      2. FETCH DEPOSITS FOR RETURN (GET)
    // -------------------------------------------------------------------

    @GetMapping("/active-for-return/{category}") // Fetches records for the return grid
    public ResponseEntity<List<SecurityTransactionDTO>> getDepositsForReturn(
            @PathVariable Integer category,
            HttpServletRequest request) {

    	setDatabaseContext(request);

        if (category != 0 && category != 1) {
            System.err.println("Invalid deposit category requested: " + category);
            return ResponseEntity.badRequest().body(Collections.emptyList());
        }

        String categoryName = category == 0 ? "EMD" : "Security";
        System.out.println("Fetching " + categoryName + " deposits for return processing (Category: " + category + ").");

        try {
            // Service handles querying the correct repository and mapping to DTO
            List<SecurityTransactionDTO> depositList = service.getActiveDepositsForReturn(category);
            return ResponseEntity.ok(depositList);

        } catch (Exception e) {
            System.err.println("Error fetching deposits for return: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Collections.emptyList());
        }
    }
    
    // -------------------------------------------------------------------
    //                      3. PROCESS RETURN (POST)
    // -------------------------------------------------------------------

    @PostMapping("/return/process")
    public ResponseEntity<ApiResponse> processReturn(
            @RequestBody SecurityTransactionReturnDTO returnDTO,
            HttpServletRequest request) {
        
        setDatabaseContext(request);
        
        String originalTxId = returnDTO.getOriginalTransactionId();
        String mode = "N/A"; 
        
        System.out.println("Initiating return for Original Transaction ID: " + originalTxId + " (Category: " + returnDTO.getDepositCategory() + ")");
        
        try {
            // Service extracts returnMode and returnRemark and saves them.
            // It also defaults the returnAmount to the full deposit amount if returnDTO.getReturnAmount() is null.
            service.processReturn(returnDTO);
            
            String message = returnDTO.getDepositCategory() == 0
                ? "EMD return processed successfully. New Reference: " + returnDTO.getTransactionId()
                : "Security Deposit return processed successfully. New Reference: " + returnDTO.getTransactionId();
            
            return ResponseEntity.ok(new ApiResponse(true, message));
            
        } catch (DuplicateFieldException e) {
        	// Handles conflicts like duplicate return reference number
        	return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse(false, e.getMessage()));
        } catch (IllegalArgumentException e) {
        	// Handles business errors: missing fields, invalid category, amount validation, missing PO for Security.
        	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, e.getMessage()));
        } catch (IllegalStateException e) {
        	// Handles state errors: trying to return a non-Active deposit, or conversion eligibility
        	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            System.err.println("Critical Error processing return: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, "Failed to process return: " + e.getMessage()));
        }
    }
    
    // -------------------------------------------------------------------
    //                      4. EMD TO SECURITY CONVERSION (NEW POST)
    // -------------------------------------------------------------------

    /**
     * Endpoint to convert an active EMD deposit (BG/FDR) into a new Security Deposit.
     * The original EMD is marked as 'Converted'.
     */
    @PostMapping("/convert")
    public ResponseEntity<ApiResponse> convertEmdToSecurity(
            @RequestBody EmdConversionPayload payload, // Uses the new, dedicated DTO
            HttpServletRequest request) {
        
        setDatabaseContext(request);

        String originalTxId = payload.getOriginalTransactionId();
        String newPoNo = payload.getNewPoNumber();
        String newInstNo = payload.getNewInstrumentNo();
        
        System.out.println("Initiating EMD to Security conversion for EMD: " + originalTxId + ". New Security: PO " + newPoNo + " / INST " + newInstNo);
        
        try {
            service.convertEmdToSecurity(payload);
            
            String message = "EMD Deposit " + originalTxId + " successfully converted to Security Deposit (PO: " + newPoNo + ", Key: " + newInstNo + ").";
            
            return ResponseEntity.ok(new ApiResponse(true, message));
            
        } catch (DuplicateFieldException e) {
        	// Handles conflicts if the new Security Deposit already exists (Composite Key clash)
        	return ResponseEntity.status(HttpStatus.CONFLICT).body(new ApiResponse(false, e.getMessage()));
        } catch (IllegalArgumentException e) {
        	// Handles business errors: missing fields in payload, or Customer ID not found.
        	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, e.getMessage()));
        } catch (IllegalStateException e) {
        	// Handles state errors: EMD is not Active, or EMD is not BG/FDR (ineligible for conversion).
        	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(false, e.getMessage()));
        } catch (Exception e) {
            System.err.println("Critical Error processing EMD conversion: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new ApiResponse(false, "Failed to process EMD conversion: " + e.getMessage()));
        }
    }
    
    
//    [[[[[[[[[[[[[[[[[[[[[[[new code 06/03/2026]]]]]]]]]]]]]]]]]]]]]]]
    
   @GetMapping("/active-for-return-by-fy/{category}")
public ResponseEntity<List<SecurityTransactionDTO>> getDepositsForReturnByFy(
        @PathVariable Integer category,
        @RequestParam String financialYear,
        HttpServletRequest request) {

    setDatabaseContext(request);

    return ResponseEntity.ok(
            service.getActiveDepositsForReturnByFy(category, financialYear)
    );
}
}