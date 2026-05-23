package com.super_admin_erp.controller;

import com.super_admin_erp.dto.SerialAssignmentRequestDto;
import com.super_admin_erp.dto.AssignmentResponse;
import com.super_admin_erp.dto.AvailableTaskDto;
import com.super_admin_erp.dto.InstallationTaskViewDto; 
import com.super_admin_erp.dto.EngineerTaskDto;
import com.super_admin_erp.dto.EngineerTaskItemDetailDto;
import com.super_admin_erp.dto.InstallationStatusPayload;
import com.super_admin_erp.model.ItemLocation; 
//import com.super_admin_erp.service.EngineerAllocationService;
// Correctly imports the nested DTO from the service
//import com.super_admin_erp.service.EngineerAllocationService.TaskReviewRequestDto; 

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/engineer-allocation")
// Extend the confirmed BaseController (Assuming BaseController handles DB context)
public class EngineerAllocationController extends BaseController { 
//
//    @Autowired
//    private EngineerAllocationService engineerAllocationService; 
//
//    // ----------------------------------------------------------------------
//    //  1. Assignment Submission Endpoint
//    // ----------------------------------------------------------------------
//
//    @PostMapping("/assign")
//    public ResponseEntity<AssignmentResponse> assignSerials(
//            @RequestBody SerialAssignmentRequestDto request,
//            HttpServletRequest httpRequest) {
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//            
//            AssignmentResponse response = engineerAllocationService.assignSerialsToEngineer(request);
//            
//            return ResponseEntity.ok(response);
//            
//        } catch (IllegalArgumentException e) {
//            // 400 Bad Request for client-side validation failures
//            return ResponseEntity.status(400).body(new AssignmentResponse("error", e.getMessage(), false));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500).body(new AssignmentResponse("error", "Internal Server Error during assignment: " + e.getMessage(), false));
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//
//    // ----------------------------------------------------------------------
//    //  2. ADMIN ASSIGNMENT TASK FETCHING ENDPOINTS
//    // ----------------------------------------------------------------------
//    
//    /**
//     * Retrieves a list of tasks (POs) grouped by location, filtered by their status label 
//     * (e.g., INSTALLATION_NOT_COMPLETE, INSTALLATION_DONE_BY_ENGINEER).
//     * The new service logic handles the aggregation based on the path variable.
//     * @param status The target installation status label.
//     * @param httpRequest The HTTP request to get the database context.
//     * @return A list of tasks grouped by PO/Challan/Customer/Engineer assignment.
//     */
//    @GetMapping("/tasks/status/{status}")
//    public ResponseEntity<List<InstallationTaskViewDto>> getAssignedTasksByStatus( 
//            @PathVariable String status, 
//            HttpServletRequest httpRequest) {
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//
//            List<InstallationTaskViewDto> tasks = engineerAllocationService.getAssignedTasksByStatus(status);
//            
//            return ResponseEntity.ok(tasks);
//        } catch (IllegalArgumentException e) {
//            // Handles cases where the status string is not recognized by the service
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//
//    // ----------------------------------------------------------------------
//    //  3. ENGINEER DASHBOARD ENDPOINTS
//    // ----------------------------------------------------------------------
//
//    @GetMapping("/engineer/{engineerId}/tasks")
//    public ResponseEntity<List<EngineerTaskDto>> getEngineerAssignedTasks(
//            @PathVariable String engineerId, 
//            @RequestHeader("X-DB-Name") String dbName,
//            HttpServletRequest httpRequest) {
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//            
//            List<EngineerTaskDto> tasks = engineerAllocationService.getGroupedTasksByEngineer(engineerId);
//            return ResponseEntity.ok(tasks);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500).body(null);
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//
//
//    @GetMapping("/engineer/{engineerId}/serials")
//    public ResponseEntity<List<EngineerTaskItemDetailDto>> getItemDetailsForTask(
//            @PathVariable String engineerId,
//            @RequestParam("poNumber") String poNumber,
//            @RequestParam("fromDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
//            @RequestHeader("X-DB-Name") String dbName,
//            HttpServletRequest httpRequest) {
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//            
//            List<EngineerTaskItemDetailDto> details = 
//                engineerAllocationService.getItemDetailsForTask(engineerId, poNumber, fromDate);
//            
//            return ResponseEntity.ok(details);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(500).body(null);
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//    
//    // ----------------------------------------------------------------------
//    //  4. STATUS UPDATE & REVIEW ENDPOINTS
//    // ----------------------------------------------------------------------
//
//    @PostMapping("/task/update-status")
//    public ResponseEntity<AssignmentResponse> updateInstallationStatus(
//            @RequestBody InstallationStatusPayload payload,
//            HttpServletRequest httpRequest) {
//
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//
//            AssignmentResponse response = engineerAllocationService.updateInstallationStatus(payload);
//
//            if ("error".equalsIgnoreCase(response.getStatus())) {
//                // Return 400 Bad Request for business logic errors 
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
//            }
//            
//            // Return 200 OK for success or warning
//            return ResponseEntity.ok(response);
//
//        } catch (IllegalArgumentException e) {
//            // Handle validation/bad data errors 
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                                 .body(new AssignmentResponse("error", e.getMessage(), true));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                                 .body(new AssignmentResponse("error", "Failed to save status due to an unexpected server error.", true));
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//    
//    /**
//     * Endpoint for the Super Admin to approve or reject a completed installation task.
//     */
//    @PostMapping("/review")
//    public ResponseEntity<AssignmentResponse> reviewInstallationTask(
//            @RequestBody TaskReviewRequestDto payload, 
//            HttpServletRequest httpRequest) {
//
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//
//            AssignmentResponse response = engineerAllocationService.reviewInstallationTask(payload);
//
//            if ("error".equalsIgnoreCase(response.getStatus())) {
//                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
//            }
//            
//            return ResponseEntity.ok(response);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                                 .body(new AssignmentResponse("error", "Failed to process review due to an unexpected server error.", true));
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//    
//    
////    [[[[[[[[[[[[[[[[[[[new code]]]]]]]]]]]]]]]]]]]
//    
//    @PostMapping("/task/upload-signoff-pdf")
//    public ResponseEntity<AssignmentResponse> uploadSignOffPdf(
//            @RequestParam("file") MultipartFile file,
//            @RequestParam("poNumber") String poNumber,
//            @RequestParam("engineerId") String engineerId, // Kept for logging/context
//            @RequestParam("fromDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fromDate,
//            HttpServletRequest httpRequest) {
//
//        if (file.isEmpty()) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body(new AssignmentResponse("error", "The uploaded file is empty.", true));
//        }
//        if (!"application/pdf".equals(file.getContentType())) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body(new AssignmentResponse("error", "Only PDF files are allowed.", true));
//        }
//
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//
//            // --- 1. File Storage Logic (Simulated/Placeholder) ---
//            String savedFilePath = saveFileToStorage(file, poNumber, fromDate);
//
//            // --- 2. Database Path Persistence ---
//            // Calls the new service method to save the path to all ItemLocation records
//            AssignmentResponse response = engineerAllocationService.saveSignOffPdfPath(
//                poNumber,
//                fromDate,
//                savedFilePath
//            );
//
//            // The frontend expects the path back to update its DTO
//            response.setPdfPath(savedFilePath);
//            
//            return ResponseEntity.ok(response);
//
//        } catch (IllegalArgumentException e) {
//            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
//                    .body(new AssignmentResponse("error", e.getMessage(), true));
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body(new AssignmentResponse("error", "Internal Server Error during PDF upload: " + e.getMessage(), true));
//        } finally {
//            clearDatabaseContext();
//        }
//    }
//
//    // ----------------------------------------------------------------------
//    //  5.1. File System Utility (Placeholder/Simulation)
//    // ----------------------------------------------------------------------
//    /**
//     * Utility method to simulate saving the file to storage and returning a path.
//     * NOTE: In a real application, this logic should be robust (error handling, secure storage).
//     */
//    private String saveFileToStorage(MultipartFile file, String poNumber, LocalDate fromDate) throws Exception {
//        // Define a file name based on task identifiers
//        String dateString = fromDate.format(DateTimeFormatter.BASIC_ISO_DATE); // e.g., 20251017
//        String fileName = String.format("signoff_%s_%s.pdf", poNumber.replaceAll("[^a-zA-Z0-9]", "_"), dateString);
//        
//        // 🚨 CRITICAL FIX: Use the SAME FIXED PATH as the download method.
//        // You MUST ensure this directory EXISTS before the application runs.
//        Path rootStoragePath = Path.of("C:/dev/storage/erp_installations"); 
//        
//        // Ensure the directory exists
//        if (Files.notExists(rootStoragePath)) {
//            Files.createDirectories(rootStoragePath);
//        }
//
//        // The file path for saving
//        Path filePath = rootStoragePath.resolve(fileName);
//        
//        // Copy file contents to the target path, replacing any existing file
//        file.transferTo(filePath.toFile());
//        
//        // Return the clean, persistent URL-like path used for DB storage (ItemLocation.installationPdfPath)
//        return "/documents/installations/" + filePath.getFileName().toString(); 
//    }
//    
//    
//    
//    @GetMapping("/document/download/{poNumber}/{fileName}")
//    public ResponseEntity<org.springframework.core.io.Resource> downloadSignOffPdf(
//        @PathVariable String poNumber,
//        @PathVariable String fileName,
//        HttpServletRequest httpRequest) {
//
//        try {
//            setDatabaseContextFromHeader(httpRequest);
//
//            // 1. Define the FIXED, PERMANENT ROOT STORAGE PATH for your test environment.
//            // 🚨 CRITICAL: REPLACE THE STRING BELOW with the actual, permanent folder path 
//            // where your application saves the 'signoff' PDFs.
//            Path rootStoragePath = Path.of("C:/dev/storage/erp_installations"); 
//            
//            // 2. Construct the full file path.
//            // We resolve the filename directly from the root, as the frontend sends only the filename.
//            Path filePath = rootStoragePath.resolve(fileName); 
//            
//            // --- File Existence Check ---
//            if (!Files.exists(filePath) || !Files.isReadable(filePath)) {
//                System.out.println("ERROR: File not found or not readable at path: " + filePath.toAbsolutePath());
//                // Return 404 NOT FOUND explicitly, replacing the previous incorrect flow.
//                return ResponseEntity.notFound().build(); 
//            }
//
//            // 3. Load the resource
//            org.springframework.core.io.Resource resource = new org.springframework.core.io.UrlResource(filePath.toUri());
//
//            // 4. Determine Content Type
//            String contentType = "application/pdf";
//            // NOTE: In production, you would use request.getServletContext().getMimeType(resource.getFile().getAbsolutePath())
//
//            // 5. Build and return the successful 200 response
//            return ResponseEntity.ok()
//                    // Set the Content-Type header
//                    .contentType(org.springframework.http.MediaType.parseMediaType(contentType))
//                    // Set the Content-Disposition header to force download with the correct filename
//                    .header(org.springframework.http.HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
//                    .body(resource);
//
//        } catch (Exception e) {
//            // Log the exception for better debugging than just printStackTrace()
//            System.err.println("Error during PDF download for PO: " + poNumber + ". Error: " + e.getMessage());
//            e.printStackTrace();
//            return ResponseEntity.status(org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR).build();
//        } finally {
//            clearDatabaseContext();
//        }
//    }
}