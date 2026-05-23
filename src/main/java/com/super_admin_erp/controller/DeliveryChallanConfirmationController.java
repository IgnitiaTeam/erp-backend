package com.super_admin_erp.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import com.super_admin_erp.dto.ChallanConfirmationDTO;
import com.super_admin_erp.dto.CustomerDropdownDto;
import com.super_admin_erp.dto.DeliveryChallanDTO;
import com.super_admin_erp.dto.SubmissionRequestDTO;
import com.super_admin_erp.dto.SubmissionResponseDTO;
import com.super_admin_erp.model.ChallanReceivingDetails;
import com.super_admin_erp.service.ChallanReceivingService;
import com.super_admin_erp.service.DeliveryChallanConfirmationService;
import com.super_admin_erp.service.DeliveryChallanConfirmationService.CustomerDTO;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/delivery-challan-confirmation")
public class DeliveryChallanConfirmationController extends BaseController{

    private final DeliveryChallanConfirmationService service;
    private final ChallanReceivingService challanReceivingService;
    private final DataSourceConfig dataSourceConfig;

    public DeliveryChallanConfirmationController(DeliveryChallanConfirmationService service,
                                               ChallanReceivingService challanReceivingService,
                                               DataSourceConfig dataSourceConfig) {
        this.service = service;
        this.challanReceivingService = challanReceivingService;
        this.dataSourceConfig = dataSourceConfig;
    }

    // 🔹 Get all customers
//    @GetMapping("/customers")
//    public ResponseEntity<List<CustomerDTO>> getCustomers(HttpServletRequest request) {
//        try {
//        	
//        	System.out.println("SHUBHAM SHHUBHAM SHUBHAM");
//        	System.out.println("SHUBHAM SHHUBHAM SHUBHAM header request"+request);
////            setDatabaseFromHeader(request);
//            setDatabaseContextFromHeader(request);
//	        dataSourceConfig.registerNewDataSource(request.getHeader("X-DB-Name"));
//	        System.out.println("request.getHeader(\"X-DB-Name\")"+request.getHeader("X-DB-Name"));
//	        DatabaseContextHolder.setCurrentDb(request.getHeader("X-DB-Name"));
//	        
//            List<CustomerDropdownDto> customers = service.getDistinctCustomers();
//            System.out.println("Returning customers: " + customers.size());
//            return ResponseEntity.ok(customers);
//        } catch (Exception e) {
//            System.err.println("Error getting customers: " + e.getMessage());
//            e.printStackTrace();
//            return ResponseEntity.internalServerError().build();
//        }
//    }
    @GetMapping("/customers")
    public ResponseEntity<List<CustomerDropdownDto>> getCustomers(HttpServletRequest request) {

        try {

            System.out.println("Fetching customers with pending challan receiving...");
            System.out.println("Header request: " + request);

            // Set database context from header
            setDatabaseContextFromHeader(request);

            String dbName = request.getHeader("X-DB-Name");

            dataSourceConfig.registerNewDataSource(dbName);
            DatabaseContextHolder.setCurrentDb(dbName);

            System.out.println("Current DB set to: " + dbName);

            // Fetch customers
            List<CustomerDropdownDto> customers = service.getDistinctCustomers();

            System.out.println("Returning customers count: " + customers.size());

            return ResponseEntity.ok(customers);

        } catch (Exception e) {

            System.err.println("Error getting customers: " + e.getMessage());
            e.printStackTrace();

            return ResponseEntity.internalServerError().build();
        }
    }

    // 🔹 Get all challans by customerId
//    @GetMapping("/challans/{customerId}")
//    public ResponseEntity<List<DeliveryChallan>> getChallansByCustomer(@PathVariable String customerId,
//                                                                      HttpServletRequest request) {
//        try {
//            setDatabaseFromHeader(request);
//            List<DeliveryChallan> challans = service.getChallansByCustomer(customerId);
//            System.out.println("Returning challans for customerId " + customerId + ": " + challans.size());
//            return ResponseEntity.ok(challans);
//        } catch (Exception e) {
//            System.err.println("Error getting challans for customer " + customerId + ": " + e.getMessage());
//            e.printStackTrace();
//            return ResponseEntity.internalServerError().build();
//        }
//    }
    
    @GetMapping("/challans-new/{customerId}")
    public ResponseEntity<List<DeliveryChallanDTO>> getChallansByCustomerNew(@PathVariable String customerId,
                                                                      HttpServletRequest request) {
        try {
            setDatabaseFromHeader(request);
            List<DeliveryChallanDTO> challans = service.getChallansByCustomer(customerId);
            System.out.println("Returning challans for customerId " + customerId + ": " + challans.size());
            return ResponseEntity.ok(challans);
        } catch (Exception e) {
            System.err.println("Error getting challans for customer " + customerId + ": " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
    

    // 🔹 Submit batch confirmation - FIXED METHOD
    @PostMapping("/submit-confirmation")
    public ResponseEntity<SubmissionResponseDTO> submitConfirmation(
            @RequestBody SubmissionRequestDTO request,
            HttpServletRequest httpRequest) {

        try {
            // 🔹 Switch DB dynamically
            setDatabaseFromHeader(httpRequest);

            System.out.println("=== SUBMISSION REQUEST RECEIVED ===");
            System.out.println("Request: " + request.toString());
            
            // 🔹 Basic validation
            if (request == null) {
                System.err.println("Request body is null");
                SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Request body cannot be null");
                errorResponse.setSavedCount(0);
                return ResponseEntity.badRequest().body(errorResponse);
            }

            if (request.getCustomerId() == null || request.getCustomerId().trim().isEmpty()) {
                System.err.println("Customer ID is null or empty");
                SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("Customer ID is required");
                errorResponse.setSavedCount(0);
                return ResponseEntity.badRequest().body(errorResponse);
            }

            if (request.getChallans() == null || request.getChallans().isEmpty()) {
                System.err.println("Challans list is null or empty");
                SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
                errorResponse.setSuccess(false);
                errorResponse.setMessage("At least one challan is required");
                errorResponse.setSavedCount(0);
                return ResponseEntity.badRequest().body(errorResponse);
            }

            // 🔹 Process the batch submission using ChallanReceivingService
            System.out.println("Processing submission with ChallanReceivingService...");
            SubmissionResponseDTO response = challanReceivingService.saveReceivingDetails(request);

            System.out.println("=== SUBMISSION RESPONSE ===");
            System.out.println("Response: " + response.toString());

            // 🔹 Return appropriate HTTP status based on success
            if (response.isSuccess()) {
                return ResponseEntity.ok(response);
            } else {
                // Even if some challans failed, return 200 if some were saved
                if (response.getSavedCount() > 0) {
                    return ResponseEntity.ok(response); // Partial success
                } else {
                    return ResponseEntity.badRequest().body(response); // Complete failure
                }
            }

        } catch (IllegalArgumentException e) {
            System.err.println("Validation error in submitConfirmation: " + e.getMessage());
            e.printStackTrace();

            SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
            errorResponse.setSuccess(false);
            errorResponse.setMessage("Validation error: " + e.getMessage());
            errorResponse.setSavedCount(0);

            return ResponseEntity.badRequest().body(errorResponse);

        } catch (Exception e) {
            System.err.println("Unexpected error in submitConfirmation: " + e.getMessage());
            e.printStackTrace();

            SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
            errorResponse.setSuccess(false);
            errorResponse.setMessage("Internal server error: " + e.getMessage());
            errorResponse.setSavedCount(0);

            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    // 🔹 Get receiving details by customer
    @GetMapping("/receiving-details/{customerId}")
    public ResponseEntity<?> getReceivingDetailsByCustomer(@PathVariable String customerId,
                                                          HttpServletRequest request) {
        try {
            setDatabaseFromHeader(request);
            var receivingDetails = challanReceivingService.getReceivingDetailsByCustomer(customerId);
            return ResponseEntity.ok(receivingDetails);
        } catch (Exception e) {
            System.err.println("Error getting receiving details for customer " + customerId + ": " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    // 🔹 Get receiving details by challan number
    @GetMapping("/receiving-details/challan/{challanNo}")
    public ResponseEntity<?> getReceivingDetailsByChallan(@PathVariable String challanNo,
                                                         HttpServletRequest request) {
        try {
            setDatabaseFromHeader(request);
            ChallanReceivingDetails receivingDetails = challanReceivingService.getReceivingDetailsByChallan(challanNo);
            
            if (receivingDetails != null) {
                return ResponseEntity.ok(receivingDetails);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            System.err.println("Error getting receiving details for challan " + challanNo + ": " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    // 🔹 NEW: Edit/Update receiving details for a specific challan
    @PutMapping("/receiving-details/{challanNo}")
    public ResponseEntity<?> updateReceivingDetails(@PathVariable String challanNo,
                                                   @RequestBody ChallanConfirmationDTO updatedDetails,
                                                   HttpServletRequest request) {
        try {
            setDatabaseFromHeader(request);
            
            System.out.println("=== UPDATE RECEIVING DETAILS REQUEST ===");
            System.out.println("Challan No: " + challanNo);
            System.out.println("Updated Details: " + updatedDetails.toString());
            
            // Validate request
            if (updatedDetails == null) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "Request body cannot be null"
                ));
            }
            
            if (updatedDetails.getReceivingName() == null || updatedDetails.getReceivingName().trim().isEmpty()) {
                if (updatedDetails.getDesignation() == null || updatedDetails.getDesignation().trim().isEmpty()) {
                    return ResponseEntity.badRequest().body(Map.of(
                        "success", false,
                        "message", "Either receiving name or designation must be provided"
                    ));
                }
            }
            
            if (updatedDetails.getReceivingDate() == null || updatedDetails.getReceivingDate().trim().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "Receiving date is required"
                ));
            }
            
            // Create a single-challan request DTO for updating
            SubmissionRequestDTO updateRequest = new SubmissionRequestDTO();
            
            // Get existing details to maintain customer info
            ChallanReceivingDetails existingDetails = challanReceivingService.getReceivingDetailsByChallan(challanNo);
            if (existingDetails == null) {
                return ResponseEntity.notFound().build();
            }
            
            updateRequest.setCustomerId(existingDetails.getCustomerId());
            updateRequest.setCustomerName(existingDetails.getCustomerName());
            
            // Set the updated challan details
            updatedDetails.setChallanNo(challanNo); // Ensure challan number is set
            updateRequest.setChallans(List.of(updatedDetails));
            
            // Use the existing service method to update
            SubmissionResponseDTO response = challanReceivingService.saveReceivingDetails(updateRequest);
            
            System.out.println("=== UPDATE RESPONSE ===");
            System.out.println("Response: " + response.toString());
            
            if (response.isSuccess()) {
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Receiving details updated successfully for challan: " + challanNo,
                    "updatedChallan", challanNo
                ));
            } else {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", response.getMessage(),
                    "errors", response.getErrors() != null ? response.getErrors() : List.of()
                ));
            }
            
        } catch (IllegalArgumentException e) {
            System.err.println("Validation error in updateReceivingDetails: " + e.getMessage());
            return ResponseEntity.badRequest().body(Map.of(
                "success", false,
                "message", "Validation error: " + e.getMessage()
            ));
            
        } catch (Exception e) {
            System.err.println("Unexpected error in updateReceivingDetails: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                "success", false,
                "message", "Internal server error: " + e.getMessage()
            ));
        }
    }

    // 🔹 NEW: Delete receiving details for a specific challan
    @DeleteMapping("/receiving-details/{challanNo}")
    public ResponseEntity<?> deleteReceivingDetails(@PathVariable String challanNo,
                                                   HttpServletRequest request) {
        try {
            setDatabaseFromHeader(request);
            
            System.out.println("=== DELETE RECEIVING DETAILS REQUEST ===");
            System.out.println("Challan No: " + challanNo);
            
            // Check if receiving details exist
            if (!challanReceivingService.isReceivingDetailsExist(challanNo)) {
                return ResponseEntity.notFound().build();
            }
            
            // Delete the receiving details
            boolean deleted = challanReceivingService.deleteReceivingDetailsByChallan(challanNo);
            
            if (deleted) {
                return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "Receiving details deleted successfully for challan: " + challanNo,
                    "deletedChallan", challanNo
                ));
            } else {
                return ResponseEntity.internalServerError().body(Map.of(
                    "success", false,
                    "message", "Failed to delete receiving details for challan: " + challanNo
                ));
            }
            
        } catch (Exception e) {
            System.err.println("Unexpected error in deleteReceivingDetails: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                "success", false,
                "message", "Internal server error: " + e.getMessage()
            ));
        }
    }

    // 🔹 NEW: Batch delete receiving details for multiple challans
    @DeleteMapping("/receiving-details/batch")
    public ResponseEntity<?> batchDeleteReceivingDetails(@RequestBody Map<String, List<String>> requestBody,
                                                        HttpServletRequest request) {
        try {
            setDatabaseFromHeader(request);
            
            List<String> challanNumbers = requestBody.get("challanNumbers");
            
            if (challanNumbers == null || challanNumbers.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", "Challan numbers list cannot be empty"
                ));
            }
            
            System.out.println("=== BATCH DELETE RECEIVING DETAILS REQUEST ===");
            System.out.println("Challan Numbers: " + challanNumbers);
            
            int deletedCount = 0;
            List<String> deletedChallans = new java.util.ArrayList<>();
            List<String> failedChallans = new java.util.ArrayList<>();
            
            for (String challanNo : challanNumbers) {
                try {
                    boolean deleted = challanReceivingService.deleteReceivingDetailsByChallan(challanNo);
                    if (deleted) {
                        deletedCount++;
                        deletedChallans.add(challanNo);
                    } else {
                        failedChallans.add(challanNo);
                    }
                } catch (Exception e) {
                    System.err.println("Error deleting challan " + challanNo + ": " + e.getMessage());
                    failedChallans.add(challanNo);
                }
            }
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", deletedCount > 0);
            response.put("deletedCount", deletedCount);
            response.put("totalRequested", challanNumbers.size());
            response.put("deletedChallans", deletedChallans);
            
            if (!failedChallans.isEmpty()) {
                response.put("failedChallans", failedChallans);
                response.put("message", "Partially successful: " + deletedCount + " deleted, " + failedChallans.size() + " failed");
            } else {
                response.put("message", "All " + deletedCount + " receiving details deleted successfully");
            }
            
            System.out.println("Batch delete completed: " + deletedCount + " deleted, " + failedChallans.size() + " failed");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            System.err.println("Unexpected error in batchDeleteReceivingDetails: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.internalServerError().body(Map.of(
                "success", false,
                "message", "Internal server error: " + e.getMessage()
            ));
        }
    }

    // 🔹 Check if challan has receiving details
    @GetMapping("/receiving-details/exists/{challanNo}")
    public ResponseEntity<Boolean> checkReceivingDetailsExist(@PathVariable String challanNo,
                                                            HttpServletRequest request) {
        try {
            setDatabaseFromHeader(request);
            boolean exists = challanReceivingService.isReceivingDetailsExist(challanNo);
            return ResponseEntity.ok(exists);
        } catch (Exception e) {
            System.err.println("Error checking receiving details existence for challan " + challanNo + ": " + e.getMessage());
            return ResponseEntity.internalServerError().build();
        }
    }

    // 🔹 Helper method to switch DB dynamically
    private void setDatabaseFromHeader(HttpServletRequest request) {
        try {
            String dbName = request.getHeader("X-DB-Name");
            if (dbName == null || dbName.isEmpty()) {
                System.out.println("X-DB-Name header not provided, using default DB");
            } else {
                System.out.println("Switching to database: " + dbName);
                dataSourceConfig.registerNewDataSource(dbName);
                DatabaseContextHolder.setCurrentDb(dbName);
            }
        } catch (Exception e) {
            System.err.println("Error setting database context: " + e.getMessage());
            // Continue with default database
        }
    }
}
//package com.super_admin_erp.controller;
//
//import com.super_admin_erp.service.DeliveryChallanConfirmationService;
//import com.super_admin_erp.service.DeliveryChallanConfirmationService.CustomerDTO;
//import com.super_admin_erp.service.ChallanReceivingService;
//import com.super_admin_erp.model.DeliveryChallan;
//import com.super_admin_erp.dto.SubmissionRequestDTO;
//import com.super_admin_erp.dto.SubmissionResponseDTO;
//import com.super_admin_erp.config.DataSourceConfig;
//import com.super_admin_erp.config.DatabaseContextHolder;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/delivery-challan-confirmation")
//public class DeliveryChallanConfirmationController {
//
//    private final DeliveryChallanConfirmationService service;
//    private final ChallanReceivingService challanReceivingService;
//    private final DataSourceConfig dataSourceConfig;
//
//    public DeliveryChallanConfirmationController(DeliveryChallanConfirmationService service,
//                                               ChallanReceivingService challanReceivingService,
//                                               DataSourceConfig dataSourceConfig) {
//        this.service = service;
//        this.challanReceivingService = challanReceivingService;
//        this.dataSourceConfig = dataSourceConfig;
//    }
//
//    // 🔹 Get all customers
//    @GetMapping("/customers")
//    public ResponseEntity<List<CustomerDTO>> getCustomers(HttpServletRequest request) {
//        try {
//            setDatabaseFromHeader(request);
//            List<CustomerDTO> customers = service.getDistinctCustomers();
//            System.out.println("Returning customers: " + customers.size());
//            return ResponseEntity.ok(customers);
//        } catch (Exception e) {
//            System.err.println("Error getting customers: " + e.getMessage());
//            e.printStackTrace();
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    // 🔹 Get all challans by customerId
//    @GetMapping("/challans/{customerId}")
//    public ResponseEntity<List<DeliveryChallan>> getChallansByCustomer(@PathVariable String customerId,
//                                                                      HttpServletRequest request) {
//        try {
//            setDatabaseFromHeader(request);
//            List<DeliveryChallan> challans = service.getChallansByCustomer(customerId);
//            System.out.println("Returning challans for customerId " + customerId + ": " + challans.size());
//            return ResponseEntity.ok(challans);
//        } catch (Exception e) {
//            System.err.println("Error getting challans for customer " + customerId + ": " + e.getMessage());
//            e.printStackTrace();
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    // 🔹 Submit batch confirmation - FIXED METHOD
//    @PostMapping("/submit-confirmation")
//    public ResponseEntity<SubmissionResponseDTO> submitConfirmation(
//            @RequestBody SubmissionRequestDTO request,
//            HttpServletRequest httpRequest) {
//
//        try {
//            // 🔹 Switch DB dynamically
//            setDatabaseFromHeader(httpRequest);
//
//            System.out.println("=== SUBMISSION REQUEST RECEIVED ===");
//            System.out.println("Request: " + request.toString());
//            
//            // 🔹 Basic validation
//            if (request == null) {
//                System.err.println("Request body is null");
//                SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
//                errorResponse.setSuccess(false);
//                errorResponse.setMessage("Request body cannot be null");
//                errorResponse.setSavedCount(0);
//                return ResponseEntity.badRequest().body(errorResponse);
//            }
//
//            if (request.getCustomerId() == null || request.getCustomerId().trim().isEmpty()) {
//                System.err.println("Customer ID is null or empty");
//                SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
//                errorResponse.setSuccess(false);
//                errorResponse.setMessage("Customer ID is required");
//                errorResponse.setSavedCount(0);
//                return ResponseEntity.badRequest().body(errorResponse);
//            }
//
//            if (request.getChallans() == null || request.getChallans().isEmpty()) {
//                System.err.println("Challans list is null or empty");
//                SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
//                errorResponse.setSuccess(false);
//                errorResponse.setMessage("At least one challan is required");
//                errorResponse.setSavedCount(0);
//                return ResponseEntity.badRequest().body(errorResponse);
//            }
//
//            // 🔹 Process the batch submission using ChallanReceivingService
//            System.out.println("Processing submission with ChallanReceivingService...");
//            SubmissionResponseDTO response = challanReceivingService.saveReceivingDetails(request);
//
//            System.out.println("=== SUBMISSION RESPONSE ===");
//            System.out.println("Response: " + response.toString());
//
//            // 🔹 Return appropriate HTTP status based on success
//            if (response.isSuccess()) {
//                return ResponseEntity.ok(response);
//            } else {
//                // Even if some challans failed, return 200 if some were saved
//                if (response.getSavedCount() > 0) {
//                    return ResponseEntity.ok(response); // Partial success
//                } else {
//                    return ResponseEntity.badRequest().body(response); // Complete failure
//                }
//            }
//
//        } catch (IllegalArgumentException e) {
//            System.err.println("Validation error in submitConfirmation: " + e.getMessage());
//            e.printStackTrace();
//
//            SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
//            errorResponse.setSuccess(false);
//            errorResponse.setMessage("Validation error: " + e.getMessage());
//            errorResponse.setSavedCount(0);
//
//            return ResponseEntity.badRequest().body(errorResponse);
//
//        } catch (Exception e) {
//            System.err.println("Unexpected error in submitConfirmation: " + e.getMessage());
//            e.printStackTrace();
//
//            SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
//            errorResponse.setSuccess(false);
//            errorResponse.setMessage("Internal server error: " + e.getMessage());
//            errorResponse.setSavedCount(0);
//
//            return ResponseEntity.internalServerError().body(errorResponse);
//        }
//    }
//
//    // 🔹 Additional endpoint to get receiving details by customer (optional)
//    @GetMapping("/receiving-details/{customerId}")
//    public ResponseEntity<?> getReceivingDetailsByCustomer(@PathVariable String customerId,
//                                                          HttpServletRequest request) {
//        try {
//            setDatabaseFromHeader(request);
//            var receivingDetails = challanReceivingService.getReceivingDetailsByCustomer(customerId);
//            return ResponseEntity.ok(receivingDetails);
//        } catch (Exception e) {
//            System.err.println("Error getting receiving details for customer " + customerId + ": " + e.getMessage());
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    // 🔹 Additional endpoint to check if challan has receiving details (optional)
//    @GetMapping("/receiving-details/exists/{challanNo}")
//    public ResponseEntity<Boolean> checkReceivingDetailsExist(@PathVariable String challanNo,
//                                                            HttpServletRequest request) {
//        try {
//            setDatabaseFromHeader(request);
//            boolean exists = challanReceivingService.isReceivingDetailsExist(challanNo);
//            return ResponseEntity.ok(exists);
//        } catch (Exception e) {
//            System.err.println("Error checking receiving details existence for challan " + challanNo + ": " + e.getMessage());
//            return ResponseEntity.internalServerError().build();
//        }
//    }
//
//    // 🔹 Helper method to switch DB dynamically
//    private void setDatabaseFromHeader(HttpServletRequest request) {
//        try {
//            String dbName = request.getHeader("X-DB-Name");
//            if (dbName == null || dbName.isEmpty()) {
//                System.out.println("X-DB-Name header not provided, using default DB");
//            } else {
//                System.out.println("Switching to database: " + dbName);
//                dataSourceConfig.registerNewDataSource(dbName);
//                DatabaseContextHolder.setCurrentDb(dbName);
//            }
//        } catch (Exception e) {
//            System.err.println("Error setting database context: " + e.getMessage());
//            // Continue with default database
//        }
//    }
//}
////package com.super_admin_erp.controller;
////
////import com.super_admin_erp.service.DeliveryChallanConfirmationService;
////import com.super_admin_erp.service.DeliveryChallanConfirmationService.CustomerDTO;
////import com.super_admin_erp.model.DeliveryChallan;
////import com.super_admin_erp.config.DataSourceConfig;
////import com.super_admin_erp.config.DatabaseContextHolder;
////import jakarta.servlet.http.HttpServletRequest;
////import org.springframework.http.ResponseEntity;
////import org.springframework.web.bind.annotation.*;
////
////import java.util.List;
////
////@RestController
////@RequestMapping("/api/delivery-challan-confirmation")
////public class DeliveryChallanConfirmationController {
////
////    private final DeliveryChallanConfirmationService service;
////    private final DataSourceConfig dataSourceConfig;
////
////    public DeliveryChallanConfirmationController(DeliveryChallanConfirmationService service,
////                                                 DataSourceConfig dataSourceConfig) {
////        this.service = service;
////        this.dataSourceConfig = dataSourceConfig;
////    }
////
////    // 🔹 Get all customers
////    @GetMapping("/customers")
////    public ResponseEntity<List<CustomerDTO>> getCustomers(HttpServletRequest request) {
////        setDatabaseFromHeader(request);
////        List<CustomerDTO> customers = service.getDistinctCustomers();
////        System.out.println("Returning customers: " + customers);
////        return ResponseEntity.ok(customers);
////    }
////
////    // 🔹 Get all challans by customerId
////    @GetMapping("/challans/{customerId}")
////    public ResponseEntity<List<DeliveryChallan>> getChallansByCustomer(@PathVariable String customerId,
////                                                                       HttpServletRequest request) {
////        setDatabaseFromHeader(request);
////        List<DeliveryChallan> challans = service.getChallansByCustomer(customerId);
////        System.out.println("Returning challans for customerId " + customerId + ": " + challans.size());
////        return ResponseEntity.ok(challans);
////    }
////      
////    // 🔹 Helper method to switch DB dynamically
////    private void setDatabaseFromHeader(HttpServletRequest request) {
////        String dbName = request.getHeader("X-DB-Name");
////        if (dbName == null || dbName.isEmpty()) {
////            System.out.println("X-DB-Name header not provided, using default DB");
////        } else {
////            System.out.println("Switching to database: " + dbName);
////            dataSourceConfig.registerNewDataSource(dbName);
////            DatabaseContextHolder.setCurrentDb(dbName);
////        }
////    }
////    @PostMapping("/submit-confirmation")
////    public ResponseEntity<ChallanReceivingDetails> submitConfirmation(
////            @RequestBody ChallanReceivingDetails request,
////            HttpServletRequest httpRequest) {
////
////        // 🔹 Switch DB dynamically
////        setDatabaseFromHeader(httpRequest);
////
////        // 🔹 Save challan receiving details
////        ChallanReceivingDetails saved = challanReceivingDetailsService.saveChallan(request);
////
////        // 🔹 Return the saved details
////        return ResponseEntity.ok(saved);
////    }
////
////
////}
////
////
