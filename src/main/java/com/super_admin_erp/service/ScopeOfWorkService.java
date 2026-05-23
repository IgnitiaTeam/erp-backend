package com.super_admin_erp.service;

import com.super_admin_erp.dto.*;
import com.super_admin_erp.model.ScopeMain;
import com.super_admin_erp.model.ScopeDetails;
import com.super_admin_erp.repository.ScopeMainRepository;
import com.super_admin_erp.repository.ScopeDetailsRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ScopeOfWorkService {

    @Autowired
    private ScopeMainRepository scopeMainRepository;

    @Autowired
    private ScopeDetailsRepository scopeDetailsRepository;

    @Value("${file.upload.dir:/uploads/scope_of_work/}")
    private String uploadDir;

    // ============================================
    // 1. Get available POs for dropdown
    // ============================================
    public List<PODropdownDTO> getAvailablePOs() {
        try {
            System.out.println("=== Fetching available POs ===");
            List<Object[]> rawResults = scopeDetailsRepository.findAvailablePOs();
            System.out.println("Found " + rawResults.size() + " POs");
            
            return rawResults.stream()
                .map(row -> new PODropdownDTO(
                    (String) row[0],                              // po_number
                    row[1] != null ? convertToLocalDate(row[1]) : null,  // po_date
                    (String) row[2]                               // customer_name
                ))
                .collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error fetching PO list: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error fetching PO list: " + e.getMessage(), e);
        }
    }

    // ============================================
    // 2. Get PO record with all its details
    // ============================================
    public ScopeMainDTO getPOWithDetails(String poNumber) {
        try {
            System.out.println("=== Fetching PO with details: " + poNumber + " ===");
            
            ScopeMain scopeMain = scopeMainRepository.findByPoNumber(poNumber)
                    .orElseGet(() -> createScopeMainFromPO(poNumber));

            List<ScopeDetails> details = 
                    scopeDetailsRepository.findByPoNumberOrderByDateDesc(poNumber);
            
            System.out.println("Found " + details.size() + " detail entries");

            return convertToMainDTO(scopeMain, details);
        } catch (Exception e) {
            System.err.println("Error fetching PO details: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error fetching PO details: " + e.getMessage(), e);
        }
    }

    // ============================================
    // 3. Save new detail entry
    // ============================================
    public ScopeDetailsDTO saveDetail(ScopeDetailsRequest request) {
        try {
            System.out.println("=== Saving detail for PO: " + request.getPoNumber() + " ===");
            
            ensureScopeMainExists(request.getPoNumber());

            ScopeDetails detail = new ScopeDetails();
            detail.setPoNumber(request.getPoNumber());
            detail.setDate(request.getDate());
            detail.setInitiatedBy(request.getInitiatedBy());
            detail.setCommunicatedVia(request.getCommunicatedVia());
            detail.setPdfFileName(request.getPdfFileName());
            detail.setPdfFilePath(request.getPdfFilePath());

            ScopeDetails savedDetail = scopeDetailsRepository.save(detail);
            System.out.println("Detail saved successfully with ID: " + savedDetail.getId());
            
            return convertToDetailsDTO(savedDetail);
        } catch (Exception e) {
            System.err.println("Error saving detail: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error saving detail: " + e.getMessage(), e);
        }
    }

    // ============================================
    // 4. Upload PDF file
    // ============================================
    public String uploadPDF(MultipartFile file, String poNumber) {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }

        if (!file.getContentType().equals("application/pdf")) {
            throw new RuntimeException("Only PDF files are allowed");
        }

        try {
            System.out.println("=== Uploading PDF for PO: " + poNumber + " ===");
            
            String yearFolder = String.valueOf(java.time.Year.now().getValue());
            Path uploadPath = Paths.get(uploadDir, yearFolder, poNumber);
            Files.createDirectories(uploadPath);

            String originalFilename = file.getOriginalFilename();
            String timestamp = String.valueOf(System.currentTimeMillis());
            String filename = timestamp + "_" + originalFilename;

            Path filePath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            String relativePath = "/" + yearFolder + "/" + poNumber + "/" + filename;
            System.out.println("PDF uploaded successfully: " + relativePath);
            
            return relativePath;

        } catch (IOException e) {
            System.err.println("Failed to upload file: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to upload file: " + e.getMessage(), e);
        }
    }

    // ============================================
    // 5. Update existing detail record
    // ============================================
    public ScopeDetailsDTO updateDetail(Long id, ScopeDetailsRequest request) {
        try {
            System.out.println("=== Updating detail with ID: " + id + " ===");
            
            ScopeDetails detail = scopeDetailsRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Detail not found with id: " + id));

            detail.setDate(request.getDate());
            detail.setInitiatedBy(request.getInitiatedBy());
            detail.setCommunicatedVia(request.getCommunicatedVia());
            
            if (request.getPdfFileName() != null) {
                detail.setPdfFileName(request.getPdfFileName());
            }
            if (request.getPdfFilePath() != null) {
                detail.setPdfFilePath(request.getPdfFilePath());
            }
            
            detail.setUpdatedAt(LocalDateTime.now());

            ScopeDetails updatedDetail = scopeDetailsRepository.save(detail);
            System.out.println("Detail updated successfully");
            
            return convertToDetailsDTO(updatedDetail);
        } catch (Exception e) {
            System.err.println("Error updating detail: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error updating detail: " + e.getMessage(), e);
        }
    }

    // ============================================
    // 6. Delete detail record (single row)
    // ============================================
    public void deleteDetail(Long id) {
        try {
            System.out.println("=== Deleting detail with ID: " + id + " ===");
            
            if (!scopeDetailsRepository.existsById(id)) {
                throw new RuntimeException("Detail not found with id: " + id);
            }
            
            ScopeDetails detail = scopeDetailsRepository.findById(id).orElse(null);
            if (detail != null && detail.getPdfFilePath() != null) {
                try {
                    Path filePath = Paths.get(uploadDir + detail.getPdfFilePath());
                    Files.deleteIfExists(filePath);
                    System.out.println("Associated PDF file deleted");
                } catch (IOException e) {
                    System.err.println("Could not delete file: " + e.getMessage());
                }
            }
            
            scopeDetailsRepository.deleteById(id);
            System.out.println("Detail deleted successfully");
            
        } catch (Exception e) {
            System.err.println("Error deleting detail: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error deleting detail: " + e.getMessage(), e);
        }
    }

    // ============================================
    // 6A. Get PO number by detail ID
    // NEW METHOD - Used before deletion to identify PO
    // ============================================
    public String getPONumberByDetailId(Long detailId) {
        try {
            System.out.println("=== Getting PO number for detail ID: " + detailId + " ===");
            
            ScopeDetails detail = scopeDetailsRepository.findById(detailId)
                    .orElseThrow(() -> new RuntimeException("Detail not found with ID: " + detailId));
            
            String poNumber = detail.getPoNumber();
            System.out.println("PO number: " + poNumber);
            
            return poNumber;
        } catch (Exception e) {
            System.err.println("Error getting PO number for detail ID: " + detailId);
            e.printStackTrace();
            throw new RuntimeException("Detail not found with ID: " + detailId);
        }
    }

    // ============================================
    // 6B. Count remaining details for a PO
    // NEW METHOD - Used to check if PO should be removed from list
    // ============================================
    public int countDetailsByPO(String poNumber) {
        try {
            System.out.println("=== Counting details for PO: " + poNumber + " ===");
            
            String normalizedPO = poNumber.replaceAll("\\s+", "").trim();
            Long count = scopeDetailsRepository.countByPoNumber(normalizedPO);
            int detailCount = count != null ? count.intValue() : 0;
            
            System.out.println("Found " + detailCount + " details for PO: " + normalizedPO);
            
            return detailCount;
        } catch (Exception e) {
            System.err.println("Error counting details for PO: " + poNumber);
            e.printStackTrace();
            return 0;
        }
    }

    // ============================================
    // 6C. Delete all details for a PO
    // NEW METHOD - Used when deleting entire PO from List View
    // ============================================
    public int deleteAllDetailsByPO(String poNumber) {
        try {
            // Normalize PO number (remove spaces)
            String normalizedPO = poNumber.replaceAll("\\s+", "").trim();
            
            System.out.println("=== Deleting all details for PO: " + normalizedPO + " ===");
            
            // First, get all details for this PO to delete associated PDF files
            List<ScopeDetails> details = scopeDetailsRepository.findByPoNumberOrderByDateDesc(normalizedPO);
            
            System.out.println("Found " + details.size() + " details to delete");
            
            // Delete PDF files from file system
            int filesDeleted = 0;
            for (ScopeDetails detail : details) {
                String pdfFilePath = detail.getPdfFilePath();
                if (pdfFilePath != null && !pdfFilePath.isEmpty()) {
                    try {
                        Path filePath = Paths.get(uploadDir + pdfFilePath);
                        if (Files.deleteIfExists(filePath)) {
                            filesDeleted++;
                            System.out.println("Deleted PDF file: " + pdfFilePath);
                        }
                    } catch (IOException e) {
                        System.err.println("Error deleting PDF file: " + pdfFilePath);
                        e.printStackTrace();
                    }
                }
            }
            
            System.out.println("Deleted " + filesDeleted + " PDF files");
            
            // Delete all detail records from database
//            int deletedCount = scopeDetailsRepository.deleteByPoNumber(normalizedPO);
            int deletedCount = 0;
            
//            System.out.println("Deleted " + deletedCount + " detail records for PO: " + normalizedPO);
            
            // Also delete the ScopeMain entry if it exists
            scopeMainRepository.findByPoNumber(normalizedPO).ifPresent(scopeMain -> {
                scopeMainRepository.delete(scopeMain);
                System.out.println("Deleted ScopeMain entry for PO: " + normalizedPO);
            });
            
            return deletedCount;
            
        } catch (Exception e) {
            System.err.println("Error deleting details for PO: " + poNumber);
            e.printStackTrace();
            throw new RuntimeException("Failed to delete PO details: " + e.getMessage());
        }
    }

    // ============================================
    // 7. Get all saved POs (for list view)
    // ============================================
    public List<ScopeMainDTO> getAllSavedPOs() {
        try {
            System.out.println("=== Fetching all saved POs ===");
            
            List<ScopeMain> allRecords = scopeMainRepository.findAllOrderByPoDateDesc();
            System.out.println("Found " + allRecords.size() + " saved POs");

            return allRecords.stream().map(main -> {
                Long count = scopeDetailsRepository.countByPoNumber(main.getPoNumber());
                ScopeMainDTO dto = convertToMainDTO(main, null);
                dto.setTotalEntries(count.intValue());
                return dto;
            }).collect(Collectors.toList());
        } catch (Exception e) {
            System.err.println("Error fetching all POs: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Error fetching all POs: " + e.getMessage(), e);
        }
    }

    // ============================================
    // 8. Download PDF by detail ID
    // ============================================
    public byte[] downloadPDF(Long id) {
        try {
            System.out.println("=== Downloading PDF for detail ID: " + id + " ===");
            
            ScopeDetails detail = scopeDetailsRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Detail not found"));

            if (detail.getPdfFilePath() == null) {
                throw new RuntimeException("No PDF file associated with this record");
            }

            Path filePath = Paths.get(uploadDir + detail.getPdfFilePath());
            
            if (!Files.exists(filePath)) {
                throw new RuntimeException("PDF file not found on server");
            }
            
            System.out.println("PDF downloaded successfully");
            return Files.readAllBytes(filePath);
            
        } catch (IOException e) {
            System.err.println("Failed to download file: " + e.getMessage());
            e.printStackTrace();
            throw new RuntimeException("Failed to download file: " + e.getMessage(), e);
        }
    }

    // ============================================
    // HELPER METHODS
    // ============================================

    /**
     * Create ScopeMain entry from PurchaseOrder data
     */
    private ScopeMain createScopeMainFromPO(String poNumber) {
        try {
            System.out.println("=== Creating ScopeMain from PO: " + poNumber + " ===");
            
            List<Object[]> poDataList = null;
            
            // Try with customer join first
            try {
                poDataList = scopeDetailsRepository.findPODetailsWithCustomer(poNumber);
                System.out.println("Query with customer join returned: " + poDataList.size() + " results");
            } catch (Exception e) {
                System.err.println("Error with customer join query: " + e.getMessage());
            }
            
            // If first query failed or returned empty, try without customer join
            if (poDataList == null || poDataList.isEmpty()) {
                System.out.println("Trying fallback query without customer join...");
                try {
                    poDataList = scopeDetailsRepository.findPODetailsWithoutCustomer(poNumber);
                    System.out.println("Fallback query returned: " + poDataList.size() + " results");
                } catch (Exception e) {
                    System.err.println("Fallback query error: " + e.getMessage());
                }
            }
            
            // If both queries failed or returned empty
            if (poDataList == null || poDataList.isEmpty()) {
                System.err.println("ERROR: No data found for PO: " + poNumber);
                throw new RuntimeException("PO not found in purchase_order table: " + poNumber);
            }
            
            // Get the first result
            Object[] poData = poDataList.get(0);
            
            // Validate data
            if (poData.length < 5) {
                System.err.println("ERROR: Query returned insufficient data. Length: " + poData.length);
                throw new RuntimeException("Incomplete PO data for: " + poNumber);
            }
            
            // Log retrieved data for debugging
            System.out.println("PO Data retrieved:");
            System.out.println("  [0] po_number: " + poData[0]);
            System.out.println("  [1] po_type: " + poData[1]);
            System.out.println("  [2] po_date: " + poData[2]);
            System.out.println("  [3] customer_id: " + poData[3]);
            System.out.println("  [4] customer_name: " + poData[4]);

            // Create and populate ScopeMain entity
            ScopeMain scopeMain = new ScopeMain();
            scopeMain.setPoNumber(poData[0] != null ? poData[0].toString().trim() : poNumber);
            scopeMain.setPoType(poData[1] != null ? poData[1].toString() : "project");
            scopeMain.setPoDate(poData[2] != null ? convertToLocalDate(poData[2]) : LocalDate.now());
            scopeMain.setCustomerId(poData[3] != null ? poData[3].toString() : "UNKNOWN");
            scopeMain.setCustomerName(poData[4] != null ? poData[4].toString() : "Unknown Customer");

            // Save to database
            ScopeMain saved = scopeMainRepository.save(scopeMain);
            System.out.println("=== ScopeMain created successfully with ID: " + saved.getId() + " ===");
            
            return saved;
            
        } catch (Exception e) {
            System.err.println("=== ERROR in createScopeMainFromPO: " + e.getMessage() + " ===");
            e.printStackTrace();
            throw new RuntimeException("Error creating ScopeMain from PO: " + e.getMessage(), e);
        }
    }

    /**
     * Ensure ScopeMain exists for the given PO
     */
    private void ensureScopeMainExists(String poNumber) {
        System.out.println("Checking if ScopeMain exists for PO: " + poNumber);
        
        if (!scopeMainRepository.existsByPoNumber(poNumber)) {
            System.out.println("ScopeMain not found, creating new entry...");
            createScopeMainFromPO(poNumber);
        } else {
            System.out.println("ScopeMain already exists");
        }
    }

    /**
     * Convert date object to LocalDate
     */
    private LocalDate convertToLocalDate(Object dateObj) {
        if (dateObj == null) {
            return null;
        }
        
        try {
            if (dateObj instanceof java.sql.Date) {
                return ((java.sql.Date) dateObj).toLocalDate();
            } else if (dateObj instanceof java.time.LocalDate) {
                return (java.time.LocalDate) dateObj;
            } else if (dateObj instanceof java.util.Date) {
                return new java.sql.Date(((java.util.Date) dateObj).getTime()).toLocalDate();
            } else if (dateObj instanceof java.sql.Timestamp) {
                return ((java.sql.Timestamp) dateObj).toLocalDateTime().toLocalDate();
            }
            
            System.err.println("Unknown date type: " + dateObj.getClass().getName());
            return null;
        } catch (Exception e) {
            System.err.println("Error converting date: " + e.getMessage());
            return null;
        }
    }

    /**
     * Convert ScopeMain entity to DTO
     */
    private ScopeMainDTO convertToMainDTO(ScopeMain main, List<ScopeDetails> details) {
        ScopeMainDTO dto = new ScopeMainDTO();
        dto.setId(main.getId());
        dto.setPoNumber(main.getPoNumber());
        dto.setPoType(main.getPoType());
        dto.setPoDate(main.getPoDate());
        dto.setCustomerId(main.getCustomerId());
        dto.setCustomerName(main.getCustomerName());
        dto.setCreatedAt(main.getCreatedAt());
        dto.setUpdatedAt(main.getUpdatedAt());

        if (details != null) {
            dto.setScopeDetails(details.stream()
                    .map(this::convertToDetailsDTO)
                    .collect(Collectors.toList()));
            dto.setTotalEntries(details.size());
        }

        return dto;
    }

    /**
     * Convert ScopeDetails entity to DTO
     */
    private ScopeDetailsDTO convertToDetailsDTO(ScopeDetails detail) {
        ScopeDetailsDTO dto = new ScopeDetailsDTO();
        dto.setId(detail.getId());
        dto.setPoNumber(detail.getPoNumber());
        dto.setPdfFileName(detail.getPdfFileName());
        dto.setPdfFilePath(detail.getPdfFilePath());
        dto.setCommunicatedVia(detail.getCommunicatedVia());
        dto.setInitiatedBy(detail.getInitiatedBy());
        dto.setDate(detail.getDate());
        dto.setCreatedAt(detail.getCreatedAt());
        dto.setUpdatedAt(detail.getUpdatedAt());
        return dto;
    }
}
//package com.super_admin_erp.service;
//
//import com.super_admin_erp.dto.*;
//import com.super_admin_erp.model.ScopeMain;
//import com.super_admin_erp.model.ScopeDetails;
//import com.super_admin_erp.repository.ScopeMainRepository;
//import com.super_admin_erp.repository.ScopeDetailsRepository;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.web.multipart.MultipartFile;
//
//import java.io.IOException;
//import java.nio.file.*;
//import java.time.LocalDate;
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//@Transactional
//public class ScopeOfWorkService {
//
//    @Autowired
//    private ScopeMainRepository scopeMainRepository;
//
//    @Autowired
//    private ScopeDetailsRepository scopeDetailsRepository;
//
//    @Value("${file.upload.dir:/uploads/scope_of_work/}")
//    private String uploadDir;
//
//    // ============================================
//    // 1. Get available POs for dropdown
//    // ============================================
//    public List<PODropdownDTO> getAvailablePOs() {
//        try {
//            System.out.println("=== Fetching available POs ===");
//            List<Object[]> rawResults = scopeDetailsRepository.findAvailablePOs();
//            System.out.println("Found " + rawResults.size() + " POs");
//            
//            return rawResults.stream()
//                .map(row -> new PODropdownDTO(
//                    (String) row[0],                              // po_number
//                    row[1] != null ? convertToLocalDate(row[1]) : null,  // po_date
//                    (String) row[2]                               // customer_name
//                ))
//                .collect(Collectors.toList());
//        } catch (Exception e) {
//            System.err.println("Error fetching PO list: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException("Error fetching PO list: " + e.getMessage(), e);
//        }
//    }
//
//    // ============================================
//    // 2. Get PO record with all its details
//    // ============================================
//    public ScopeMainDTO getPOWithDetails(String poNumber) {
//        try {
//            System.out.println("=== Fetching PO with details: " + poNumber + " ===");
//            
//            ScopeMain scopeMain = scopeMainRepository.findByPoNumber(poNumber)
//                    .orElseGet(() -> createScopeMainFromPO(poNumber));
//
//            List<ScopeDetails> details = 
//                    scopeDetailsRepository.findByPoNumberOrderByDateDesc(poNumber);
//            
//            System.out.println("Found " + details.size() + " detail entries");
//
//            return convertToMainDTO(scopeMain, details);
//        } catch (Exception e) {
//            System.err.println("Error fetching PO details: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException("Error fetching PO details: " + e.getMessage(), e);
//        }
//    }
//
//    // ============================================
//    // 3. Save new detail entry
//    // ============================================
//    public ScopeDetailsDTO saveDetail(ScopeDetailsRequest request) {
//        try {
//            System.out.println("=== Saving detail for PO: " + request.getPoNumber() + " ===");
//            
//            ensureScopeMainExists(request.getPoNumber());
//
//            ScopeDetails detail = new ScopeDetails();
//            detail.setPoNumber(request.getPoNumber());
//            detail.setDate(request.getDate());
//            detail.setInitiatedBy(request.getInitiatedBy());
//            detail.setCommunicatedVia(request.getCommunicatedVia());
//            detail.setPdfFileName(request.getPdfFileName());
//            detail.setPdfFilePath(request.getPdfFilePath());
//
//            ScopeDetails savedDetail = scopeDetailsRepository.save(detail);
//            System.out.println("Detail saved successfully with ID: " + savedDetail.getId());
//            
//            return convertToDetailsDTO(savedDetail);
//        } catch (Exception e) {
//            System.err.println("Error saving detail: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException("Error saving detail: " + e.getMessage(), e);
//        }
//    }
//
//    // ============================================
//    // 4. Upload PDF file
//    // ============================================
//    public String uploadPDF(MultipartFile file, String poNumber) {
//        if (file == null || file.isEmpty()) {
//            throw new RuntimeException("File is empty");
//        }
//
//        if (!file.getContentType().equals("application/pdf")) {
//            throw new RuntimeException("Only PDF files are allowed");
//        }
//
//        try {
//            System.out.println("=== Uploading PDF for PO: " + poNumber + " ===");
//            
//            String yearFolder = String.valueOf(java.time.Year.now().getValue());
//            Path uploadPath = Paths.get(uploadDir, yearFolder, poNumber);
//            Files.createDirectories(uploadPath);
//
//            String originalFilename = file.getOriginalFilename();
//            String timestamp = String.valueOf(System.currentTimeMillis());
//            String filename = timestamp + "_" + originalFilename;
//
//            Path filePath = uploadPath.resolve(filename);
//            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);
//
//            String relativePath = "/" + yearFolder + "/" + poNumber + "/" + filename;
//            System.out.println("PDF uploaded successfully: " + relativePath);
//            
//            return relativePath;
//
//        } catch (IOException e) {
//            System.err.println("Failed to upload file: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException("Failed to upload file: " + e.getMessage(), e);
//        }
//    }
//
//    // ============================================
//    // 5. Update existing detail record
//    // ============================================
//    public ScopeDetailsDTO updateDetail(Long id, ScopeDetailsRequest request) {
//        try {
//            System.out.println("=== Updating detail with ID: " + id + " ===");
//            
//            ScopeDetails detail = scopeDetailsRepository.findById(id)
//                    .orElseThrow(() -> new RuntimeException("Detail not found with id: " + id));
//
//            detail.setDate(request.getDate());
//            detail.setInitiatedBy(request.getInitiatedBy());
//            detail.setCommunicatedVia(request.getCommunicatedVia());
//            
//            if (request.getPdfFileName() != null) {
//                detail.setPdfFileName(request.getPdfFileName());
//            }
//            if (request.getPdfFilePath() != null) {
//                detail.setPdfFilePath(request.getPdfFilePath());
//            }
//            
//            detail.setUpdatedAt(LocalDateTime.now());
//
//            ScopeDetails updatedDetail = scopeDetailsRepository.save(detail);
//            System.out.println("Detail updated successfully");
//            
//            return convertToDetailsDTO(updatedDetail);
//        } catch (Exception e) {
//            System.err.println("Error updating detail: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException("Error updating detail: " + e.getMessage(), e);
//        }
//    }
//
//    // ============================================
//    // 6. Delete detail record
//    // ============================================
//    public void deleteDetail(Long id) {
//        try {
//            System.out.println("=== Deleting detail with ID: " + id + " ===");
//            
//            if (!scopeDetailsRepository.existsById(id)) {
//                throw new RuntimeException("Detail not found with id: " + id);
//            }
//            
//            ScopeDetails detail = scopeDetailsRepository.findById(id).orElse(null);
//            if (detail != null && detail.getPdfFilePath() != null) {
//                try {
//                    Path filePath = Paths.get(uploadDir + detail.getPdfFilePath());
//                    Files.deleteIfExists(filePath);
//                    System.out.println("Associated PDF file deleted");
//                } catch (IOException e) {
//                    System.err.println("Could not delete file: " + e.getMessage());
//                }
//            }
//            
//            scopeDetailsRepository.deleteById(id);
//            System.out.println("Detail deleted successfully");
//            
//        } catch (Exception e) {
//            System.err.println("Error deleting detail: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException("Error deleting detail: " + e.getMessage(), e);
//        }
//    }
//
//    // ============================================
//    // 7. Get all saved POs (for list view)
//    // ============================================
//    public List<ScopeMainDTO> getAllSavedPOs() {
//        try {
//            System.out.println("=== Fetching all saved POs ===");
//            
//            List<ScopeMain> allRecords = scopeMainRepository.findAllOrderByPoDateDesc();
//            System.out.println("Found " + allRecords.size() + " saved POs");
//
//            return allRecords.stream().map(main -> {
//                Long count = scopeDetailsRepository.countByPoNumber(main.getPoNumber());
//                ScopeMainDTO dto = convertToMainDTO(main, null);
//                dto.setTotalEntries(count.intValue());
//                return dto;
//            }).collect(Collectors.toList());
//        } catch (Exception e) {
//            System.err.println("Error fetching all POs: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException("Error fetching all POs: " + e.getMessage(), e);
//        }
//    }
//
//    // ============================================
//    // 8. Download PDF by detail ID
//    // ============================================
//    public byte[] downloadPDF(Long id) {
//        try {
//            System.out.println("=== Downloading PDF for detail ID: " + id + " ===");
//            
//            ScopeDetails detail = scopeDetailsRepository.findById(id)
//                    .orElseThrow(() -> new RuntimeException("Detail not found"));
//
//            if (detail.getPdfFilePath() == null) {
//                throw new RuntimeException("No PDF file associated with this record");
//            }
//
//            Path filePath = Paths.get(uploadDir + detail.getPdfFilePath());
//            
//            if (!Files.exists(filePath)) {
//                throw new RuntimeException("PDF file not found on server");
//            }
//            
//            System.out.println("PDF downloaded successfully");
//            return Files.readAllBytes(filePath);
//            
//        } catch (IOException e) {
//            System.err.println("Failed to download file: " + e.getMessage());
//            e.printStackTrace();
//            throw new RuntimeException("Failed to download file: " + e.getMessage(), e);
//        }
//    }
//
//    // ============================================
//    // HELPER METHODS
//    // ============================================
//
//    /**
//     * Create ScopeMain entry from PurchaseOrder data
//     */
//    private ScopeMain createScopeMainFromPO(String poNumber) {
//        try {
//            System.out.println("=== Creating ScopeMain from PO: " + poNumber + " ===");
//            
//            List<Object[]> poDataList = null;
//            
//            // Try with customer join first
//            try {
//                poDataList = scopeDetailsRepository.findPODetailsWithCustomer(poNumber);
//                System.out.println("Query with customer join returned: " + poDataList.size() + " results");
//            } catch (Exception e) {
//                System.err.println("Error with customer join query: " + e.getMessage());
//            }
//            
//            // If first query failed or returned empty, try without customer join
//            if (poDataList == null || poDataList.isEmpty()) {
//                System.out.println("Trying fallback query without customer join...");
//                try {
//                    poDataList = scopeDetailsRepository.findPODetailsWithoutCustomer(poNumber);
//                    System.out.println("Fallback query returned: " + poDataList.size() + " results");
//                } catch (Exception e) {
//                    System.err.println("Fallback query error: " + e.getMessage());
//                }
//            }
//            
//            // If both queries failed or returned empty
//            if (poDataList == null || poDataList.isEmpty()) {
//                System.err.println("ERROR: No data found for PO: " + poNumber);
//                throw new RuntimeException("PO not found in purchase_order table: " + poNumber);
//            }
//            
//            // Get the first result
//            Object[] poData = poDataList.get(0);
//            
//            // Validate data
//            if (poData.length < 5) {
//                System.err.println("ERROR: Query returned insufficient data. Length: " + poData.length);
//                throw new RuntimeException("Incomplete PO data for: " + poNumber);
//            }
//            
//            // Log retrieved data for debugging
//            System.out.println("PO Data retrieved:");
//            System.out.println("  [0] po_number: " + poData[0]);
//            System.out.println("  [1] po_type: " + poData[1]);
//            System.out.println("  [2] po_date: " + poData[2]);
//            System.out.println("  [3] customer_id: " + poData[3]);
//            System.out.println("  [4] customer_name: " + poData[4]);
//
//            // Create and populate ScopeMain entity
//            ScopeMain scopeMain = new ScopeMain();
//            scopeMain.setPoNumber(poData[0] != null ? poData[0].toString().trim() : poNumber);
//            scopeMain.setPoType(poData[1] != null ? poData[1].toString() : "project");
//            scopeMain.setPoDate(poData[2] != null ? convertToLocalDate(poData[2]) : LocalDate.now());
//            scopeMain.setCustomerId(poData[3] != null ? poData[3].toString() : "UNKNOWN");
//            scopeMain.setCustomerName(poData[4] != null ? poData[4].toString() : "Unknown Customer");
//
//            // Save to database
//            ScopeMain saved = scopeMainRepository.save(scopeMain);
//            System.out.println("=== ScopeMain created successfully with ID: " + saved.getId() + " ===");
//            
//            return saved;
//            
//        } catch (Exception e) {
//            System.err.println("=== ERROR in createScopeMainFromPO: " + e.getMessage() + " ===");
//            e.printStackTrace();
//            throw new RuntimeException("Error creating ScopeMain from PO: " + e.getMessage(), e);
//        }
//    }
//
//    /**
//     * Ensure ScopeMain exists for the given PO
//     */
//    private void ensureScopeMainExists(String poNumber) {
//        System.out.println("Checking if ScopeMain exists for PO: " + poNumber);
//        
//        if (!scopeMainRepository.existsByPoNumber(poNumber)) {
//            System.out.println("ScopeMain not found, creating new entry...");
//            createScopeMainFromPO(poNumber);
//        } else {
//            System.out.println("ScopeMain already exists");
//        }
//    }
//
//    /**
//     * Convert date object to LocalDate
//     */
//    private LocalDate convertToLocalDate(Object dateObj) {
//        if (dateObj == null) {
//            return null;
//        }
//        
//        try {
//            if (dateObj instanceof java.sql.Date) {
//                return ((java.sql.Date) dateObj).toLocalDate();
//            } else if (dateObj instanceof java.time.LocalDate) {
//                return (java.time.LocalDate) dateObj;
//            } else if (dateObj instanceof java.util.Date) {
//                return new java.sql.Date(((java.util.Date) dateObj).getTime()).toLocalDate();
//            } else if (dateObj instanceof java.sql.Timestamp) {
//                return ((java.sql.Timestamp) dateObj).toLocalDateTime().toLocalDate();
//            }
//            
//            System.err.println("Unknown date type: " + dateObj.getClass().getName());
//            return null;
//        } catch (Exception e) {
//            System.err.println("Error converting date: " + e.getMessage());
//            return null;
//        }
//    }
//
//    /**
//     * Convert ScopeMain entity to DTO
//     */
//    private ScopeMainDTO convertToMainDTO(ScopeMain main, List<ScopeDetails> details) {
//        ScopeMainDTO dto = new ScopeMainDTO();
//        dto.setId(main.getId());
//        dto.setPoNumber(main.getPoNumber());
//        dto.setPoType(main.getPoType());
//        dto.setPoDate(main.getPoDate());
//        dto.setCustomerId(main.getCustomerId());
//        dto.setCustomerName(main.getCustomerName());
//        dto.setCreatedAt(main.getCreatedAt());
//        dto.setUpdatedAt(main.getUpdatedAt());
//
//        if (details != null) {
//            dto.setScopeDetails(details.stream()
//                    .map(this::convertToDetailsDTO)
//                    .collect(Collectors.toList()));
//            dto.setTotalEntries(details.size());
//        }
//
//        return dto;
//    }
//
//    /**
//     * Convert ScopeDetails entity to DTO
//     */
//    private ScopeDetailsDTO convertToDetailsDTO(ScopeDetails detail) {
//        ScopeDetailsDTO dto = new ScopeDetailsDTO();
//        dto.setId(detail.getId());
//        dto.setPoNumber(detail.getPoNumber());
//        dto.setPdfFileName(detail.getPdfFileName());
//        dto.setPdfFilePath(detail.getPdfFilePath());
//        dto.setCommunicatedVia(detail.getCommunicatedVia());
//        dto.setInitiatedBy(detail.getInitiatedBy());
//        dto.setDate(detail.getDate());
//        dto.setCreatedAt(detail.getCreatedAt());
//        dto.setUpdatedAt(detail.getUpdatedAt());
//        return dto;
//    }
//}