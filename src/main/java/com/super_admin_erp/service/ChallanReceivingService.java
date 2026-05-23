package com.super_admin_erp.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.super_admin_erp.dto.ChallanConfirmationDTO;
import com.super_admin_erp.dto.SubmissionRequestDTO;
import com.super_admin_erp.dto.SubmissionResponseDTO;
import com.super_admin_erp.model.ChallanReceivingDetails;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.model.DeliveryChallanItem;
import com.super_admin_erp.model.ItemLocation;
import com.super_admin_erp.model.ItemLocationId;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockItemsService;
import com.super_admin_erp.repository.ChallanReceivingDetailsRepository;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.ItemLocationRepository;

@Service
public class ChallanReceivingService {
    
//    private final ChallanReceivingDetailsRepository receivingDetailsRepository;
//    
//    public ChallanReceivingService(ChallanReceivingDetailsRepository receivingDetailsRepository) {
//        this.receivingDetailsRepository = receivingDetailsRepository;
//    }
    
    
    
    private final ChallanReceivingDetailsRepository receivingDetailsRepository;
    private final DeliveryChallanRepository deliveryChallanRepository;
    private final ItemLocationRepository itemLocationRepository;

    public ChallanReceivingService(ChallanReceivingDetailsRepository receivingDetailsRepository,
                                   DeliveryChallanRepository deliveryChallanRepository,
                                   ItemLocationRepository itemLocationRepository) {
        this.receivingDetailsRepository = receivingDetailsRepository;
        this.deliveryChallanRepository = deliveryChallanRepository;
        this.itemLocationRepository = itemLocationRepository;
    }
    
    
    /**
     * Save delivery challan receiving details from frontend payload
     */
//    @Transactional
//    public SubmissionResponseDTO saveReceivingDetails(SubmissionRequestDTO requestDTO) {
//        List<String> errors = new ArrayList<>();
//        int savedCount = 0;
//        
//        try {
//            System.out.println("Processing submission for customer: " + requestDTO.getCustomerName());
//            System.out.println("Number of challans to process: " + requestDTO.getChallans().size());
//            
//            // Validate request
//            if (requestDTO.getCustomerId() == null || requestDTO.getCustomerId().trim().isEmpty()) {
//                throw new IllegalArgumentException("Customer ID cannot be null or empty");
//            }
//            
//            if (requestDTO.getChallans() == null || requestDTO.getChallans().isEmpty()) {
//                throw new IllegalArgumentException("Challans list cannot be null or empty");
//            }
//            
//            // Process each challan
//            for (ChallanConfirmationDTO challanDTO : requestDTO.getChallans()) {
//                try {
//                    // Validate individual challan data
//                    if (challanDTO.getChallanNo() == null || challanDTO.getChallanNo().trim().isEmpty()) {
//                        errors.add("Challan number cannot be empty");
//                        continue;
//                    }
//                    
//                    // FIXED: Relaxed validation - either receivingName OR designation is sufficient
//                    boolean hasReceivingName = challanDTO.getReceivingName() != null && 
//                                             !challanDTO.getReceivingName().trim().isEmpty();
//                    boolean hasDesignation = challanDTO.getDesignation() != null && 
//                                           !challanDTO.getDesignation().trim().isEmpty();
//                    
//                    if (!hasReceivingName && !hasDesignation) {
//                        errors.add("Either receiving name or designation must be provided for challan: " + 
//                                  challanDTO.getChallanNo());
//                        continue;
//                    }
//                    
//                    if (challanDTO.getReceivingDate() == null || challanDTO.getReceivingDate().trim().isEmpty()) {
//                        errors.add("Receiving date cannot be empty for challan: " + challanDTO.getChallanNo());
//                        continue;
//                    }
//                    
//                    // Check if receiving details already exist for this challan
//                    ChallanReceivingDetails existing = receivingDetailsRepository.findByChallanNo(challanDTO.getChallanNo());
//                    
//                    ChallanReceivingDetails receivingDetails;
//                    if (existing != null) {
//                        // Update existing record
//                        receivingDetails = existing;
//                        System.out.println("Updating existing receiving details for challan: " + challanDTO.getChallanNo());
//                    } else {
//                        // Create new record
//                        receivingDetails = new ChallanReceivingDetails();
//                        receivingDetails.setCustomerId(requestDTO.getCustomerId());
//                        receivingDetails.setCustomerName(requestDTO.getCustomerName());
//                        receivingDetails.setChallanNo(challanDTO.getChallanNo());
//                        System.out.println("Creating new receiving details for challan: " + challanDTO.getChallanNo());
//                    }
//                    
//                    // FIXED: Set fields allowing null/empty values (handle both cases)
//                    receivingDetails.setReceivingName(
//                        hasReceivingName ? challanDTO.getReceivingName().trim() : null
//                    );
//                    receivingDetails.setDesignation(
//                        hasDesignation ? challanDTO.getDesignation().trim() : null
//                    );
//                    receivingDetails.setReceivingDate(parseDate(challanDTO.getReceivingDate()));
//                    
//                    // Set document filename if provided
//                    if (challanDTO.getDocumentFileName() != null && !challanDTO.getDocumentFileName().trim().isEmpty()) {
//                        receivingDetails.setDocumentFileName(challanDTO.getDocumentFileName().trim());
//                    }
//                    
//                    // Save to database
//                    ChallanReceivingDetails saved = receivingDetailsRepository.save(receivingDetails);
//                    savedCount++;
//                    
//                    System.out.println("Successfully saved receiving details for challan: " + challanDTO.getChallanNo() 
//                                     + " with ID: " + saved.getId());
//                    
//                } catch (Exception e) {
//                    String error = "Error processing challan " + challanDTO.getChallanNo() + ": " + e.getMessage();
//                    errors.add(error);
//                    System.err.println(error);
//                    e.printStackTrace();
//                }
//            }
//            
//            // Prepare response
//            SubmissionResponseDTO response = new SubmissionResponseDTO();
//            response.setSavedCount(savedCount);
//            
//            if (errors.isEmpty()) {
//                response.setSuccess(true);
//                response.setMessage("All delivery challan receiving details saved successfully. Total: " + savedCount);
//            } else {
//                response.setSuccess(savedCount > 0); // Partial success if some saved
//                response.setMessage("Processed " + savedCount + " receiving details with " + errors.size() + " errors.");
//                response.setErrors(errors);
//            }
//            
//            System.out.println("Submission processing completed. Saved: " + savedCount + ", Errors: " + errors.size());
//            return response;
//            
//        } catch (Exception e) {
//            System.err.println("Error in saveReceivingDetails: " + e.getMessage());
//            e.printStackTrace();
//            
//            SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
//            errorResponse.setSuccess(false);
//            errorResponse.setMessage("Failed to save delivery challan receiving details: " + e.getMessage());
//            errorResponse.setSavedCount(savedCount);
//            
//            return errorResponse;
//        }
//    } // FIXED: Proper closing brace for saveReceivingDetails method
    
    
    
    @Transactional
    public SubmissionResponseDTO saveReceivingDetails(SubmissionRequestDTO requestDTO) {

        List<String> errors = new ArrayList<>();
        int savedCount = 0;

        try {
            System.out.println("Processing submission for customer: " + requestDTO.getCustomerName());
            System.out.println("Number of challans to process: " + requestDTO.getChallans().size());

            // ---- Validate Request ----
            if (requestDTO.getCustomerId() == null || requestDTO.getCustomerId().trim().isEmpty()) {
                throw new IllegalArgumentException("Customer ID cannot be null or empty");
            }

            if (requestDTO.getChallans() == null || requestDTO.getChallans().isEmpty()) {
                throw new IllegalArgumentException("Challans list cannot be null or empty");
            }

            // ---- Process challans ----
            for (ChallanConfirmationDTO challanDTO : requestDTO.getChallans()) {
                try {

                    // ---- Basic validations ----
                    if (challanDTO.getChallanNo() == null || challanDTO.getChallanNo().trim().isEmpty()) {
                        errors.add("Challan number cannot be empty");
                        continue;
                    }

                    boolean hasReceivingName =
                            challanDTO.getReceivingName() != null && !challanDTO.getReceivingName().trim().isEmpty();
                    boolean hasDesignation =
                            challanDTO.getDesignation() != null && !challanDTO.getDesignation().trim().isEmpty();

                    if (!hasReceivingName && !hasDesignation) {
                        errors.add("Either receiving name or designation must be provided for challan: "
                                + challanDTO.getChallanNo());
                        continue;
                    }

                    if (challanDTO.getReceivingDate() == null || challanDTO.getReceivingDate().trim().isEmpty()) {
                        errors.add("Receiving date cannot be empty for challan: " + challanDTO.getChallanNo());
                        continue;
                    }

                    // ---- Create / Update Receiving Details ----
                    ChallanReceivingDetails existing =
                            receivingDetailsRepository.findByChallanNo(challanDTO.getChallanNo());

                    ChallanReceivingDetails receivingDetails = (existing != null)
                            ? existing
                            : new ChallanReceivingDetails();

                    if (existing == null) {
                        receivingDetails.setCustomerId(requestDTO.getCustomerId());
                        receivingDetails.setCustomerName(requestDTO.getCustomerName());
                        receivingDetails.setChallanNo(challanDTO.getChallanNo());
                    }

                    receivingDetails.setReceivingName(hasReceivingName ? challanDTO.getReceivingName().trim() : null);
                    receivingDetails.setDesignation(hasDesignation ? challanDTO.getDesignation().trim() : null);
                    receivingDetails.setReceivingDate(parseDate(challanDTO.getReceivingDate()));

                    if (challanDTO.getDocumentFileName() != null &&
                            !challanDTO.getDocumentFileName().trim().isEmpty()) {
                        receivingDetails.setDocumentFileName(challanDTO.getDocumentFileName().trim());
                    }

                    receivingDetailsRepository.save(receivingDetails);
                    savedCount++;

                    // ======================================================
                    //          ITEM LOCATION CREATION (UPDATED)
                    // ======================================================
                    try {
                        DeliveryChallan challan =
                                deliveryChallanRepository.findByChallanNo(challanDTO.getChallanNo());

                        if (challan == null) {
                            errors.add("DeliveryChallan not found for challan: " + challanDTO.getChallanNo());
                            continue;
                        }

                        CustomerOfficeMaster office = challan.getCustomerOffice();
                        if (office == null) {
                            errors.add("Customer office missing for challan: " + challanDTO.getChallanNo());
                            continue;
                        }

                        CustomerMaster customerMaster = office.getCustomerId();
                        List<DeliveryChallanItem> items = challan.getItems();

                        if (items == null || items.isEmpty()) {
                            errors.add("No items found for challan: " + challanDTO.getChallanNo());
                            continue;
                        }

                        List<ItemLocation> toSaveList = new ArrayList<>();

                        // ---- PROCESS EACH CHALLAN ITEM ----
                        for (DeliveryChallanItem item : items) {

                            Stock stock = item.getStock();
                            String itemType = stock.getItemType();  // Active, Passive, Software, Subscription

                            String poNumber = challan.getPoNumber().getPoNumber();
                            String stockIdStr = stock.getStockId().getStockId();

                            // ------------------------------------------------------------
                            // CASE 1: ACTIVE / PASSIVE → SERIAL NUMBERS
                            // ------------------------------------------------------------
                            if ("Active".equalsIgnoreCase(itemType) || "Passive".equalsIgnoreCase(itemType)) {

                                if (item.getSerialNo() == null || item.getSerialNo().trim().isEmpty()) continue;

                                String[] serials = item.getSerialNo().split(",");

                                for (String s : serials) {
                                    String cleanSerial = s.trim();
                                    if (cleanSerial.isEmpty()) continue;

                                    ItemLocation loc = new ItemLocation();
                                    loc.setId(new ItemLocationId(poNumber, stockIdStr, cleanSerial));
                                    loc.setStatus(null);
                                    loc.setItemType(itemType);
                                    loc.setCustomerMaster(customerMaster);
                                    loc.setCustomerOfficeMaster(office);

                                    // ⭐ REQUIRED INITIALIZATION
                                    loc.setWarrentyDate(null);
                                    loc.setInstallationDate(null);

                                    toSaveList.add(loc);
                                }
                            }

                            // ------------------------------------------------------------
                            // CASE 2: SOFTWARE / SUBSCRIPTION → LICENSE NUMBERS
                            // ------------------------------------------------------------
                            else if ("Software".equalsIgnoreCase(itemType) ||
                                     "Subscription".equalsIgnoreCase(itemType)) {

                                List<StockItemsService> serviceItems = stock.getServiceItems();

                                if (serviceItems == null || serviceItems.isEmpty()) {
                                    errors.add("No license numbers found for software/subscription item (stockId: " + stockIdStr + ")");
                                    continue;
                                }

                                for (StockItemsService serviceItem : serviceItems) {

                                    String licStr = serviceItem.getLicenseNo();
                                    if (licStr == null || licStr.trim().isEmpty()) continue;

                                    // Split license numbers by comma
                                    String[] licenseArray = licStr.split(",");

                                    for (String lic : licenseArray) {

                                        String cleanLic = lic.trim();
                                        if (cleanLic.isEmpty()) continue;

                                        ItemLocation loc = new ItemLocation();
                                        loc.setId(new ItemLocationId(poNumber, stockIdStr, cleanLic));
                                        loc.setStatus(null);
                                        loc.setItemType(itemType);   // NEW ✔
                                        loc.setCustomerMaster(customerMaster);
                                        loc.setCustomerOfficeMaster(office);

                                        toSaveList.add(loc);
                                    }
                                }
                            }
                        }

                        // ---- SAVE ITEMLOCATIONS ----
                        if (!toSaveList.isEmpty()) {
                            itemLocationRepository.saveAll(toSaveList);
                            System.out.println("ItemLocation created for challan: "
                                    + challanDTO.getChallanNo() + " | rows: " + toSaveList.size());
                        }

                    } catch (Exception ex) {
                        errors.add("Error creating ItemLocation for challan "
                                + challanDTO.getChallanNo() + ": " + ex.getMessage());
                        ex.printStackTrace();
                    }

                } catch (Exception e) {
                    errors.add("Error processing challan " + challanDTO.getChallanNo() + ": " + e.getMessage());
                    e.printStackTrace();
                }
            }

            // ---- Build response ----
            SubmissionResponseDTO response = new SubmissionResponseDTO();
            response.setSavedCount(savedCount);

            if (errors.isEmpty()) {
                response.setSuccess(true);
                response.setMessage("All delivery challan receiving details saved successfully. Total: " + savedCount);
            } else {
                response.setSuccess(savedCount > 0);
                response.setMessage("Processed " + savedCount + " receiving details with " + errors.size() + " errors.");
                response.setErrors(errors);
            }

            return response;

        } catch (Exception e) {
            SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
            errorResponse.setSuccess(false);
            errorResponse.setMessage("Failed to save delivery challan receiving details: " + e.getMessage());
            errorResponse.setSavedCount(savedCount);
            return errorResponse;
        }
    }

 // FIXED: Proper closing brace for saveReceivingDetails method
    
    
    /**
     * Parse date string to LocalDate - handles multiple formats
     */
    private LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            throw new IllegalArgumentException("Date string cannot be null or empty");
        }
        
        dateStr = dateStr.trim();
        
        try {
            // Try ISO format first (yyyy-MM-dd) - most common from frontend
            if (dateStr.matches("\\d{4}-\\d{2}-\\d{2}")) {
                return LocalDate.parse(dateStr);
            }
            
            // Try dd/MM/yyyy format
            if (dateStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                return LocalDate.parse(dateStr, formatter);
            }
            
            // Try MM/dd/yyyy format
            if (dateStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                return LocalDate.parse(dateStr, formatter);
            }
            
            // Try dd-MM-yyyy format
            if (dateStr.matches("\\d{2}-\\d{2}-\\d{4}")) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                return LocalDate.parse(dateStr, formatter);
            }
            
            // If no format matches, try default parsing
            return LocalDate.parse(dateStr);
            
        } catch (DateTimeParseException e) {
            System.err.println("Error parsing date: " + dateStr + " - " + e.getMessage());
            throw new RuntimeException("Invalid date format: " + dateStr + 
                                     ". Expected formats: yyyy-MM-dd, dd/MM/yyyy, MM/dd/yyyy, dd-MM-yyyy");
        }
    }
    
    /**
     * Get all receiving details for a customer
     */
    public List<ChallanReceivingDetails> getReceivingDetailsByCustomer(String customerId) {
        try {
            return receivingDetailsRepository.findReceivingDetailsByCustomerIdOrderByDate(customerId);
        } catch (Exception e) {
            System.err.println("Error fetching receiving details for customer " + customerId + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    /**
     * Check if receiving details exist for a challan
     */
    public boolean isReceivingDetailsExist(String challanNo) {
        try {
            return receivingDetailsRepository.existsByChallanNo(challanNo);
        } catch (Exception e) {
            System.err.println("Error checking existence for challan " + challanNo + ": " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get receiving details by challan number
     */
    public ChallanReceivingDetails getReceivingDetailsByChallan(String challanNo) {
        try {
            return receivingDetailsRepository.findByChallanNo(challanNo);
        } catch (Exception e) {
            System.err.println("Error fetching receiving details for challan " + challanNo + ": " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Get all receiving details
     */
    public List<ChallanReceivingDetails> getAllReceivingDetails() {
        try {
            return receivingDetailsRepository.findAllOrderByCreatedAtDesc();
        } catch (Exception e) {
            System.err.println("Error fetching all receiving details: " + e.getMessage());
            return new ArrayList<>();
        }
    }
    
    /**
     * Delete receiving details by challan number
     */
    @Transactional
    public boolean deleteReceivingDetailsByChallan(String challanNo) {
        try {
            ChallanReceivingDetails details = receivingDetailsRepository.findByChallanNo(challanNo);
            if (details != null) {
                receivingDetailsRepository.delete(details);
                System.out.println("Deleted receiving details for challan: " + challanNo);
                return true;
            } else {
                System.out.println("No receiving details found for challan: " + challanNo);
                return false;
            }
        } catch (Exception e) {
            System.err.println("Error deleting receiving details for challan " + challanNo + ": " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Get count of receiving details by customer
     */
    public long getCountByCustomer(String customerId) {
        try {
            return receivingDetailsRepository.countByCustomerId(customerId);
        } catch (Exception e) {
            System.err.println("Error getting count for customer " + customerId + ": " + e.getMessage());
            return 0;
        }
    }
} // FIXED: Proper closing brace for the class





//private void createInitialItemLocationRecords(DeliveryChallan challan) {
//    if (challan == null || challan.getItems() == null || challan.getItems().isEmpty()) {
//        return; 
//    }
//
//    // --- 1. DETERMINE FINAL LOCATION/CUSTOMER DETAILS ---
//    String poId = challan.getPoNumber().getPoNumber();
//    String challanId = challan.getChallanNo();
//
//    String address1 = null;
//    String address2 = null;
//    String state = null;
//    String district = null;
//    String pinCode = null;
//    Long contact = null;
//    
//    CustomerOfficeMaster customerOfficeMaster = null; 
//    
//    // Logic to determine address and customerOfficeMaster entity
//    if (challan.getDeliveryType().equalsIgnoreCase("Other Address")) {
//        // Case 1: Other Address
//        address1 = challan.getAddress1();
//        address2 = challan.getAddress2();
//        state = challan.getState();
//        district = challan.getDistrict();
//        pinCode = challan.getPincode(); 
//        
//    } else {
//        // Case 2/3: Customer Office or Customer Master address
//        
//        if (challan.getPoNumber().getCustomerOfficeId() != null) {
//            // Case 2: Customer Office Address
//            customerOfficeMaster = challan.getPoNumber().getCustomerOfficeId();
//            
//            district = customerOfficeMaster.getOfficeDistrict();
//            address1 = customerOfficeMaster.getOfficeAddress1();
//            address2 = customerOfficeMaster.getOfficeAddress2();
//            state = customerOfficeMaster.getOfficeState();
//            pinCode = String.valueOf(customerOfficeMaster.getOfficePincode()); 
//            contact = customerOfficeMaster.getOfficerContact();
//            
//        } else {
//            // Case 3: Customer Master Address
//            CustomerMaster customer = challan.getPoNumber().getCustomer();
//            
//            district = customer.getCustomerDistrict();
//            address1 = customer.getCustomerAddress1();
//            address2 = customer.getCustomerAddress2();
//            state = customer.getCustomerState();
//            pinCode = String.valueOf(customer.getCustomerPincode());
//            contact = customer.getCustomerContact();
//        }
//    }
//    
//    // --- 2. ITERATE ITEMS, SPLIT SERIALS, AND SAVE INDIVIDUAL ItemLocation RECORDS ---
//    List<ItemLocation> entitiesToSave = new ArrayList<>();
//    
//    // Set to track unique combinations of (Stock ID + Serial No.) to prevent duplicate primary keys
//    Set<String> processedSerials = new HashSet<>(); 
//
//    for (DeliveryChallanItem dcItem : challan.getItems()) {
//        
//        // Ensure we have a GPO product ID and Serial Numbers to proceed
//        if (dcItem.getItemIdGpo() == null || dcItem.getSerialNo() == null || dcItem.getSerialNo().trim().isEmpty()) {
//            continue;
//        }
//
//        // Fetch the Stock entity to get the Stock ID for the composite key
//        Stock stock = stockRepository.findByItemIdGpo(dcItem.getItemIdGpo()).orElse(null);
//        if (stock == null) continue;
//        String stockId = stock.getStockId();
//        
//        // CRITICAL FIX: Split the aggregated serial number string from the Challan Item
//        // Splits by comma, followed by zero or more spaces.
//        String[] serialArray = dcItem.getSerialNo().split(",\\s*");
//
//        for (String serial : serialArray) {
//            String trimmedSerial = serial.trim();
//            if (trimmedSerial.isEmpty()) continue; 
//            
//            // Create a unique key for tracking duplicates
//            String uniqueKey = stockId + "-" + trimmedSerial;
//            
//            // 🎯 Check for duplicates before attempting to save
//            if (processedSerials.contains(uniqueKey)) {
//                // Log/handle the duplicate if necessary and skip to the next serial
//                continue; 
//            }
//            
//            // Mark this combination as processed
//            processedSerials.add(uniqueKey);
//            
//            // Create the composite key for ItemLocation (PO ID, Stock ID, Challan ID, Serial No.)
//            ItemLocationId id = new ItemLocationId(
//                poId,
//                stockId, // This repeats for all serials under this DC item
//                challanId, // This repeats for all serials under this DC item
//                trimmedSerial // This is the unique identifier
//            );
//            
//            ItemLocation location = new ItemLocation();
//            location.setId(id);
//            
//            // Map Core Item Details
//            location.setItemDescription(dcItem.getDescription());
//            
//            // Map Location Details (These will repeat for all split rows)
//            location.setAddressLine1(address1);
//            location.setAddressLine2(address2);
//            location.setState(state);
//            location.setDistrict(district);
//            location.setPinCode(pinCode); 
//            location.setContact(contact);
//            
//            // Map Customer Office FK (This will repeat for all split rows)
//            location.setCustomerOfficeMaster(customerOfficeMaster);
//            
//            // Map Status Flags
//            location.setSaved(false);       
//            location.setAllocated(false);  
//            
//            entitiesToSave.add(location);
//        }
//    }
//    
//    // --- 3. Save all new ItemLocation entities in bulk ---
//    itemLocationRepository.saveAll(entitiesToSave);
//}



//package com.super_admin_erp.service;
//
//import com.super_admin_erp.dto.ChallanConfirmationDTO;
//import com.super_admin_erp.dto.SubmissionRequestDTO;
//import com.super_admin_erp.dto.SubmissionResponseDTO;
//import com.super_admin_erp.model.ChallanReceivingDetails;
//import com.super_admin_erp.repository.ChallanReceivingDetailsRepository;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//import java.time.format.DateTimeParseException;
//import java.util.ArrayList;
//import java.util.List;
//
//@Service
//public class ChallanReceivingService {
//    
//    private final ChallanReceivingDetailsRepository receivingDetailsRepository;
//    
//    public ChallanReceivingService(ChallanReceivingDetailsRepository receivingDetailsRepository) {
//        this.receivingDetailsRepository = receivingDetailsRepository;
//    }
//    
//    /**
//     * Save delivery challan receiving details from frontend payload
//     */
//    @Transactional
//    public SubmissionResponseDTO saveReceivingDetails(SubmissionRequestDTO requestDTO) {
//        List<String> errors = new ArrayList<>();
//        int savedCount = 0;
//        
//        try {
//            System.out.println("Processing submission for customer: " + requestDTO.getCustomerName());
//            System.out.println("Number of challans to process: " + requestDTO.getChallans().size());
//            
//            // Validate request
//            if (requestDTO.getCustomerId() == null || requestDTO.getCustomerId().trim().isEmpty()) {
//                throw new IllegalArgumentException("Customer ID cannot be null or empty");
//            }
//            
//            if (requestDTO.getChallans() == null || requestDTO.getChallans().isEmpty()) {
//                throw new IllegalArgumentException("Challans list cannot be null or empty");
//            }
//            
//            // Process each challan
//            for (ChallanConfirmationDTO challanDTO : requestDTO.getChallans()) {
//                try {
//                    // Validate individual challan data
//                    if (challanDTO.getChallanNo() == null || challanDTO.getChallanNo().trim().isEmpty()) {
//                        errors.add("Challan number cannot be empty");
//                        continue;
//                    }
//                    
//                    if (challanDTO.getReceivingName() == null || challanDTO.getReceivingName().trim().isEmpty()) {
//                        errors.add("Receiving name cannot be empty for challan: " + challanDTO.getChallanNo());
//                        continue;
//                    }
//                    
//                    if (challanDTO.getDesignation() == null || challanDTO.getDesignation().trim().isEmpty()) {
//                        errors.add("Designation cannot be empty for challan: " + challanDTO.getChallanNo());
//                        continue;
//                    }
//                    
//                    if (challanDTO.getReceivingDate() == null || challanDTO.getReceivingDate().trim().isEmpty()) {
//                        errors.add("Receiving date cannot be empty for challan: " + challanDTO.getChallanNo());
//                        continue;
//                    }
//                    
//                    // Check if receiving details already exist for this challan
//                    ChallanReceivingDetails existing = receivingDetailsRepository.findByChallanNo(challanDTO.getChallanNo());
//                    
//                    ChallanReceivingDetails receivingDetails;
//                    if (existing != null) {
//                        // Update existing record
//                        receivingDetails = existing;
//                        System.out.println("Updating existing receiving details for challan: " + challanDTO.getChallanNo());
//                    } else {
//                        // Create new record
//                        receivingDetails = new ChallanReceivingDetails();
//                        receivingDetails.setCustomerId(requestDTO.getCustomerId());
//                        receivingDetails.setCustomerName(requestDTO.getCustomerName());
//                        receivingDetails.setChallanNo(challanDTO.getChallanNo());
//                        System.out.println("Creating new receiving details for challan: " + challanDTO.getChallanNo());
//                    }
//                    
//                    // Set/Update the fields
//                    receivingDetails.setReceivingName(challanDTO.getReceivingName().trim());
//                    receivingDetails.setDesignation(challanDTO.getDesignation().trim());
//                    receivingDetails.setReceivingDate(parseDate(challanDTO.getReceivingDate()));
//                    
//                    // Set document filename if provided
//                    if (challanDTO.getDocumentFileName() != null && !challanDTO.getDocumentFileName().trim().isEmpty()) {
//                        receivingDetails.setDocumentFileName(challanDTO.getDocumentFileName().trim());
//                    }
//                    
//                    // Save to database
//                    ChallanReceivingDetails saved = receivingDetailsRepository.save(receivingDetails);
//                    savedCount++;
//                    
//                    System.out.println("Successfully saved receiving details for challan: " + challanDTO.getChallanNo() 
//                                     + " with ID: " + saved.getId());
//                    
//                } catch (Exception e) {
//                    String error = "Error processing challan " + challanDTO.getChallanNo() + ": " + e.getMessage();
//                    errors.add(error);
//                    System.err.println(error);
//                    e.printStackTrace();
//                }
//            }
//            
//            // Prepare response
//            SubmissionResponseDTO response = new SubmissionResponseDTO();
//            response.setSavedCount(savedCount);
//            
//            if (errors.isEmpty()) {
//                response.setSuccess(true);
//                response.setMessage("All delivery challan receiving details saved successfully. Total: " + savedCount);
//            } else {
//                response.setSuccess(savedCount > 0); // Partial success if some saved
//                response.setMessage("Processed " + savedCount + " receiving details with " + errors.size() + " errors.");
//                response.setErrors(errors);
//            }
//            
//            System.out.println("Submission processing completed. Saved: " + savedCount + ", Errors: " + errors.size());
//            return response;
//            
//        } catch (Exception e) {
//            System.err.println("Error in saveReceivingDetails: " + e.getMessage());
//            e.printStackTrace();
//            
//            SubmissionResponseDTO errorResponse = new SubmissionResponseDTO();
//            errorResponse.setSuccess(false);
//            errorResponse.setMessage("Failed to save delivery challan receiving details: " + e.getMessage());
//            errorResponse.setSavedCount(savedCount);
//            
//            return errorResponse;
//        }
//    }
//    
//    /**
//     * Parse date string to LocalDate - handles multiple formats
//     */
//    private LocalDate parseDate(String dateStr) {
//        if (dateStr == null || dateStr.trim().isEmpty()) {
//            throw new IllegalArgumentException("Date string cannot be null or empty");
//        }
//        
//        dateStr = dateStr.trim();
//        
//        try {
//            // Try ISO format first (yyyy-MM-dd) - most common from frontend
//            if (dateStr.matches("\\d{4}-\\d{2}-\\d{2}")) {
//                return LocalDate.parse(dateStr);
//            }
//            
//            // Try dd/MM/yyyy format
//            if (dateStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//                return LocalDate.parse(dateStr, formatter);
//            }
//            
//            // Try MM/dd/yyyy format
//            if (dateStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
//                return LocalDate.parse(dateStr, formatter);
//            }
//            
//            // Try dd-MM-yyyy format
//            if (dateStr.matches("\\d{2}-\\d{2}-\\d{4}")) {
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
//                return LocalDate.parse(dateStr, formatter);
//            }
//            
//            // If no format matches, try default parsing
//            return LocalDate.parse(dateStr);
//            
//        } catch (DateTimeParseException e) {
//            System.err.println("Error parsing date: " + dateStr + " - " + e.getMessage());
//            throw new RuntimeException("Invalid date format: " + dateStr + 
//                                     ". Expected formats: yyyy-MM-dd, dd/MM/yyyy, MM/dd/yyyy, dd-MM-yyyy");
//        }
//    }
//    
//    /**
//     * Get all receiving details for a customer
//     */
//    public List<ChallanReceivingDetails> getReceivingDetailsByCustomer(String customerId) {
//        try {
//            return receivingDetailsRepository.findReceivingDetailsByCustomerIdOrderByDate(customerId);
//        } catch (Exception e) {
//            System.err.println("Error fetching receiving details for customer " + customerId + ": " + e.getMessage());
//            return new ArrayList<>();
//        }
//    }
//    
//    /**
//     * Check if receiving details exist for a challan
//     */
//    public boolean isReceivingDetailsExist(String challanNo) {
//        try {
//            return receivingDetailsRepository.existsByChallanNo(challanNo);
//        } catch (Exception e) {
//            System.err.println("Error checking existence for challan " + challanNo + ": " + e.getMessage());
//            return false;
//        }
//    }
//    
//    /**
//     * Get receiving details by challan number
//     */
//    public ChallanReceivingDetails getReceivingDetailsByChallan(String challanNo) {
//        try {
//            return receivingDetailsRepository.findByChallanNo(challanNo);
//        } catch (Exception e) {
//            System.err.println("Error fetching receiving details for challan " + challanNo + ": " + e.getMessage());
//            return null;
//        }
//    }
//    
//    /**
//     * Get all receiving details
//     */
//    public List<ChallanReceivingDetails> getAllReceivingDetails() {
//        try {
//            return receivingDetailsRepository.findAllOrderByCreatedAtDesc();
//        } catch (Exception e) {
//            System.err.println("Error fetching all receiving details: " + e.getMessage());
//            return new ArrayList<>();
//        }
//    }
//    
//    /**
//     * Delete receiving details by challan number
//     */
//    @Transactional
//    public boolean deleteReceivingDetailsByChallan(String challanNo) {
//        try {
//            ChallanReceivingDetails details = receivingDetailsRepository.findByChallanNo(challanNo);
//            if (details != null) {
//                receivingDetailsRepository.delete(details);
//                System.out.println("Deleted receiving details for challan: " + challanNo);
//                return true;
//            } else {
//                System.out.println("No receiving details found for challan: " + challanNo);
//                return false;
//            }
//        } catch (Exception e) {
//            System.err.println("Error deleting receiving details for challan " + challanNo + ": " + e.getMessage());
//            return false;
//        }
//    }
//    
//    /**
//     * Get count of receiving details by customer
//     */
//    public long getCountByCustomer(String customerId) {
//        try {
//            return receivingDetailsRepository.countByCustomerId(customerId);
//        } catch (Exception e) {
//            System.err.println("Error getting count for customer " + customerId + ": " + e.getMessage());
//            return 0;
//        }
//    }
//}