////package com.super_admin_erp.service;
////
////import com.super_admin_erp.dto.AvailableTaskDto;
////import com.super_admin_erp.dto.ItemLocationRequestDto;
////import com.super_admin_erp.dto.SerialsDetailDto;
////import com.super_admin_erp.dto.TaskAssignmentRequestDto; // 🎯 NEW IMPORT
////import com.super_admin_erp.model.CustomerOfficeMaster;
////import com.super_admin_erp.model.ItemEngineerAssignment; // 🎯 NEW IMPORT
////import com.super_admin_erp.model.ItemEngineerAssignmentId; // 🎯 NEW IMPORT
////import com.super_admin_erp.model.ItemLocation;
////import com.super_admin_erp.model.ItemLocationId;
////import com.super_admin_erp.repository.CustomerOfficeMasterRepository;
////import com.super_admin_erp.repository.ItemEngineerAssignmentRepository; // 🎯 NEW IMPORT
////import com.super_admin_erp.repository.ItemLocationRepository;
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.stereotype.Service;
////import org.springframework.transaction.annotation.Transactional;
////
////import java.util.ArrayList;
////import java.util.List;
////import java.util.Optional;
////import java.util.stream.Collectors;
////
////@Service
////public class ItemLocationService {
////
////    @Autowired
////    private ItemLocationRepository itemLocationRepository;
////    
////    @Autowired
////    private CustomerOfficeMasterRepository customerOfficeMasterRepository;
////
////    @Autowired
////    private ItemEngineerAssignmentRepository itemEngineerAssignmentRepository; // 🎯 NEW REPOSITORY INJECTION
////
////    // =========================================================================
////    // LOCATION ENTRY METHODS (No change needed, retained for context)
////    // =========================================================================
////    // ... saveUpdatedLocation and saveUpdatedLocationOrignal methods remain the same ...
////
////    @Transactional
////    public void saveUpdatedLocation(ItemLocationRequestDto dto) {
////        // ... (existing logic for saving/updating ItemLocation details) ...
////        if (dto.getItems() == null || dto.getItems().isEmpty()) {
////            throw new IllegalArgumentException("Selected items list is empty or null.");
////        }
////
////        List<ItemLocation> entities = new ArrayList<>();
////        
////        System.out.println("dto.getItem lenghth" + dto.getItems().size());
////
////        for (ItemLocationRequestDto.ItemLocationItemsDto item : dto.getItems()) {
////
////            if (dto.getPurchaseOrderId() == null || dto.getChallanId() == null || 
////                item.getStockId() == null || item.getSerialNo() == null) {
////                
////                throw new IllegalArgumentException(
////                    "Cannot save item: Required ID field (PO, Challan, StockID, or SerialNo) is missing for item " + item.getDescription()
////                );
////            }
////            
////            ItemLocationId id = new ItemLocationId(
////                dto.getPurchaseOrderId(),
////                item.getStockId(),
////                dto.getChallanId(),
////                item.getSerialNo()
////            );
////
////            // OPTIMIZATION: Check if item already exists before creating new one
////            Optional<ItemLocation> existingLocation = itemLocationRepository.findById(id);
////            ItemLocation location = existingLocation.orElseGet(ItemLocation::new);
////
////            location.setId(id);
////
////            // Map base fields
////            location.setItemDescription(item.getDescription());
////            location.setSerialNumber(item.getSerialNo());
////            location.setSaved(true);
////
////
////            // Core Logic: Handle address based on customerOfficeId
////            if (item.getCustomerOfficeId() != null) {
////                Optional<CustomerOfficeMaster> optionalOffice = 
////                    customerOfficeMasterRepository.findById(item.getCustomerOfficeId());
////
////                if (optionalOffice.isPresent()) {
////                    CustomerOfficeMaster office = optionalOffice.get();
////                    
////                    location.setCustomerOfficeMaster(office);
////                    
////                    location.setAddressLine1(office.getOfficeAddress1());
////                    location.setAddressLine2(office.getOfficeAddress2());
////                    location.setState(office.getOfficeState());
////                    location.setDistrict(office.getOfficeDistrict());
////                    
////                    location.setPinCode(office.getOfficePincode() != null ? String.valueOf(office.getOfficePincode()) : null);
////                    
////                    location.setContact(office.getOfficerContact());
////                    
////                } else {
////                    throw new IllegalArgumentException("Customer Office ID " + item.getCustomerOfficeId() + " not found in Master table.");
////                }
////                
////            } else {
////                // FALLBACK: Use direct address fields from DTO
////                location.setAddressLine1(item.getAddress1());
////                location.setAddressLine2(item.getAddress2());
////                location.setState(item.getState());
////                location.setDistrict(item.getDistrict());
////                location.setPinCode(item.getPinCode());
////
////                if (item.getContact() != null && !item.getContact().trim().isEmpty()) {
////                    try {
////                        location.setContact(Long.valueOf(item.getContact().trim()));
////                    } catch (NumberFormatException e) {
////                        throw new IllegalArgumentException("Invalid contact number for item: " + item.getDescription());
////                    }
////                } else {
////                    location.setContact(null);
////                }
////            }
////
////            entities.add(location);
////        }
////        
////        itemLocationRepository.saveAll(entities);
////    }
////
////    @Transactional
////    public void saveUpdatedLocationOrignal(ItemLocationRequestDto dto) {
////        // ... (existing logic, also needs ID creation and findById for robustness) ...
////        if (dto.getItems() == null || dto.getItems().isEmpty()) {
////            throw new IllegalArgumentException("Selected items list is empty or null.");
////        }
////
////        List<ItemLocation> entities = new ArrayList<>();
////
////        for (ItemLocationRequestDto.ItemLocationItemsDto item : dto.getItems()) {
////            // FIX: Populate ItemLocationId before setting the ID
////            ItemLocationId id = new ItemLocationId(
////                dto.getPurchaseOrderId(),
////                item.getStockId(),
////                dto.getChallanId(),
////                item.getSerialNo()
////            );
////
////            // OPTIMIZATION: Check if item already exists before creating new one
////            Optional<ItemLocation> existingLocation = itemLocationRepository.findById(id);
////            ItemLocation location = existingLocation.orElseGet(ItemLocation::new);
////            
////            location.setId(id);
////            
////            location.setItemDescription(item.getDescription());
////            location.setSerialNumber(item.getSerialNo());
////
////            // ... (Address, Contact, CustomerOfficeMaster logic remains the same) ...
////            location.setAddressLine1(item.getAddress1());
////            location.setAddressLine2(item.getAddress2());
////            location.setState(item.getState());
////            location.setDistrict(item.getDistrict());
////            location.setPinCode(item.getPinCode());
////            try {
////                location.setContact(Long.parseLong(item.getContact()));
////            } catch (NumberFormatException e) {
////                throw new IllegalArgumentException("Invalid contact number for item: " + item.getSerialNo());
////            }
////            
////            CustomerOfficeMaster coM = null;
////            if(item.getCustomerOfficeId() != null && !item.getCustomerOfficeId().trim().isEmpty()) {
////                coM = customerOfficeMasterRepository.findById(item.getCustomerOfficeId()).orElse(null);
////            }
////            location.setCustomerOfficeMaster(coM);
////            
////            location.setSaved(true);
////            entities.add(location);
////        }
////
////        itemLocationRepository.saveAll(entities);
////    }
////    
////    // =========================================================================
////    // NEW CORE METHOD: TASK ASSIGNMENT (Many-to-Many Implementation)
////    // =========================================================================
////
////    @Transactional
////    public void assignTaskToEngineers(TaskAssignmentRequestDto assignmentDto) {
////        if (assignmentDto.getItemsToAssignKeys() == null || assignmentDto.getItemsToAssignKeys().isEmpty() ||
////            assignmentDto.getEngineerIds() == null || assignmentDto.getEngineerIds().isEmpty()) {
////            throw new IllegalArgumentException("Items to assign and Engineers list cannot be empty.");
////        }
////
////        List<ItemEngineerAssignment> newAssignments = new ArrayList<>();
////        
////        // 1. ITERATE through every item (serial number, identified by composite key)
////        for (ItemLocationId itemKey : assignmentDto.getItemsToAssignKeys()) {
////            
////            // 2. Fetch the ItemLocation entity once
////            ItemLocation itemLocation = itemLocationRepository.findById(itemKey)
////                .orElseThrow(() -> new IllegalStateException("Item with key " + itemKey + " not found."));
////
////            // 3. ITERATE through every assigned engineer
////            for (String engineerId : assignmentDto.getEngineerIds()) {
////                
////                // A. Build the Composite ID for the assignment record
////                ItemEngineerAssignmentId assignmentId = new ItemEngineerAssignmentId(
////                    itemKey.getPurchaseOrderId(),
////                    itemKey.getStockId(),
////                    itemKey.getChallanId(),
////                    itemKey.getSerialNumber(),
////                    engineerId // The unique part of the assignment key
////                );
////                
////                // B. Create the ItemEngineerAssignment entity
////                ItemEngineerAssignment assignment = new ItemEngineerAssignment();
////                assignment.setId(assignmentId);
////                
////                // C. Set the ManyToOne relationship
////                assignment.setItemLocation(itemLocation);
////                
////                // D. Set the task-specific fields from the DTO
////                assignment.setFromDate(assignmentDto.getFromDate());
////                assignment.setToDate(assignmentDto.getToDate());
////                assignment.setStatus(assignmentDto.getStatus());
////                assignment.setNotes("Assigned by Admin on " + assignmentDto.getFromDate()); // Initial notes
////                assignment.setAllocated(true);
////
////                newAssignments.add(assignment);
////            }
////
////            // 4. Update the isAllocated flag on the original ItemLocation record
////            // Since this is a @Transactional method, we can update the managed entity
////            // OR use the repository method for a direct update
////            itemLocationRepository.updateIsAllocatedFlag(itemKey); 
////        }
////
////        // 5. Save all the new assignment records in a batch
////        itemEngineerAssignmentRepository.saveAll(newAssignments);
////    }
////
////    // =========================================================================
////    // ALLOCATION READ METHODS (Kept from last step, no change needed)
////    // =========================================================================
////
////    @Transactional(readOnly = true)
////    public List<AvailableTaskDto> getAvailableTasksForAllocationPage() {
////        return itemLocationRepository.findAvailableTasksGroupedByLocation();
////    }
////        
//// // File: EngineerAllocationService.java (or whichever service holds this method)
////
//// // File: EngineerAllocationService.java
////
////    @Transactional(readOnly = true)
////    public SerialsDetailDto getSerialsForSelectedTask(AvailableTaskDto taskDto) {
////        
////        // 1. Validation and Normalization for ALL Required Grouping Keys
////        // 🎯 CRITICAL FIX: Replace PinCode validation with AddressLine1 and AddressLine2
////        if (taskDto.getPoNumber() == null || taskDto.getItemId() == null || taskDto.getChallanId() == null ||
////            taskDto.getDistrict() == null || taskDto.getAddressLine1() == null || taskDto.getAddressLine2() == null) {  
////            throw new IllegalArgumentException("Task grouping keys (PO, Item ID, Challan ID, District, Address Line 1, Address Line 2) cannot be null.");
////        }
////        
////        String normalizedPo = taskDto.getPoNumber().trim();
////        String normalizedItemId = taskDto.getItemId().trim();
////        String normalizedChallanId = taskDto.getChallanId().trim();
////        String normalizedDistrict = taskDto.getDistrict().trim();
////        // 🎯 NEW: Address Grouping Keys
////        String normalizedAddressLine1 = taskDto.getAddressLine1().trim(); 
////        String normalizedAddressLine2 = taskDto.getAddressLine2().trim(); 
////        
////        // 2. Execute the 6-parameter query to find UNALLOCATED serials
////        // NOTE: This assumes the ItemLocationRepository query method is updated.
////        List<ItemLocation> rawSerials = itemLocationRepository.findUnallocatedSerialsByTaskDetailsMinimal(
////            normalizedPo,
////            normalizedItemId,
////            normalizedChallanId,
////            normalizedDistrict,
////            normalizedAddressLine1,  // 🎯 NEW: Pass Address Line 1
////            normalizedAddressLine2   // 🎯 NEW: Pass Address Line 2
////        );
////
////        // 3. Prepare the result DTO (SerialsDetailDto)
////        SerialsDetailDto resultDto = new SerialsDetailDto();
////        
////        // Copy all location/grouping details from the Task DTO (consistent data)
////        resultDto.setPoNumber(taskDto.getPoNumber());
////        resultDto.setChallanId(taskDto.getChallanId());
////        resultDto.setDistrict(taskDto.getDistrict());
////        resultDto.setState(taskDto.getState()); 
////        resultDto.setPinCode(taskDto.getPinCode()); 
////        resultDto.setCustomerName(taskDto.getCustomerName());
////        resultDto.setAddressLine1(taskDto.getAddressLine1());
////        resultDto.setAddressLine2(taskDto.getAddressLine2());
////
////        if (rawSerials.isEmpty()) {
////            System.out.println("DEBUG: Query returned zero unallocated items matching the full task criteria.");
////            resultDto.setTotalQuantity(0L);
////            resultDto.setUnallocatedSerials(List.of());
////            resultDto.setItemsToAssignKeys(List.of()); 
////        } else {
////            ItemLocation firstItem = rawSerials.get(0);
////            
////            List<String> unallocatedSerials = rawSerials.stream()
////                .map(item -> item.getId().getSerialNumber())
////                .collect(Collectors.toList());
////
////            List<ItemLocationId> itemsToAssignKeys = rawSerials.stream()
////                .map(ItemLocation::getId)
////                .collect(Collectors.toList());
////            
////            // Final population for non-empty results
////            resultDto.setItemDescription(firstItem.getItemDescription());
////            resultDto.setTotalQuantity((long) unallocatedSerials.size());
////            resultDto.setUnallocatedSerials(unallocatedSerials);
////            resultDto.setItemsToAssignKeys(itemsToAssignKeys); 
////        }
////        
////        // 4. 🎯 NEW LOGIC: Fetch Last Assigned Engineer for this Location Group
////        // This section is now included to satisfy the requirement of populating the previous assignment data.
////        
////        // You'll need an implementation of findLatestAssignmentByLocationKeys in your Assignment Repository.
////        // Example implementation details will vary, but the structure is below:
////        
////        // ItemEngineerAssignment lastAssignment = assignmentRepository.findLatestAssignmentByLocationKeys(
////        //     normalizedPo,
////        //     normalizedChallanId,
////        //     normalizedDistrict,
////        //     normalizedAddressLine1,
////        //     normalizedAddressLine2
////        // );
////        
////        // // Placeholder for the actual lookup logic
////        // if (lastAssignment != null && lastAssignment.getEngineer() != null) {
////        //     resultDto.setAssignedEngineerId(lastAssignment.getEngineer().getId());
////        //     resultDto.setAssignedEngineerName(lastAssignment.getEngineer().getName());
////        //     resultDto.setAssignmentFromDate(lastAssignment.getFromDate().toString());
////        //     resultDto.setAssignmentToDate(lastAssignment.getToDate().toString());
////        // } else {
////        //     // Explicitly set nulls for new DTO fields if no assignment is found
////        //     resultDto.setAssignedEngineerId(null);
////        //     resultDto.setAssignedEngineerName(null);
////        //     resultDto.setAssignmentFromDate(null);
////        //     resultDto.setAssignmentToDate(null);
////        // }
////        
////        // --- TEMPORARILY MOCK/COMMENT OUT ENGINEER LOOKUP IF REPOSITORIES AREN'T READY ---
////        // Since we are focusing on the DTO structure for the frontend, we ensure the DTO fields are set (even to null).
////        
////        // Ensure new fields are set, even if null (to avoid compilation errors if DTO requires them)
//////        resultDto.setAssignedEngineerId(null);
//////        resultDto.setAssignedEngineerName(null);
//////        resultDto.setAssignmentFromDate(null);
//////        resultDto.setAssignmentToDate(null);
////        
////        return resultDto;
////    }
////}
//
//
//
//
////[[[[[[[[[[[[[[24-10-20251]]]]]]]]]]]]]
//
//package com.super_admin_erp.service;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//import java.util.stream.Collectors;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.super_admin_erp.dto.AvailableTaskDto;
//import com.super_admin_erp.dto.ItemLocationRequestDto;
//import com.super_admin_erp.dto.ItemLocationResponseDto;
//import com.super_admin_erp.dto.SerialsDetailDto;
//import com.super_admin_erp.dto.TaskAssignmentRequestDto;
//import com.super_admin_erp.model.CustomerOfficeMaster;
//import com.super_admin_erp.model.ItemEngineerAssignment;
//import com.super_admin_erp.model.ItemEngineerAssignmentId;
//import com.super_admin_erp.model.ItemLocation;
//import com.super_admin_erp.model.ItemLocationId;
//import com.super_admin_erp.repository.CustomerOfficeMasterRepository;
//import com.super_admin_erp.repository.ItemEngineerAssignmentRepository;
//import com.super_admin_erp.repository.ItemLocationRepository;
//
//@Service
//public class ItemLocationService {
//
//    @Autowired
//    private ItemLocationRepository itemLocationRepository;
//
//    @Autowired
//    private CustomerOfficeMasterRepository customerOfficeMasterRepository;
//
//    @Autowired
//    private ItemEngineerAssignmentRepository itemEngineerAssignmentRepository;
//
//    // 🎯 PLACEHOLDER: You might need to inject the service responsible for fetching the original Challan data
//    // @Autowired
//    // private DeliveryChallanService deliveryChallanService;
//
//    // =========================================================================
//    // LOCATION ENTRY METHODS
//    // =========================================================================
//
//    @Transactional
//    public void saveUpdatedLocation(ItemLocationRequestDto dto) {
//        if (dto.getItems() == null || dto.getItems().isEmpty()) {
//            throw new IllegalArgumentException("Selected items list is empty or null.");
//        }
//
//        List<ItemLocation> entities = new ArrayList<>();
//
//        System.out.println("dto.getItem lenghth" + dto.getItems().size());
//
//        for (ItemLocationRequestDto.ItemLocationItemsDto item : dto.getItems()) {
//
//            if (dto.getPurchaseOrderId() == null || dto.getChallanId() == null ||
//                item.getStockId() == null || item.getSerialNo() == null) {
//
//                throw new IllegalArgumentException(
//                    "Cannot save item: Required ID field (PO, Challan, StockID, or SerialNo) is missing for item " + item.getDescription()
//                );
//            }
//
//            ItemLocationId id = new ItemLocationId(
//                dto.getPurchaseOrderId(),
//                item.getStockId(),
//                dto.getChallanId(),
//                item.getSerialNo()
//            );
//
//            // OPTIMIZATION: Check if item already exists before creating new one
//            Optional<ItemLocation> existingLocation = itemLocationRepository.findById(id);
//            ItemLocation location = existingLocation.orElseGet(ItemLocation::new);
//
//            location.setId(id);
//
//            // Map base fields
//            location.setItemDescription(item.getDescription());
//            location.setSerialNumber(item.getSerialNo());
//            location.setSaved(true);
//
//
//            // Core Logic: Handle address based on customerOfficeId
//            if (item.getCustomerOfficeId() != null) {
//                Optional<CustomerOfficeMaster> optionalOffice =
//                    customerOfficeMasterRepository.findById(item.getCustomerOfficeId());
//
//                if (optionalOffice.isPresent()) {
//                    CustomerOfficeMaster office = optionalOffice.get();
//
//                    location.setCustomerOfficeMaster(office);
//
//                    location.setAddressLine1(office.getOfficeAddress1());
//                    location.setAddressLine2(office.getOfficeAddress2());
//                    location.setState(office.getOfficeState());
//                    location.setDistrict(office.getOfficeDistrict());
//
//                    location.setPinCode(office.getOfficePincode() != null ? String.valueOf(office.getOfficePincode()) : null);
//
//                    location.setContact(office.getOfficerContact());
//
//                } else {
//                    throw new IllegalArgumentException("Customer Office ID " + item.getCustomerOfficeId() + " not found in Master table.");
//                }
//
//            } else {
//                // FALLBACK: Use direct address fields from DTO
//                location.setAddressLine1(item.getAddress1());
//                location.setAddressLine2(item.getAddress2());
//                location.setState(item.getState());
//                location.setDistrict(item.getDistrict());
//                location.setPinCode(item.getPinCode());
//
//                if (item.getContact() != null && !item.getContact().trim().isEmpty()) {
//                    try {
//                        location.setContact(Long.valueOf(item.getContact().trim()));
//                    } catch (NumberFormatException e) {
//                        throw new IllegalArgumentException("Invalid contact number for item: " + item.getDescription());
//                    }
//                } else {
//                    location.setContact(null);
//                }
//            }
//
//            entities.add(location);
//        }
//
//        itemLocationRepository.saveAll(entities);
//    }
//
//    @Transactional
//    public void saveUpdatedLocationOrignal(ItemLocationRequestDto dto) {
//        if (dto.getItems() == null || dto.getItems().isEmpty()) {
//            throw new IllegalArgumentException("Selected items list is empty or null.");
//        }
//
//        List<ItemLocation> entities = new ArrayList<>();
//
//        for (ItemLocationRequestDto.ItemLocationItemsDto item : dto.getItems()) {
//            // FIX: Populate ItemLocationId before setting the ID
//            ItemLocationId id = new ItemLocationId(
//                dto.getPurchaseOrderId(),
//                item.getStockId(),
//                dto.getChallanId(),
//                item.getSerialNo()
//            );
//
//            // OPTIMIZATION: Check if item already exists before creating new one
//            Optional<ItemLocation> existingLocation = itemLocationRepository.findById(id);
//            ItemLocation location = existingLocation.orElseGet(ItemLocation::new);
//
//            location.setId(id);
//
//            location.setItemDescription(item.getDescription());
//            location.setSerialNumber(item.getSerialNo());
//
//            // ... (Address, Contact, CustomerOfficeMaster logic remains the same) ...
//            location.setAddressLine1(item.getAddress1());
//            location.setAddressLine2(item.getAddress2());
//            location.setState(item.getState());
//            location.setDistrict(item.getDistrict());
//            location.setPinCode(item.getPinCode());
//            try {
//                location.setContact(Long.parseLong(item.getContact()));
//            } catch (NumberFormatException e) {
//                throw new IllegalArgumentException("Invalid contact number for item: " + item.getSerialNo());
//            }
//
//            CustomerOfficeMaster coM = null;
//            if(item.getCustomerOfficeId() != null && !item.getCustomerOfficeId().trim().isEmpty()) {
//                coM = customerOfficeMasterRepository.findById(item.getCustomerOfficeId()).orElse(null);
//            }
//            location.setCustomerOfficeMaster(coM);
//
//            location.setSaved(true);
//            entities.add(location);
//        }
//
//        itemLocationRepository.saveAll(entities);
//    }
//
//
//    // =========================================================================
//    // SMART FETCH LOCATION DATA METHODS
//    // =========================================================================
//
//    /**
//     * Implements the "Smart Fetch" logic for the Update Location page.
//     * 1. Tries to retrieve saved location data from the ItemLocation table.
//     * 2. If no data is found, falls back to fetching the original Challan data.
//     */
//    @Transactional(readOnly = true)
//    public List<ItemLocationResponseDto> fetchSavedOrOriginalLocationItems(String purchaseOrderId, String challanId) {
//
//        if (purchaseOrderId == null || challanId == null) {
//            throw new IllegalArgumentException("Purchase Order ID and Challan ID must be provided for item retrieval.");
//        }
//
//        // 1. Attempt to fetch SAVED data from the ItemLocation table
//        List<ItemLocation> savedLocations = itemLocationRepository
//            .findByIdPurchaseOrderIdAndIdChallanId(purchaseOrderId, challanId);
//
//        if (!savedLocations.isEmpty()) {
//            // SAVED DATA FOUND: Map ItemLocation entities to the frontend Response DTO
//            System.out.println("DEBUG: Returning SAVED data for PO: " + purchaseOrderId + ", Challan: " + challanId);
//
//            return savedLocations.stream()
//                .map(this::mapEntityToResponseDto) // Helper method to map the entity
//                .collect(Collectors.toList());
//        }
//
//        // 2. FALLBACK: No saved data found. Fetch from the original source.
//        System.out.println("DEBUG: No saved data found. Falling back to ORIGINAL Challan data.");
//
//        // CRITICAL: Call the method that integrates with your old system's data retrieval
//        return fetchOriginalChallanDataAndMap(purchaseOrderId, challanId);
//    }
//
//    /**
//     * Helper method to map ItemLocation entity to the ItemLocationResponseDto expected by the frontend.
//     */
//    private ItemLocationResponseDto mapEntityToResponseDto(ItemLocation entity) {
//        ItemLocationResponseDto dto = new ItemLocationResponseDto();
//
//        // --- 1. Map Core & Address Fields (Always map from ItemLocation) ---
//        dto.setDescription(entity.getItemDescription());
//        dto.setSerialno(entity.getId().getSerialNumber());
//        dto.setStockId(entity.getId().getStockId());
//
//        dto.setAddress1(entity.getAddressLine1());
//        dto.setAddress2(entity.getAddressLine2());
//        dto.setDistrict(entity.getDistrict());
//        dto.setState(entity.getState());
//        dto.setPincode(entity.getPinCode());
//
//        // Contact (Convert Long to String for DTO)
//        dto.setContact(entity.getContact() != null ? String.valueOf(entity.getContact()) : null);
//
//        // --- 2. Map Customer/Office FK and ID (FIXED LOGIC) ---
//        if (entity.getCustomerOfficeMaster() != null) {
//            CustomerOfficeMaster office = entity.getCustomerOfficeMaster();
//
//            // Set the Office ID
//            dto.setCustomerOfficeId(office.getCustomerOfficeId());
//
//            // Use the traversal confirmed by your models
//            if (office.getCustomerId() != null) {
//                // Check the getter: CustomerMaster uses getCustomerID()
//                dto.setCustomerId(office.getCustomerId().getCustomerID());
//            } else {
//                dto.setCustomerId(null);
//            }
//
//        } else {
//            // Case 2: Custom address (no office FK saved).
//            dto.setCustomerOfficeId(null);
//            dto.setCustomerId(null);
//        }
//
//        // --- 3. Map Context/Flag Fields ---
//        dto.setOtherAddress(null);
//        dto.setCustomerOrOfficeAddress(null);
//
//        return dto;
//    }
//
//    /**
//     * 🎯 PLACEHOLDER: This method must be implemented to fetch data from the old tables
//     * (e.g., DeliveryChallan, PO tables) when no saved ItemLocation data is found.
//     * The result MUST be mapped to List<ItemLocationResponseDto>.
//     */
//    private List<ItemLocationResponseDto> fetchOriginalChallanDataAndMap(String poId, String challanId) {
//        // TODO: Implement the actual call to your original service logic here.
//
//        // Example structure using a hypothetical service:
//        // List<OldChallanRawData> rawData = deliveryChallanService.getChallanItems(poId, challanId);
//        // return rawData.stream().map(this::mapOriginalToResponseDto).collect(Collectors.toList());
//
//        System.err.println("WARNING: fetchOriginalChallanDataAndMap is a placeholder. Returning empty list.");
//        return new ArrayList<>();
//    }
//
//    // =========================================================================
//    // TASK ASSIGNMENT METHODS
//    // =========================================================================
//
//    @Transactional
//    public void assignTaskToEngineers(TaskAssignmentRequestDto assignmentDto) {
//        if (assignmentDto.getItemsToAssignKeys() == null || assignmentDto.getItemsToAssignKeys().isEmpty() ||
//            assignmentDto.getEngineerIds() == null || assignmentDto.getEngineerIds().isEmpty()) {
//            throw new IllegalArgumentException("Items to assign and Engineers list cannot be empty.");
//        }
//
//        List<ItemEngineerAssignment> newAssignments = new ArrayList<>();
//
//        // 1. ITERATE through every item (serial number, identified by composite key)
//        for (ItemLocationId itemKey : assignmentDto.getItemsToAssignKeys()) {
//
//            // 2. Fetch the ItemLocation entity once
//            ItemLocation itemLocation = itemLocationRepository.findById(itemKey)
//                .orElseThrow(() -> new IllegalStateException("Item with key " + itemKey + " not found."));
//
//            // 3. ITERATE through every assigned engineer
//            for (String engineerId : assignmentDto.getEngineerIds()) {
//
//                // A. Build the Composite ID for the assignment record
//                ItemEngineerAssignmentId assignmentId = new ItemEngineerAssignmentId(
//                    itemKey.getPurchaseOrderId(),
//                    itemKey.getStockId(),
//                    itemKey.getChallanId(),
//                    itemKey.getSerialNumber(),
//                    engineerId // The unique part of the assignment key
//                );
//
//                // B. Create the ItemEngineerAssignment entity
//                ItemEngineerAssignment assignment = new ItemEngineerAssignment();
//                assignment.setId(assignmentId);
//
//                // C. Set the ManyToOne relationship
//                assignment.setItemLocation(itemLocation);
//
//                // D. Set the task-specific fields from the DTO
//                assignment.setFromDate(assignmentDto.getFromDate());
//                assignment.setToDate(assignmentDto.getToDate());
//                assignment.setStatus(assignmentDto.getStatus());
//                assignment.setNotes("Assigned by Admin on " + assignmentDto.getFromDate()); // Initial notes
//                assignment.setAllocated(true);
//
//                newAssignments.add(assignment);
//            }
//
//            // 4. Update the isAllocated flag on the original ItemLocation record
//            itemLocationRepository.updateIsAllocatedFlag(itemKey);
//        }
//
//        // 5. Save all the new assignment records in a batch
//        itemEngineerAssignmentRepository.saveAll(newAssignments);
//    }
//
//    // =========================================================================
//    // ALLOCATION READ METHODS
//    // =========================================================================
//
//    @Transactional(readOnly = true)
//    public List<AvailableTaskDto> getAvailableTasksForAllocationPage() {
//        return itemLocationRepository.findAvailableTasksGroupedByLocation();
//    }
//
//    @Transactional(readOnly = true)
//    public SerialsDetailDto getSerialsForSelectedTask(AvailableTaskDto taskDto) {
//
//        // 1. Validation and Normalization for ALL Required Grouping Keys
//        if (taskDto.getPoNumber() == null || taskDto.getItemId() == null || taskDto.getChallanId() == null ||
//            taskDto.getDistrict() == null || taskDto.getAddressLine1() == null || taskDto.getAddressLine2() == null) {
//            throw new IllegalArgumentException("Task grouping keys (PO, Item ID, Challan ID, District, Address Line 1, Address Line 2) cannot be null.");
//        }
//
//        String normalizedPo = taskDto.getPoNumber().trim();
//        String normalizedItemId = taskDto.getItemId().trim();
//        String normalizedChallanId = taskDto.getChallanId().trim();
//        String normalizedDistrict = taskDto.getDistrict().trim();
//        String normalizedAddressLine1 = taskDto.getAddressLine1().trim();
//        String normalizedAddressLine2 = taskDto.getAddressLine2().trim();
//
//        // 2. Execute the 6-parameter query to find UNALLOCATED serials
//        List<ItemLocation> rawSerials = itemLocationRepository.findUnallocatedSerialsByTaskDetailsMinimal(
//            normalizedPo,
//            normalizedItemId,
//            normalizedChallanId,
//            normalizedDistrict,
//            normalizedAddressLine1,
//            normalizedAddressLine2
//        );
//
//        // 3. Prepare the result DTO (SerialsDetailDto)
//        SerialsDetailDto resultDto = new SerialsDetailDto();
//
//        // Copy all location/grouping details from the Task DTO (consistent data)
//        resultDto.setPoNumber(taskDto.getPoNumber());
//        resultDto.setChallanId(taskDto.getChallanId());
//        resultDto.setDistrict(taskDto.getDistrict());
//        resultDto.setState(taskDto.getState());
//        resultDto.setPinCode(taskDto.getPinCode());
//        resultDto.setCustomerName(taskDto.getCustomerName());
//        resultDto.setAddressLine1(taskDto.getAddressLine1());
//        resultDto.setAddressLine2(taskDto.getAddressLine2());
//
//        if (rawSerials.isEmpty()) {
//            System.out.println("DEBUG: Query returned zero unallocated items matching the full task criteria.");
//            resultDto.setTotalQuantity(0L);
//            resultDto.setUnallocatedSerials(List.of());
//            resultDto.setItemsToAssignKeys(List.of());
//        } else {
//            ItemLocation firstItem = rawSerials.get(0);
//
//            List<String> unallocatedSerials = rawSerials.stream()
//                .map(item -> item.getId().getSerialNumber())
//                .collect(Collectors.toList());
//
//            List<ItemLocationId> itemsToAssignKeys = rawSerials.stream()
//                .map(ItemLocation::getId)
//                .collect(Collectors.toList());
//
//            // Final population for non-empty results
//            resultDto.setItemDescription(firstItem.getItemDescription());
//            resultDto.setTotalQuantity((long) unallocatedSerials.size());
//            resultDto.setUnallocatedSerials(unallocatedSerials);
//            resultDto.setItemsToAssignKeys(itemsToAssignKeys);
//        }
//
//        // 4. Placeholder for Last Assigned Engineer Logic (Commented out as per original)
//        // Ensure new fields are set, even if null (to avoid compilation errors if DTO requires them)
////        resultDto.setAssignedEngineerId(null);
////        resultDto.setAssignedEngineerName(null);
////        resultDto.setAssignmentFromDate(null);
////        resultDto.setAssignmentToDate(null);
//
//        return resultDto;
//    }
//}

//commented on 6/11/25 becaause of model change


package com.super_admin_erp.service;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.dto.AvailableTaskDto;
import com.super_admin_erp.dto.EngineerTaskSummary;
import com.super_admin_erp.dto.ItemDetailsDto;
import com.super_admin_erp.dto.ItemLocationRequestDto;
import com.super_admin_erp.dto.ItemLocationResponseDto;
import com.super_admin_erp.dto.ItemStatusSummary;
import com.super_admin_erp.dto.JobWorkCompletionDto;
import com.super_admin_erp.dto.JobWorkSummaryDto;
import com.super_admin_erp.dto.OemWorkResponseDto;
import com.super_admin_erp.dto.OemWorkUpdateDto;
import com.super_admin_erp.dto.SerialStatusUpdate;
import com.super_admin_erp.model.AnalysisJobWork;
import com.super_admin_erp.model.AnalysisPo;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.model.Engineer;
import com.super_admin_erp.model.EngineerJobWorkAssignment;
import com.super_admin_erp.model.EngineerJobWorkId;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.Installation;
import com.super_admin_erp.model.InstallationId;
import com.super_admin_erp.model.IrUpload;
import com.super_admin_erp.model.ItemEngineerAssignment;
import com.super_admin_erp.model.ItemEngineerAssignmentId;
import com.super_admin_erp.model.ItemLocation;
import com.super_admin_erp.model.ItemLocationId;
import com.super_admin_erp.model.JobWorkExpenditure;
import com.super_admin_erp.model.OemWork;
import com.super_admin_erp.model.OemWorkId;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.repository.AnalysisJobWorkRepository;
import com.super_admin_erp.repository.AnalysisPoRepository;
import com.super_admin_erp.repository.CustomerOfficeMasterRepository;
import com.super_admin_erp.repository.EngineerJobWorkAssignmentRepository;
import com.super_admin_erp.repository.EngineerRepository;
import com.super_admin_erp.repository.InstallationRepository;
import com.super_admin_erp.repository.IrUploadRepository;
import com.super_admin_erp.repository.ItemEngineerAssignmentRepository;
import com.super_admin_erp.repository.ItemLocationRepository;
import com.super_admin_erp.repository.JobWorkExpenditureRepository;
import com.super_admin_erp.repository.OemWorkRepository;
import com.super_admin_erp.repository.StockRepository;

@Service
public class ItemLocationService {

    private final ItemLocationRepository itemLocationRepository;
    private final ItemEngineerAssignmentRepository assignmentRepository;

    @Autowired
    private OemWorkRepository oemWorkRepository;

    public ItemLocationService(ItemLocationRepository itemLocationRepository,
                               ItemEngineerAssignmentRepository assignmentRepository) {
        this.itemLocationRepository = itemLocationRepository;
        this.assignmentRepository = assignmentRepository;
    }

    // ============================================================
    // 1️⃣ Fetch Available Tasks (Unallocated)
    // ============================================================
    @Transactional(readOnly = true)
    public List<AvailableTaskDto> getAvailableTasks(String dbName) {

        List<Object[]> rows = itemLocationRepository.findAvailableTasksUnionInstallationPos();

        List<AvailableTaskDto> tasks = new ArrayList<>();
        for (Object[] r : rows) {
            AvailableTaskDto dto = new AvailableTaskDto();

            dto.setPoNumber((String) r[0]);                 // po_number
            dto.setCustomerId((String) r[1]);               // customer_id
            dto.setCustomerName((String) r[2]);             // customer_name
            dto.setAddressLine1((String) r[3]);             // address_line1
            dto.setAddressLine2((String) r[4]);             // address_line2
            dto.setDistrict((String) r[5]);                 // district
            dto.setState((String) r[6]);                    // state
            dto.setPinCode(
            	    r[7] != null ? ((Number) r[7]).intValue() : null
            	);                  // pin_code
            dto.setQuantity(r[8] != null ? ((Number) r[8]).longValue() : 0L);  // quantity
            dto.setCustomerOfficeId((String) r[9]);         // customer_office_id

            // engineer_name (may be null for item_location branch)
            dto.setEngineerName(r.length > 10 && r[10] != null ? (String) r[10] : "—");

            // status is not returned by this query; frontend defaults it if needed
            tasks.add(dto);
        }

        return tasks;
    }

    // ============================================================
    // 2️⃣ Fetch Items + Serials (For Breakdown View)
    // ============================================================
    @Transactional(readOnly = true)
    public List<ItemDetailsDto> getItemsByPoAndOffice(String poNumber, String customerOfficeId) {
        if (poNumber == null || poNumber.isEmpty()) {
            throw new IllegalArgumentException("PO number cannot be null or empty");
        }
        if (customerOfficeId == null || customerOfficeId.isEmpty()) {
            throw new IllegalArgumentException("Customer Office ID cannot be null or empty");
        }

        // Step 1️⃣ – Fetch basic item info
        List<ItemDetailsDto> items = itemLocationRepository.findItemsWithOemAndSerials(poNumber, customerOfficeId);

        // Step 2️⃣ – Loop through each item and populate serial info
        for (ItemDetailsDto item : items) {
            // --- Fetch serials only (used for Waiting for Allocation)
            List<String> serials = itemLocationRepository.findSerialNumbersByStockAndOffice(
                    poNumber,
                    item.getItemId(),
                    customerOfficeId
            );
            item.setSerialNumbers(serials);

            // --- Fetch serial + status (used for Installation Not Done)
            List<Object[]> serialStatusRows = itemLocationRepository.findSerialNumbersAndStatusByStockAndOffice(
                    poNumber,
                    item.getItemId(),
                    customerOfficeId
            );

            // Convert Object[] -> Map<String, String> {serialNumber, status}
            List<Map<String, String>> serialDetails = serialStatusRows.stream()
                    .map(row -> {
                        Map<String, String> map = new HashMap<>();
                        map.put("serialNumber", (String) row[0]);
                        map.put("status", row[1] != null ? (String) row[1] : ""); // null-safe
                        return map;
                    })
                    .toList();

            item.setSerialDetails(serialDetails);
        }

        return items;
    }


    // ============================================================
    // 3️⃣ Save Engineer Assignment + Mark Serials as NOT_DONE
    // ============================================================
//@Transactional
//public Map<String, Object> saveEngineerAssignment(
//        String poNumber,
//        String customerId,
//        String customerOfficeId,
//        String engineerId,
//        LocalDate fromDate,
//        LocalDate toDate,
//        boolean forceAssign,   // NEW PARAM
//        List<String> jobWorkIds
//) {
//
//    Map<String, Object> response = new HashMap<>();
//
//    // -------------------------------
//    // BASIC VALIDATIONS
//    // -------------------------------
//    if (poNumber == null || engineerId == null || customerOfficeId == null) {
//        response.put("status", "error");
//        response.put("message", "Missing required fields: PO number, Engineer ID, or Office ID.");
//        return response;
//    }
//
//    if (customerId == null || customerId.trim().isEmpty()) {
//        customerId = "CUST01";
//    }
//
//    // -------------------------------
//    // CHECK: Already assigned to same PO + office
//    // -------------------------------
//    boolean existsForSamePO =
//            assignmentRepository.existsByIdPoNumberAndIdOfficeAddressIdAndIdEngineerId(
//                    poNumber, customerOfficeId, engineerId
//            );
//
//    if (existsForSamePO) {
//        response.put("status", "info");
//        response.put("message", "This engineer is already assigned to this PO and location.");
//        return response;
//    }
//
//    // -------------------------------
//    // CHECK: Date Conflicts
//    // -------------------------------
//    List<ItemEngineerAssignment> conflicts =
//            assignmentRepository.findAssignmentsByEngineerBetweenDates(engineerId, fromDate, toDate);
//
//    if (!conflicts.isEmpty() && !forceAssign) {
//        // 🚨 Ask frontend for confirmation
//        response.put("status", "confirm");
//        response.put("message",
//                "This engineer is already assigned on one or more selected dates. Do you want to continue?");
//        return response;
//    }
//
//    // -------------------------------
//    // GENERATE DATE RANGE
//    // -------------------------------
//    List<LocalDate> assignDates = new ArrayList<>();
//    LocalDate current = fromDate;
//
//    while (!current.isAfter(toDate)) {
//        assignDates.add(current);
//        current = current.plusDays(1);
//    }
//
//    // -------------------------------
//    // SAVE ASSIGNMENT FOR EACH DATE
//    // -------------------------------
//    for (LocalDate assignDate : assignDates) {
//
//        ItemEngineerAssignmentId id =
//                new ItemEngineerAssignmentId(
//                        poNumber,
//                        customerOfficeId,
//                        engineerId,
//                        customerId,
//                        assignDate
//                );
//
//        if (!assignmentRepository.existsById(id)) {
//            ItemEngineerAssignment assignment = new ItemEngineerAssignment();
//            assignment.setId(id);
//            assignment.setAllocated(true);
//            assignment.setRemarks("Engineer assigned successfully");
//
//            assignmentRepository.save(assignment);
//        }
//    }
//
//    assignmentRepository.flush();
//
//    // -------------------------------
//    // UPDATE SERIAL STATUS → NOT_DONE (except REFERRED_TO_OEM)
//    // -------------------------------
//    try {
//        int updated = itemLocationRepository.markNullSerialsAsNotDone(poNumber, customerOfficeId);
//        System.out.println("✅ Updated serials to NOT_DONE: " + updated);
//    } catch (Exception e) {
//        System.err.println("⚠ Error updating serial statuses");
//        e.printStackTrace();
//    }
//
//    // -------------------------------
//    // FINAL SUCCESS RESPONSE
//    // -------------------------------
//    response.put("status", "success");
//    response.put("message", forceAssign
//            ? "Engineer assigned successfully (forced assignment)."
//            : "Engineer assigned successfully.");
//
//    return response;
//}
//[[[[[[[[[[[[[commented on Jan 1 2026]]]]]]]]]]]]]
    
    @Autowired
    private EngineerJobWorkAssignmentRepository jobWorkAssignmentRepository;
    
   @Transactional
public Map<String, Object> saveEngineerAssignment(
        String poNumber,
        String customerId,
        String customerOfficeId,
        List<String> engineerIds,
        LocalDate fromDate,
        LocalDate toDate,
        boolean forceAssign,
        List<String> jobWorkIds   // OPTIONAL
) {

    Map<String, Object> response = new HashMap<>();

    // -------------------------------
    // Validate engineers only
    // -------------------------------
    if (engineerIds == null || engineerIds.isEmpty()) {
        response.put("status", "error");
        response.put("message", "No engineers selected for assignment.");
        return response;
    }

    boolean hasJobWork = jobWorkIds != null && !jobWorkIds.isEmpty();

    // -------------------------------
    // Generate date range
    // -------------------------------
    List<LocalDate> assignDates = new ArrayList<>();
    LocalDate current = fromDate;

    while (!current.isAfter(toDate)) {
        assignDates.add(current);
        current = current.plusDays(1);
    }

    // -------------------------------
    // Save assignments
    // -------------------------------
    for (String engineerId : engineerIds) {
        for (LocalDate assignDate : assignDates) {

            // 🔹 Engineer assignment (MAIN)
            ItemEngineerAssignmentId mainId =
                    new ItemEngineerAssignmentId(
                            poNumber, customerOfficeId,
                            engineerId, customerId, assignDate
                    );

            if (!assignmentRepository.existsById(mainId)) {
                ItemEngineerAssignment assignment = new ItemEngineerAssignment();
                assignment.setId(mainId);
                assignment.setAllocated(true);
                assignment.setRemarks("Engineer assigned successfully");
                assignmentRepository.save(assignment);
            }

            // 🔹 Job work mapping (ONLY if exists)
            if (hasJobWork) {
                for (String jobWorkId : jobWorkIds) {

                    EngineerJobWorkId jobId =
                            new EngineerJobWorkId(
                                    customerOfficeId,
                                    engineerId,
                                    poNumber,
                                    jobWorkId,
                                    assignDate
                            );

                    if (!jobWorkAssignmentRepository.existsById(jobId)) {
                        EngineerJobWorkAssignment jobAssign =
                                new EngineerJobWorkAssignment();
                        jobAssign.setId(jobId);
                        jobAssign.setRemark("Job work assigned successfully");
                        jobWorkAssignmentRepository.save(jobAssign);
                    }
                }
            }
        }
    }

    // -------------------------------
    // Serial status fix
    // -------------------------------
    int updated = itemLocationRepository
            .markNullSerialsAsNotDone(poNumber, customerOfficeId);

    System.out.println("✅ Serial statuses updated to NOT_DONE: " + updated);

    assignmentRepository.flush();
    jobWorkAssignmentRepository.flush();

    response.put("status", "success");
    response.put(
            "message",
            hasJobWork
                    ? "Engineer assigned successfully with job work mapping."
                    : "Engineer assigned successfully (item-only assignment)."
    );

    return response;
}





    // ============================================================
    // 4️⃣ Save OEM Work
    // ============================================================
    @Transactional
    public String saveOemWork(String poNumber,
                              String oemRefNumber,
                              LocalDate oemReferenceDate,
                              LocalDate statusChangeDate,
                              List<String> serialNumbers,
                              String stockId,
                              String oemId) {

        if (poNumber == null || poNumber.isBlank()) {
            throw new IllegalArgumentException("PO Number cannot be null or empty.");
        }
        if (oemRefNumber == null || oemRefNumber.isBlank()) {
            throw new IllegalArgumentException("OEM Reference Number cannot be null or empty.");
        }
        if (serialNumbers == null || serialNumbers.isEmpty()) {
            throw new IllegalArgumentException("At least one serial number must be provided.");
        }

        // 🔹 Fetch vendor PO number for this stock
        String vendorPoNum = oemWorkRepository.findVendorPoNumberByStockId(stockId);
        if (vendorPoNum == null || vendorPoNum.isBlank()) {
            throw new IllegalStateException("No vendor_po_number found for Stock ID: " + stockId);
        }

        GeneratePo vendorPo = new GeneratePo();
        vendorPo.setVendorPoNumber(vendorPoNum);

        List<OemWork> works = new ArrayList<>();

        // 🔹 Create OEM Work records for selected serials
        for (String serial : serialNumbers) {
            OemWorkId id = new OemWorkId(oemRefNumber, poNumber, serial, stockId);
            OemWork work = new OemWork();
            work.setId(id);
            work.setOemId(oemId);
            work.setOemReferenceDate(oemReferenceDate);
            work.setStatusChangeDate(statusChangeDate);
            work.setStatus("REFERRED_TO_OEM");
            work.setOemInstallationDate(null);
            work.setVendorPoNumber(vendorPo);
            works.add(work);
        }

        // ✅ Step 1: Save OEM work entries in oem_work table
        oemWorkRepository.saveAll(works);

        // ✅ Step 2: Update corresponding item_location statuses
        updateSerialStatusForOemReferral(poNumber, stockId, serialNumbers);

        return "OEM Work saved successfully. Serial statuses updated.";
    }

    /**
     * ✅ Helper: Update serial statuses in item_location
     * - Selected serials → REFERRED_TO_OEM
     * - All others under same PO + stock → NOT_DONE
     */
    private void updateSerialStatusForOemReferral(String poNumber, String stockId, List<String> referredSerials) {
        if (referredSerials == null || referredSerials.isEmpty()) return;

        // 1️⃣ Mark selected serials as REFERRED_TO_OEM
        itemLocationRepository.updateStatusForSelectedSerials(poNumber, stockId, referredSerials, "REFERRED_TO_OEM");

        // 2️⃣ Mark all non-selected serials (under same PO + stock) as NOT_DONE
//        itemLocationRepository.updateStatusForNonSelectedSerials(poNumber, stockId, referredSerials, "NOT_DONE");

        System.out.println("✅ ItemLocation statuses updated for PO: " + poNumber);
    }

    // ============================================================
    // 5️⃣ Update Serial Statuses (NOT_DONE / DONE / DOA / HELP)
    // ============================================================
    @Transactional
    public void updateSerialStatuses(String poNumber, List<SerialStatusUpdate> serialUpdates) {
        if (poNumber == null || serialUpdates == null || serialUpdates.isEmpty()) {
            throw new IllegalArgumentException("PO Number and serial updates must not be empty.");
        }

        for (SerialStatusUpdate update : serialUpdates) {
            itemLocationRepository.findByIdSerialNumber(update.getSerialNumber())
                    .ifPresentOrElse(item -> {
                        item.setStatus(update.getStatus());
                        itemLocationRepository.save(item);
                    }, () -> {
                        throw new IllegalArgumentException("Serial not found: " + update.getSerialNumber());
                    });
        }

        // ✅ Recalculate PO completion
        List<ItemLocation> allItems = itemLocationRepository.findByIdPoNumber(poNumber);

        boolean allDone = allItems.stream()
                .allMatch(item -> "DONE".equalsIgnoreCase(item.getStatus()));

        if (allDone) {
            itemLocationRepository.updatePoStatus(poNumber, "DONE");
        } else {
            itemLocationRepository.updatePoStatus(poNumber, "NOT_DONE");
        }
    }

    // ============================================================
    // 6️⃣ Fetch POs where installation is NOT COMPLETE + include Engineer
    // ============================================================
//    @Transactional(readOnly = true)
//    public List<AvailableTaskDto> getInstallationNotCompleteTasks() {
//        // Step 1️⃣ – Find all POs that have at least one serial NOT_DONE / DOA / HELP
//        List<String> poNumbers = itemLocationRepository.findPoNumbersWithIncompleteStatus();
//        if (poNumbers.isEmpty()) {
//            return new ArrayList<>();
//        }
//
//        // Step 2️⃣ – Fetch data with engineer names using native query
//        List<Object[]> rows = itemLocationRepository.findInstallationNotDoneUnion(poNumbers);
//
//        // Step 3️⃣ – Map native query result into AvailableTaskDto
//        List<AvailableTaskDto> tasks = new ArrayList<>();
//        for (Object[] r : rows) {
//            AvailableTaskDto dto = new AvailableTaskDto();
//
//            dto.setPoNumber((String) r[0]);          // poNumber
//            dto.setCustomerId((String) r[1]);        // customerId
//            dto.setCustomerName((String) r[2]);      // customerName
//            dto.setAddressLine1((String) r[3]);      // addressLine1
//            dto.setAddressLine2((String) r[4]);      // addressLine2
//            dto.setDistrict((String) r[5]);          // district
//            dto.setState((String) r[6]);             // state
//            dto.setPinCode((String) r[7]);           // pinCode
//            dto.setQuantity(((Number) r[8]).longValue()); // quantity
//            dto.setCustomerOfficeId((String) r[9]);  // customerOfficeId
//
//            // Engineer name may be null if not assigned
//            dto.setEngineerName(r[10] != null ? (String) r[10] : "—");
//
//            tasks.add(dto);
//        }
//
//        return tasks;
//    }

    @Transactional(readOnly = true)
    public List<AvailableTaskDto> getInstallationNotCompleteTasks() {

        // Now the repository query already UNIONs:
        //  - item_location NOT_DONE/DOA/HELP
        //  - purchase_order where po_move_to='INSTALLATION' and not exists in item_location
        // So we don't need the “find PO numbers first” step anymore.
        List<Object[]> rows = itemLocationRepository.findInstallationNotDoneUnion();

        List<AvailableTaskDto> tasks = new ArrayList<>();
        for (Object[] r : rows) {
            AvailableTaskDto dto = new AvailableTaskDto();

            dto.setPoNumber((String) r[0]);                 // po_number
            dto.setCustomerId((String) r[1]);               // customer_id
            dto.setCustomerName((String) r[2]);             // customer_name
            dto.setAddressLine1((String) r[3]);             // address_line1
            dto.setAddressLine2((String) r[4]);             // address_line2
            dto.setDistrict((String) r[5]);                 // district
            dto.setState((String) r[6]);                    // state
            dto.setPinCode(
            	    r[7] != null ? ((Number) r[7]).intValue() : null
            	);                  // pin_code
            dto.setQuantity(r[8] != null ? ((Number) r[8]).longValue() : 0L); // quantity
            dto.setCustomerOfficeId((String) r[9]);         // customer_office_id

            dto.setEngineerName(r.length > 10 && r[10] != null ? (String) r[10] : "—");

            tasks.add(dto);
        }

        return tasks;
    }
    
 // ============================================================
 // 7️⃣ Fetch Engineer Task Summary (TO-DO LIST)
 // ============================================================
    @Transactional(readOnly = true)
    public List<EngineerTaskSummary> getEngineerTaskSummary(String engineerId) {

        if (engineerId == null || engineerId.trim().isEmpty()) {
            throw new IllegalArgumentException("Engineer ID cannot be null or empty");
        }

        // Fetch all assigned tasks normally
        List<EngineerTaskSummary> rows =
                assignmentRepository.findTaskSummaryByEngineer(engineerId);

        // Filter OUT tasks whose IR is already accepted
        return rows.stream()
            .filter(task ->
                !irUploadRepository.isIrApproved(
                        task.getPoNumber(),
                        task.getCustomerId(),
                        task.getOfficeAddressId()
                )
            )
            .toList();
    }


 @Transactional(readOnly = true)
 public CustomerMaster getCustomerById(String customerId) {
     return itemLocationRepository.findCustomerByCustomerId(customerId)
             .orElseThrow(() -> new IllegalArgumentException("Customer not found: " + customerId));
 }

 @Transactional(readOnly = true)
 public CustomerOfficeMaster getCustomerOfficeById(String officeId) {
     return itemLocationRepository.findOfficeByOfficeId(officeId)
             .orElseThrow(() -> new IllegalArgumentException("Office not found: " + officeId));
 }

 @Transactional(readOnly = true)
 public long countValidSerials(String poNumber, String officeAddressId) {
     return itemLocationRepository.countSerialsForEngineerTask(poNumber, officeAddressId);
 }

//@Transactional(readOnly = true)
//public Map<String, Object> getTaskItemAndSerialData(String poNumber, String officeId) {
//
//    if (poNumber == null || poNumber.isBlank()) {
//        throw new IllegalArgumentException("PO Number cannot be empty");
//    }
//    if (officeId == null || officeId.isBlank()) {
//        throw new IllegalArgumentException("Customer Office ID cannot be empty");
//    }
//
//    Map<String, Object> response = new HashMap<>();
//
//    // -----------------------------------------
//    // 1️⃣ Get Item Summary (middle table)
//    // -----------------------------------------
//    List<Object[]> itemRows = itemLocationRepository.fetchItemSummary(poNumber, officeId);
//
//    List<Map<String, Object>> itemList = itemRows.stream().map(row -> {
//        Map<String, Object> item = new HashMap<>();
//        item.put("stockId", row[0]);
//        item.put("itemDescription", row[1]);
//        item.put("quantity", row[2]);
//        item.put("itemType", row[3]);       // ⭐ NEW: include itemType
//        return item;
//    }).toList();
//
//    response.put("items", itemList);
//
//    // -----------------------------------------
//    // 2️⃣ Get All Serials (third table)
//    // -----------------------------------------
//    List<Object[]> serialRows = itemLocationRepository.fetchSerialDetails(poNumber, officeId);
//
//    List<Map<String, Object>> serialList = serialRows.stream().map(row -> {
//        Map<String, Object> serial = new HashMap<>();
//        serial.put("stockId", row[0]);
//        serial.put("serialNumber", row[1]);
//        serial.put("status", row[2] == null ? "" : row[2].toString());
//        serial.put("itemType", row[3]);     // ⭐ NEW: include itemType
//        return serial;
//    }).toList();
//
//    response.put("serials", serialList);
//
//    return response;
//}
//[[[[[[[[[[[[commented on jan 1 26]]]]]]]]]]]]
 
 @Transactional(readOnly = true)
 public Map<String, Object> getTaskItemAndSerialData(
         String poNumber,
         String officeId,
         String engineerId) {

     if (poNumber == null || poNumber.isBlank()) {
         throw new IllegalArgumentException("PO Number cannot be empty");
     }
     if (officeId == null || officeId.isBlank()) {
         throw new IllegalArgumentException("Customer Office ID cannot be empty");
     }
     if (engineerId == null || engineerId.isBlank()) {
         throw new IllegalArgumentException("Engineer ID cannot be empty");
     }

     Map<String, Object> response = new HashMap<>();

     // =========================================================
     // 1️⃣ PRODUCT ITEMS (existing logic – unchanged)
     // =========================================================
     List<Object[]> itemRows =
             itemLocationRepository.fetchItemSummary(poNumber, officeId);

     List<Map<String, Object>> itemList = itemRows.stream().map(row -> {
         Map<String, Object> item = new HashMap<>();
         item.put("stockId", row[0]);
         item.put("itemDescription", row[1]);
         item.put("quantity", row[2]);
         return item;
     }).toList();

     response.put("items", itemList);

     // =========================================================
     // 2️⃣ SERIAL DETAILS (existing logic – unchanged)
     // =========================================================
     List<Object[]> serialRows =
             itemLocationRepository.fetchSerialDetails(poNumber, officeId);
     
     List<Map<String, Object>> serialList = serialRows.stream().map(row -> {

    	    Map<String, Object> serial = new HashMap<>();

    	    serial.put("stockId", row[0]);
    	    serial.put("serialNumber", row[1]);

    	    // status
    	    serial.put("status",
    	            row[2] == null ? "" : row[2].toString());

    	    // ⭐ warranty date
    	    serial.put("warrentyDate",
    	            row[3] == null ? null : row[3].toString());

    	    // item type
    	    serial.put("itemType",
    	            row[4] == null ? "" : row[4].toString());

    	    return serial;

    	}).toList();


     response.put("serials", serialList);

     // =========================================================
     // 3️⃣ JOB WORK FETCH (🔥 NEW LOGIC)
     // =========================================================
  // =========================================================
  // 3️⃣ JOB WORK FETCH (with completion date)
  // =========================================================
  List<EngineerJobWorkAssignment> assignments =
          jobWorkAssignmentRepository
                  .findByIdPoNumberAndIdOfficeIdAndIdEngineerId(
                          poNumber, officeId, engineerId
                  );

  // 🔹 Build map: jobWorkId → completionDate
  Map<String, LocalDate> completionDateMap = new HashMap<>();

  for (EngineerJobWorkAssignment assignment : assignments) {
      if (assignment.getId() == null) {
          continue;
      }

      String jobWorkId = assignment.getId().getJobWorkId();

      // completionDate may be NULL — this is allowed
      LocalDate completionDate = assignment.getCompletionDate();

      // keep first occurrence if duplicates exist
      completionDateMap.putIfAbsent(jobWorkId, completionDate);
  }


  if (!assignments.isEmpty()) {

      List<String> jobWorkIds = assignments.stream()
              .map(a -> a.getId().getJobWorkId())
              .distinct()
              .toList();

      List<AnalysisJobWork> jobWorks =
              analysisJobWorkRepository.findByJobWorkIdIn(jobWorkIds);

      List<JobWorkSummaryDto> jobWorkDtos = jobWorks.stream()
    	        .filter(Objects::nonNull)
    	        .map(jw -> {
    	            JobWorkSummaryDto dto = new JobWorkSummaryDto();

    	            // 🔹 Identity
    	            dto.setJobWorkId(jw.getJobWorkId());
    	            dto.setSno(jw.getSno());
    	            dto.setDescription(jw.getDescription());

    	            // 🔹 Dates from AnalysisJobWork
    	            dto.setTentativeStartDate(jw.getTentativeStartDate());
    	            dto.setTentativeEndDate(jw.getTentativeDate());

    	            // 🔹 Cost
    	            dto.setEstimatedPrice(jw.getEstimatedPrice());

    	            // 🔹 Completion date from EngineerJobWorkAssignment (may be NULL)
    	            LocalDate completionDate = completionDateMap.get(jw.getJobWorkId());
    	            dto.setCompletionDate(completionDate); // null is allowed ✔️

    	            return dto;
    	        })
    	        .toList();


      response.put("jobWorks", jobWorkDtos);

  } else {
      response.put("jobWorks", List.of());
  }



     return response;
 }


 @Transactional(readOnly = true)
 public List<Map<String, Object>> getItemSummaryOnly(String poNumber, String officeId) {
     List<Object[]> rows = itemLocationRepository.fetchItemSummary(poNumber, officeId);

     return rows.stream().map(r -> {
         Map<String, Object> m = new HashMap<>();
         m.put("stockId", r[0]);
         m.put("itemDescription", r[1]);
         m.put("quantity", r[2]);
         return m;
     }).toList();
 }

 @Transactional(readOnly = true)
 public List<Map<String, Object>> getSerialsOnly(String poNumber, String officeId) {
     List<Object[]> rows = itemLocationRepository.fetchSerialDetails(poNumber, officeId);

     return rows.stream().map(r -> {
         Map<String, Object> m = new HashMap<>();
         m.put("stockId", r[0]);
         m.put("serialNumber", r[1]);
         m.put("status", r[2] == null ? "" : r[2].toString());
         return m;
     }).toList();
 }

 @Autowired
 private InstallationRepository installationRepository;

 @Autowired
 private EngineerRepository engineerRepository;

// @Transactional
// public void updateInstallationStatus(
//         String engineerId,
//         List<SerialStatusUpdate> updates) {
//
//     if (engineerId == null || engineerId.isBlank()) {
//         throw new IllegalArgumentException("Engineer ID cannot be empty.");
//     }
//     if (updates == null || updates.isEmpty()) {
//         throw new IllegalArgumentException("Serial status list cannot be empty.");
//     }
//
//     // Fetch engineer
//     Engineer eng = engineerRepository.findById(engineerId)
//             .orElseThrow(() -> new IllegalArgumentException("Engineer not found: " + engineerId));
//
//     String engineerName = eng.getName() == null ? engineerId : eng.getName();
//     LocalDate today = LocalDate.now();
//
//     // We'll remember the PO to optionally compute PO-level summary later
//     String poNumberFromFirst = updates.get(0).getPoNumber();
//
//     for (SerialStatusUpdate update : updates) {
//
//         String po = update.getPoNumber();
//         String stockId = update.getStockId();
//         String serial = update.getSerialNumber();
//         String office = update.getCustomerOfficeId();
//         String newStatus = update.getStatus();
//         String remarks = update.getRemarks() == null ? "" : update.getRemarks().trim();
//
//         // Defensive: required fields present
//         if (po == null || stockId == null || serial == null || office == null) {
//             throw new IllegalArgumentException("poNumber, stockId, serialNumber and customerOfficeId are required for each update");
//         }
//
//         // 1) Update only that exact item_location row using repository method
//         int updated = itemLocationRepository.updateStatusForSingleSerial(
//                 po, stockId, serial, office, newStatus
//         );
//
//         if (updated <= 0) {
//             // Nothing was updated — fail early so you can inspect and fix data mismatch
//             throw new IllegalArgumentException("Failed to update ItemLocation - row not found for serial: " + serial
//                     + " (po=" + po + ", stock=" + stockId + ", office=" + office + ")");
//         }
//
//         // 2) Create installation log entry for every status change (consistent audit)
//         InstallationId instId = new InstallationId(today, serial, po);
//
//         Installation inst = new Installation();
//         inst.setId(instId);
//
//         String finalRemark = (remarks.isEmpty() ? "" : remarks + " | ")
//                 + "Status set to " + newStatus + " by " + engineerName + " on " + today;
//
//         inst.setRemarks(finalRemark);
//         // set engineer foreign key by attaching the entity reference (non-null)
//         inst.setEngineer(eng);
//
//         installationRepository.save(inst);
//     }
//
//     // 3) OPTIONAL: compute PO-level completeness (do not mass update serial rows)
//     List<ItemLocation> allRows = itemLocationRepository.findByIdPoNumber(poNumberFromFirst);
//
//     boolean allDone = allRows.stream().allMatch(row -> "DONE".equalsIgnoreCase(row.getStatus()));
//
//     // log to console — if you want to update a separate PO header table, do that (but not item_location)
//     System.out.println("PO " + poNumberFromFirst + " completion status: " + (allDone ? "ALL_DONE" : "PARTIAL"));
//
//     // IF you have a PO header table and want to update it, update that table here (safe)
// }

 @Transactional
 public void updateInstallationStatus(
         String engineerId,
         List<SerialStatusUpdate> updates) {

     if (engineerId == null || engineerId.isBlank()) {
         throw new IllegalArgumentException("Engineer ID cannot be empty.");
     }

     if (updates == null || updates.isEmpty()) {
         throw new IllegalArgumentException("Serial status list cannot be empty.");
     }

     // Fetch engineer
     Engineer eng = engineerRepository.findById(engineerId)
             .orElseThrow(() -> new IllegalArgumentException("Engineer not found: " + engineerId));

     String engineerName = eng.getName() == null ? engineerId : eng.getName();
     LocalDate today = LocalDate.now();

     String poNumberFromFirst = updates.get(0).getPoNumber();

     for (SerialStatusUpdate update : updates) {

         String po = update.getPoNumber();
         String stockId = update.getStockId();
         String serial = update.getSerialNumber();
         String office = update.getCustomerOfficeId();
         String newStatus = update.getStatus();
         String remarks = update.getRemarks() == null ? "" : update.getRemarks().trim();

         // Required field validation
         if (po == null || stockId == null || serial == null || office == null) {
             throw new IllegalArgumentException(
                     "poNumber, stockId, serialNumber and customerOfficeId are required for each update");
         }

         // =====================================================
         // 1️⃣ UPDATE STATUS ONLY
         // =====================================================
         int updated = itemLocationRepository.updateStatusForSingleSerial(
                 po, stockId, serial, office, newStatus
         );

         if (updated <= 0) {
             throw new IllegalArgumentException(
                     "Failed to update ItemLocation - row not found for serial: " + serial
                             + " (po=" + po + ", stock=" + stockId + ", office=" + office + ")");
         }

         // =====================================================
         // 2️⃣ WARRANTY + INSTALLATION DATE LOGIC ⭐⭐⭐
         // =====================================================
         if ("DONE".equalsIgnoreCase(newStatus)) {

             ItemLocationId id = new ItemLocationId(po, stockId, serial);

             ItemLocation loc = itemLocationRepository.findById(id)
                     .orElseThrow(() ->
                             new IllegalArgumentException("ItemLocation not found after update"));

             // ✔ Save warranty date if provided
             if (update.getWarrentyDate() != null &&
                 !update.getWarrentyDate().isBlank()) {

                 loc.setWarrentyDate(LocalDate.parse(update.getWarrentyDate()));
             }

             // ✔ Set installation date ONLY FIRST TIME
             if (loc.getInstallationDate() == null) {
                 loc.setInstallationDate(today);
             }

             itemLocationRepository.save(loc);
         }

         // =====================================================
         // 3️⃣ INSTALLATION AUDIT LOG (UNCHANGED)
         // =====================================================
         InstallationId instId = new InstallationId(today, serial, po);

         Installation inst = new Installation();
         inst.setId(instId);

         String finalRemark = (remarks.isEmpty() ? "" : remarks + " | ")
                 + "Status set to " + newStatus + " by " + engineerName + " on " + today;

         inst.setRemarks(finalRemark);
         inst.setEngineer(eng);

         installationRepository.save(inst);
     }

     // =====================================================
     // 4️⃣ OPTIONAL PO COMPLETION CHECK
     // =====================================================
     List<ItemLocation> allRows =
             itemLocationRepository.findByIdPoNumber(poNumberFromFirst);

     boolean allDone =
             allRows.stream()
                     .allMatch(row -> "DONE".equalsIgnoreCase(row.getStatus()));

     System.out.println(
             "PO " + poNumberFromFirst +
                     " completion status: " +
                     (allDone ? "ALL_DONE" : "PARTIAL"));
 }
 
 public List<OemWorkResponseDto> getGroupedOemWorksByStatus(String status) {

	    // Fetch flat list from repository (each row = one serial number)
	    List<OemWorkResponseDto> flatList = oemWorkRepository.findByStatus(status);

	    Map<String, OemWorkResponseDto> groupedMap = new HashMap<>();

	    for (OemWorkResponseDto row : flatList) {

	        // Group key = referenceNo + poNumber + oemId
	        String key = row.getReferenceNo() + "_" + row.getPoNumber() + "_" + row.getOemId();

	        if (!groupedMap.containsKey(key)) {
	            // Create base DTO (without serial list)
	            OemWorkResponseDto base = new OemWorkResponseDto(
	                    row.getReferenceNo(),
	                    row.getPoNumber(),
	                    null,                 // 🚨 We'll fill serial list separately
	                    row.getOemId(),
	                    row.getOemName(),
	                    row.getStatus(),
	                    row.getReferenceDate(),
	                    row.getStatusDate(),
	                    row.getInstallationDate(),
	                    row.getPdfPath()
	            );

	            // Create list inside DTO
	            base.setSerialNumberList(new ArrayList<>());

	            groupedMap.put(key, base);
	        }

	        // Add serial into list
	        groupedMap.get(key).getSerialNumberList().add(row.getSerialNumber());
	    }

	    return new ArrayList<>(groupedMap.values());
	}

 
 
// ===============================
// SAVE REFERRED TO OEM (POST)
// ===============================
@Transactional
public Map<String, Object> updateOemWork(OemWorkUpdateDto dto, MultipartFile pdf) {

    Map<String, Object> response = new HashMap<>();

    if (dto.getReferenceNo() == null || dto.getReferenceNo().isBlank()) {
        return Map.of("status", "error", "message", "Reference number is required.");
    }

    // Fetch existing reference
    List<OemWork> existingList = oemWorkRepository.findByOemRefNumber(dto.getReferenceNo());
    if (existingList.isEmpty()) {
        return Map.of("status", "error", "message", "Reference not found.");
    }

    String currentStatus = existingList.get(0).getStatus();

    // Handle PDF upload
    String pdfPath = null;
    try {
        if (pdf != null && !pdf.isEmpty()) {
//            String folder = "/home/agray/Desktop/tempUploads/ir/";
            String folder = "D:/IR/";
            File dir = new File(folder);
            if (!dir.exists()) dir.mkdirs();

            String fileName = dto.getReferenceNo() + "_" + System.currentTimeMillis() + ".pdf";
            File destination = new File(dir, fileName);
            pdf.transferTo(destination);

            pdfPath = destination.getAbsolutePath();
        }
    } catch (Exception e) {
        e.printStackTrace();
        return Map.of("status","error","message","Failed to upload PDF");
    }

    // REFERRED → DONE
    if ("REFERRED_TO_OEM".equalsIgnoreCase(currentStatus)) {

        for (OemWork w : existingList) {
            w.setStatus("DONE");
            w.setStatusChangeDate(dto.getStatusDate());
            w.setOemInstallationDate(dto.getInstallationDate());
            if (pdfPath != null) w.setPdfPath(pdfPath);
        }

        oemWorkRepository.saveAll(existingList);

        // update ItemLocation
        existingList.forEach(w -> {
            itemLocationRepository.updateStatusForSerial(
                    w.getId().getPoNumber(),
                    w.getId().getSerialNumber(),
                    "DONE"
            );
        });

        return Map.of("status", "success", "message", "OEM reference updated to DONE.");
    }

    // DONE → edit
    if ("DONE".equalsIgnoreCase(currentStatus)) {

        for (OemWork w : existingList) {
            w.setOemInstallationDate(dto.getInstallationDate());
            w.setStatusChangeDate(dto.getStatusDate());
            if (pdfPath != null) w.setPdfPath(pdfPath);
        }

        oemWorkRepository.saveAll(existingList);

        return Map.of("status", "success", "message", "OEM DONE case updated.");
    }

    return Map.of("status","error","message","Invalid OEM status.");
}

@Transactional(readOnly = true)
public List<AvailableTaskDto> getInstallationCompleteTasks() {

    List<Object[]> rows = itemLocationRepository.findInstallationDoneTasks();
    List<AvailableTaskDto> result = new ArrayList<>();

    for (Object[] r : rows) {

        String poNumber = (String) r[0];
        String customerId = (String) r[1];
        String officeId = (String) r[9];

        // ✅ Check if IR is accepted by customer (approved)
        boolean irApproved = irUploadRepository
                .existsByIdPoNumberAndIdCustomerIdAndIdCustomerOfficeIdAndIrApprovalDateIsNotNull(
                        poNumber, customerId, officeId
                );

        if (irApproved) {
            // ❌ Skip — already moved to Installation Completed
            continue;
        }

        // Build DTO
        AvailableTaskDto dto = new AvailableTaskDto();
        dto.setPoNumber(poNumber);
        dto.setCustomerId(customerId);
        dto.setCustomerName((String) r[2]);
        dto.setAddressLine1((String) r[3]);
        dto.setAddressLine2((String) r[4]);
        dto.setDistrict((String) r[5]);
        dto.setState((String) r[6]);
        dto.setPinCode(
        	    r[7] != null ? ((Number) r[7]).intValue() : null
        	);
        dto.setQuantity(((Number) r[8]).longValue());
        dto.setCustomerOfficeId(officeId);
        dto.setEngineerName(r[10] != null ? (String) r[10] : "—");

        result.add(dto);
    }

    return result;
}


@Transactional(readOnly = true)
public List<AvailableTaskDto> getPendingCustomerApprovals() {

    List<Object[]> rows = irUploadRepository.findPendingIrUploads();

    List<AvailableTaskDto> result = new ArrayList<>();

    for (Object[] r : rows) {
        String po = (String) r[0];
        String customerId = (String) r[1];
        String officeId = (String) r[2];
        String pdfPath = (String) r[3];
        LocalDate signDate = (LocalDate) r[4];

        // Fetch customer + office details using existing repository methods
        CustomerMaster c = getCustomerById(customerId);
        CustomerOfficeMaster o = getCustomerOfficeById(officeId);

        AvailableTaskDto dto = new AvailableTaskDto();
        dto.setPoNumber(po);
        dto.setCustomerId(customerId);
        dto.setCustomerName(c.getCustomerName());
        dto.setAddressLine1(o.getOfficeAddress1());
        dto.setAddressLine2(o.getOfficeAddress2());
        dto.setDistrict(o.getOfficeDistrict());
        dto.setState(o.getOfficeState());
        dto.setPinCode(Integer .valueOf(o.getOfficePincode()));
        dto.setCustomerOfficeId(officeId);
        dto.setQuantity(0L); // Not needed, set 0
        dto.setEngineerName(""); // Not needed

        // Attach extra fields for frontend
        dto.setPdfPath(pdfPath);
        dto.setIrSignDate(signDate);

        result.add(dto);
    }

    return result;
}

@Autowired
private IrUploadRepository irUploadRepository;

@Transactional
public void approveIr(String po, String custId, String officeId, LocalDate signDate) {
    int updated = irUploadRepository.approveIr(po, custId, officeId, signDate, LocalDate.now());

    if (updated == 0)
        throw new IllegalArgumentException("IR not found or already processed.");
}

@Transactional
public void rejectIr(String po, String custId, String officeId, LocalDate signDate) {
    int updated = irUploadRepository.rejectIr(po, custId, officeId, signDate, LocalDate.now());

    if (updated == 0)
        throw new IllegalArgumentException("IR not found or already processed.");
}

@Transactional(readOnly = true)
public File getIrPdf(String po, String custId, String officeId, LocalDate signDate) {
    String path = irUploadRepository.getPdfPath(po, custId, officeId, signDate)
            .orElseThrow(() -> new IllegalArgumentException("PDF not found"));

    return new File(path);
}

@Transactional(readOnly = true)
public List<AvailableTaskDto> getInstallationCompletedTasks() {

    List<Object[]> rows = itemLocationRepository.findInstallationCompletedTasks();
    List<AvailableTaskDto> result = new ArrayList<>();

    for (Object[] r : rows) {

        AvailableTaskDto dto = new AvailableTaskDto();

        dto.setPoNumber((String) r[0]);
        dto.setCustomerId((String) r[1]);
        dto.setCustomerName((String) r[2]);
        dto.setAddressLine1((String) r[3]);
        dto.setAddressLine2((String) r[4]);
        dto.setDistrict((String) r[5]);
        dto.setState((String) r[6]);
        dto.setPinCode(
        	    r[7] != null ? ((Number) r[7]).intValue() : null
        	);
        dto.setQuantity(((Number) r[8]).longValue());
        dto.setCustomerOfficeId((String) r[9]);
        dto.setEngineerName(r[10] != null ? (String) r[10] : "—");

        // ----------------------------------------------------
        // 🔥 FIX AGAIN: Safe conversion for approval date
        // ----------------------------------------------------
        Object approvalDateObj = r[11];

        try {
            if (approvalDateObj == null) {
                dto.setIrSignDate(null);
            }
            else if (approvalDateObj instanceof java.sql.Date sqlDate) {
                dto.setIrSignDate(sqlDate.toLocalDate());
            }
            else if (approvalDateObj instanceof java.sql.Timestamp ts) {
                dto.setIrSignDate(ts.toLocalDateTime().toLocalDate());
            }
            else if (approvalDateObj instanceof LocalDate ld) {
                dto.setIrSignDate(ld);
            }
            else if (approvalDateObj instanceof String s && !s.isBlank()) {
                dto.setIrSignDate(LocalDate.parse(s));
            }
            else {
                dto.setIrSignDate(null);
            }
        } catch (Exception e) {
            System.err.println("⚠️ Failed to convert approvalDate: " + approvalDateObj);
            dto.setIrSignDate(null);
        }

        result.add(dto);
    }

    return result;
}

@Transactional(readOnly = true)
public String getOemPdfForSerial(String poNumber, String serialNumber) {

    List<OemWork> list = oemWorkRepository.findByPoNumber(poNumber);

    return list.stream()
            .filter(w -> w.getId().getSerialNumber().equals(serialNumber))
            .filter(w -> "DONE".equalsIgnoreCase(w.getStatus()))
            .map(OemWork::getPdfPath)
            .filter(path -> path != null && !path.isBlank())
            .findFirst()
            .orElse(null);
}

@Transactional(readOnly = true)
public List<Map<String, Object>> getCompletedSerialDetails(
        String poNumber,
        String officeId,
        String customerId,
        LocalDate ignoredAcceptedDate   // no longer used
) {

    // 1️⃣ Fetch serial + stock + description for this PO
    List<Object[]> rows = itemLocationRepository.findCompletedSerialDetails(poNumber);

    // 2️⃣ Fetch ALL approved IRs for this PO + office + customer
    List<IrUpload> approvedIrs =
            irUploadRepository.findAllApprovedIrForTask(poNumber, customerId, officeId);

    // Convert IR to simple DTO list for frontend
    List<Map<String, Object>> irList = new ArrayList<>();

    for (IrUpload ir : approvedIrs) {
        Map<String, Object> irMap = new HashMap<>();
        irMap.put("signDate", ir.getId().getIrSignDate());
        irMap.put("pdfPath", ir.getInstallationPdfPath());
        irMap.put("signedBy", ir.getIrSignedBy());
        irMap.put("designation", ir.getDesignation());
        irList.add(irMap);
    }

    // 3️⃣ Build final response for each serial
    List<Map<String, Object>> result = new ArrayList<>();

    for (Object[] r : rows) {

        String stockId       = (String) r[3];
        String serialNumber  = (String) r[4];
        String status        = (String) r[5];
        String description   = (String) r[6];

        Map<String, Object> row = new HashMap<>();

        row.put("stockId", stockId);
        row.put("serialNumber", serialNumber);
        row.put("status", status);
        row.put("itemDescription", description);

        // 🔥 NEW: add all approved IR PDFs (list)
        row.put("irPdfs", irList);

        // 🔥 OEM PDF for this serial
        row.put("oemPdf", getOemPdfForSerial(poNumber, serialNumber));

        result.add(row);
    }

    return result;
}

@Autowired
private CustomerOfficeMasterRepository customerOfficeRepo;

public List<String> getDistrictsByPo(String poNumber) {

    // Step 1: Fetch distinct customerOfficeIds
    List<String> officeIds =
            itemLocationRepository.findDistinctOfficeIdsByPo(poNumber);

    if (officeIds == null || officeIds.isEmpty()) {
        return List.of();
    }

    // Step 2: Fetch distinct districts for those office IDs
    List<String> districts =
            customerOfficeRepo.findDistrictsForOffices(officeIds);

    return districts;
}

@Autowired
private StockRepository stockRepository;

public List<ItemLocationResponseDto> getItemsByPoAndDistrict(String poNumber, String district) {

    // ------------------------------
    // STEP 1: Get all officeIds for this PO
    // ------------------------------
    List<String> officeIdsForPo =
            itemLocationRepository.findDistinctOfficeIdsByPo(poNumber);

    if (officeIdsForPo == null || officeIdsForPo.isEmpty()) {
        return List.of();
    }

    // ------------------------------
    // STEP 2: Filter officeIds by district
    // ------------------------------
    List<String> filteredOfficeIds =
            customerOfficeRepo.findOfficeIdsByDistrict(district, officeIdsForPo);

    if (filteredOfficeIds == null || filteredOfficeIds.isEmpty()) {
        return List.of();
    }

    // ------------------------------
    // STEP 3: Get ItemLocation rows for PO + officeIds
    // ------------------------------
    List<ItemLocation> itemLocations =
            itemLocationRepository.findItemsByPoAndOfficeIds(poNumber, filteredOfficeIds);

    if (itemLocations == null || itemLocations.isEmpty()) {
        return List.of();
    }

    // ------------------------------
    // STEP 4: Build DTO list
    // ------------------------------
    List<ItemLocationResponseDto> responseList = new java.util.ArrayList<>();

    for (ItemLocation il : itemLocations) {

        String stockId = il.getId().getStockId();

        // Fetch Stock description using composite key (stockId + poNumber)
        Stock stock = stockRepository.findStock(stockId, poNumber);

        // Fetch address from CustomerOfficeMaster
        CustomerOfficeMaster office = il.getCustomerOfficeMaster();

        ItemLocationResponseDto dto = new ItemLocationResponseDto();

        dto.setPoNumber(poNumber);
        dto.setStockId(stockId);
        dto.setSerialno(il.getId().getSerialNumber());

        dto.setDescription(stock != null ? stock.getItemDescription() : "");

        if (office != null) {
            dto.setAddress1(office.getOfficeAddress1());
            dto.setAddress2(office.getOfficeAddress2());
            dto.setState(office.getOfficeState());
            dto.setDistrict(office.getOfficeDistrict());
            dto.setPincode(
                office.getOfficePincode() != null 
                ? office.getOfficePincode().toString() 
                : ""
            );
            dto.setCustomerOfficeId(office.getCustomerOfficeId());
        }

        dto.setCustomerId(
        	    il.getCustomerMaster() != null
        	    ? il.getCustomerMaster().getCustomerID()   // <-- FIXED
        	    : null
        	);

        // Default FE flags
        dto.setOtherAddress(false);
        dto.setCustomerOrOfficeAddress("Office");

        responseList.add(dto);
    }

    return responseList;
}

@Autowired
private CustomerOfficeMasterRepository customerOfficeRepository;

public void updateItemLocations(ItemLocationRequestDto dto) {

    String poNumber = dto.getPurchaseOrderId();

    for (ItemLocationRequestDto.ItemLocationItemsDto item : dto.getItems()) {

        // Build Composite Key
        ItemLocationId id = new ItemLocationId(
            poNumber,
            item.getStockId(),
            item.getSerialNo()  // POST-SWAP serial
        );

        ItemLocation il = itemLocationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Item not found in item_location for: " + id
                ));

        // Update customerOfficeId
        CustomerOfficeMaster office = customerOfficeRepository
                .findById(item.getCustomerOfficeId())
                .orElseThrow(() -> new RuntimeException(
                        "Invalid customerOfficeId: " + item.getCustomerOfficeId()
                ));

        il.setCustomerOfficeMaster(office);

        // Save
        itemLocationRepository.save(il);
    }
}

//============================================================
//OPTION B: Installation Not Done - Summary View
//============================================================
public List<ItemStatusSummary> getStatusSummary(String poNumber, String customerOfficeId) {

    List<Object[]> rows = itemLocationRepository.getStatusSummary(poNumber, customerOfficeId);

    List<ItemStatusSummary> result = new ArrayList<>();

    if (rows == null || rows.isEmpty()) {
        System.out.println("⚠️ No summary found");
        return result;
    }

    for (Object[] r : rows) {

        // Debug print
        System.out.println("SUMMARY ROW => " + Arrays.toString(r));

        ItemStatusSummary dto = new ItemStatusSummary(
                r[0] != null ? r[0].toString() : "Unknown",  // itemDescription
                r[1] != null ? ((Number) r[1]).intValue() : 0,  // doneCount
                r[2] != null ? ((Number) r[2]).intValue() : 0,  // notDoneCount
                r[3] != null ? ((Number) r[3]).intValue() : 0,  // helpCount
                r[4] != null ? ((Number) r[4]).intValue() : 0   // totalCount
        );

        result.add(dto);
    }

    return result;
}

//[[[[[[[[[[[[[[[[[new code dec 31]]]]]]]]]]]]]]]]]

@Autowired
private AnalysisPoRepository analysisPORepository;

@Autowired
private AnalysisJobWorkRepository analysisJobWorkRepository;

@Transactional
public Map<String, Object> getStatusSummaryWithJobWork(String poNumber, String customerOfficeId) {

    Map<String, Object> response = new LinkedHashMap<>();

    // ---- 1️⃣ Fetch item summary ----
    List<ItemStatusSummary> summaryList = getStatusSummary(poNumber, customerOfficeId);
    response.put("itemSummary", summaryList);

    // ---- 2️⃣ Fetch analysisPO using PO Number ----
    AnalysisPo analysisPo = analysisPORepository.findAnalysisIdByPoNumber(poNumber);

    List<Map<String, Object>> jobWorkList = new ArrayList<>();

    if (analysisPo != null) {

        // ---- 3️⃣ Fetch job work list using analysisId ----
        List<AnalysisJobWork> jobs = analysisJobWorkRepository.findByAnalysisId(analysisPo.getAnalysisId());

        jobWorkList = jobs.stream().map(j -> {
            Map<String, Object> job = new HashMap<>();
            job.put("jobWorkId", j.getJobWorkId());            // <-- ADDED
            job.put("sno", j.getSno());
            job.put("description", j.getDescription());
            job.put("startDate", j.getTentativeStartDate());
            job.put("endDate", j.getTentativeDate());
            job.put("estimatedCost", j.getEstimatedPrice());
            return job;
        }).toList();
    }

    // ---- 4️⃣ Add list to response ----
    response.put("jobWork", jobWorkList);

    return response;
}

@Transactional
public void saveJobWorkCompletionDates(List<JobWorkCompletionDto> payload) {

    if (payload == null || payload.isEmpty()) {
        throw new IllegalArgumentException("Job work completion payload is empty");
    }

    for (JobWorkCompletionDto dto : payload) {

        // -----------------------------
        // 1️⃣ Basic validation
        // -----------------------------
        if (dto.getPoNumber() == null || dto.getPoNumber().isBlank()) {
            throw new IllegalArgumentException("PO number is required");
        }
        if (dto.getCustomerOfficeId() == null || dto.getCustomerOfficeId().isBlank()) {
            throw new IllegalArgumentException("Customer office ID is required");
        }
        if (dto.getEngineerId() == null || dto.getEngineerId().isBlank()) {
            throw new IllegalArgumentException("Engineer ID is required");
        }
        if (dto.getJobWorkId() == null || dto.getJobWorkId().isBlank()) {
            throw new IllegalArgumentException("Job work ID is required");
        }
        if (dto.getCompletionDate() == null) {
            continue; // skip empty rows safely
        }

        // -----------------------------
        // 2️⃣ FETCH EXISTING ASSIGNMENTS
        // -----------------------------
        List<EngineerJobWorkAssignment> assignments =
                jobWorkAssignmentRepository
                        .findByIdPoNumberAndIdOfficeIdAndIdEngineerIdAndIdJobWorkId(
                                dto.getPoNumber(),
                                dto.getCustomerOfficeId(),
                                dto.getEngineerId(),
                                dto.getJobWorkId()
                        );

        if (assignments.isEmpty()) {
            throw new IllegalStateException(
                    "No job work assignment found for JobWorkId: " + dto.getJobWorkId()
            );
        }

        // -----------------------------
        // 3️⃣ UPDATE COMPLETION DATE
        // -----------------------------
        for (EngineerJobWorkAssignment assignment : assignments) {
            assignment.setCompletionDate(dto.getCompletionDate());
        }

        // -----------------------------
        // 4️⃣ SAVE (UPDATE ONLY)
        // -----------------------------
        jobWorkAssignmentRepository.saveAll(assignments);
    }
}

@Autowired
private JobWorkExpenditureRepository jobWorkExpenditureRepository;	

@Transactional
public void saveJobWorkExpenditure(
        String jobWorkId,
        String poNumber,
        String agencyBillNo,
        LocalDate billDate,
        Double amount,
        String billFilePath
) {

    // -----------------------------
    // 1️⃣ Basic validations
    // -----------------------------
    if (jobWorkId == null || jobWorkId.isBlank()) {
        throw new IllegalArgumentException("Job Work ID is required");
    }
    if (poNumber == null || poNumber.isBlank()) {
        throw new IllegalArgumentException("PO Number is required");
    }
    if (agencyBillNo == null || agencyBillNo.isBlank()) {
        throw new IllegalArgumentException("Agency Bill No is required");
    }
    if (billDate == null) {
        throw new IllegalArgumentException("Bill Date is required");
    }
    if (amount == null || amount <= 0) {
        throw new IllegalArgumentException("Amount must be greater than zero");
    }

    // -----------------------------
    // 2️⃣ Generate Expenditure ID (JWE1, JWE2…)
    // -----------------------------
    String lastId = jobWorkExpenditureRepository.findLastExpenditureId(); // e.g. JWE12
    int nextId = 1;

    if (lastId != null) {
        nextId = Integer.parseInt(lastId.replace("JWE", "")) + 1;
    }

    String newExpenditureId = "JWE" + nextId;

    // -----------------------------
    // 3️⃣ Build entity
    // -----------------------------
    JobWorkExpenditure expenditure = new JobWorkExpenditure();

    expenditure.setExpenditureId(newExpenditureId);
    expenditure.setJobWorkId(jobWorkId);
    expenditure.setPoNumber(poNumber);
    expenditure.setAgencyBillNo(agencyBillNo);
    expenditure.setBillDate(billDate);
    expenditure.setAmount(amount);
    expenditure.setBillFilePath(billFilePath);

    // -----------------------------
    // 4️⃣ Save
    // -----------------------------
    jobWorkExpenditureRepository.save(expenditure);
}



}

