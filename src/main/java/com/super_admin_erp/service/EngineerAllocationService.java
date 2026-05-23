////package com.super_admin_erp.service;
////
////import com.super_admin_erp.dto.SerialAssignmentRequestDto;
////import com.super_admin_erp.dto.AssignmentResponse;
////import com.super_admin_erp.dto.AvailableTaskDto;
////import com.super_admin_erp.dto.EngineerTaskDto;
////import com.super_admin_erp.dto.EngineerTaskItemDetailDto;
////import com.super_admin_erp.dto.InstallationStatusPayload;
////import com.super_admin_erp.dto.InstallationTaskViewDto; 
////import com.super_admin_erp.dto.SerialStatusUpdate;
////import com.super_admin_erp.dto.SerialsDetailDto;
////import com.super_admin_erp.model.Engineer;
////import com.super_admin_erp.model.ItemEngineerAssignment;
////import com.super_admin_erp.model.ItemEngineerAssignmentId;
////import com.super_admin_erp.model.ItemLocation;
////import com.super_admin_erp.model.ItemLocationId;
////import com.super_admin_erp.repository.EngineerRepository;
////import com.super_admin_erp.repository.ItemEngineerAssignmentRepository;
////import com.super_admin_erp.repository.ItemLocationRepository;
////
////import org.springframework.beans.factory.annotation.Autowired;
////import org.springframework.stereotype.Service;
////import org.springframework.transaction.annotation.Transactional;
////import org.springframework.util.StringUtils;
////
////import java.time.LocalDate;
////import java.util.ArrayList;
////import java.util.List;
////import java.util.Map;
////import java.util.Optional;
////import java.util.stream.Collectors;
////
////@Service
////public class EngineerAllocationService {
////
////    // --------------------------------------------------------------------------
////    // 1. UPDATED STATUS CONSTANTS
////    // --------------------------------------------------------------------------
////    private static final String STATUS_WAITING_ALLOCATION = "WAITING_ALLOCATION";
////    private static final String STATUS_ASSIGNED = "ASSIGNED";         
////    private static final String STATUS_IN_PROGRESS = "IN_PROGRESS";   
////    private static final String STATUS_DONE = "DONE";                 
////    private static final String STATUS_NOT_DONE = "NOT_DONE";         
////
////    @Autowired
////    private ItemLocationRepository itemLocationRepository;
////
////    @Autowired
////    private ItemEngineerAssignmentRepository itemEngineerAssignmentRepository;
////
////    @Autowired
////    private EngineerRepository engineerRepository;
////
////    // --------------------------------------------------------------------------
////    // 2. ADMIN TASK ALLOCATION 
////    // --------------------------------------------------------------------------
////    @Transactional
////    public AssignmentResponse assignSerialsToEngineer(SerialAssignmentRequestDto request) {
////        
////        // --- Validation ---
////        if (request.getAssignedItems() == null || request.getAssignedItems().isEmpty()) {
////            throw new IllegalArgumentException("No items were selected for assignment.");
////        }
////        if (request.getEngineerIds() == null || request.getEngineerIds().isEmpty()) {
////            throw new IllegalArgumentException("At least one engineer must be selected for assignment.");
////        }
////
////        LocalDate fromDate = request.getFromDate();
////        LocalDate toDate = request.getToDate();
////
////        String poNumber = StringUtils.trimWhitespace(request.getPoNumber());
////        String addressLine1 = StringUtils.trimWhitespace(request.getAddressLine1());
////        String addressLine2 = StringUtils.trimWhitespace(request.getAddressLine2());
////        String district = StringUtils.trimWhitespace(request.getDistrict());
////        String challanId = StringUtils.trimWhitespace(request.getChallanId());
////        
////        // --- CONFLICT CHECK PRIORITY 1: Existing Assignment Warning ---
////        if (Boolean.FALSE.equals(request.getForceAssignment())) { 
////            List<ItemEngineerAssignment> existingAssignments = 
////                itemEngineerAssignmentRepository.findAnyAssignmentByLocationKeys(
////                    poNumber, challanId, district, addressLine1, addressLine2
////                );
////            
////            Optional<ItemEngineerAssignment> existingAssignmentOpt = existingAssignments.stream().findFirst();
////
////            if (existingAssignmentOpt.isPresent()) {
////                ItemEngineerAssignment existingAssignment = existingAssignmentOpt.get();
////                
////                String existingEngineerId = existingAssignment.getId().getEngineerId();
////                String existingEngineerName = engineerRepository.findById(existingEngineerId)
////                    .map(Engineer::getName)
////                    .orElse(existingEngineerId); 
////                
////                String message = String.format(
////                    "This task (PO: %s, District: %s) has been already assigned to engineer %s (ID: %s) from %s to %s. Do you still wish to assign it to the new engineer(s)?",
////                    poNumber, district, existingEngineerName, existingEngineerId,
////                    existingAssignment.getFromDate(), existingAssignment.getToDate()
////                );
////                
////                return new AssignmentResponse("warning", message, false);
////            }
////        }
////        
////        // --- CONFLICT CHECK PRIORITY 2: Date Overlap Conflict ---
////        if (Boolean.FALSE.equals(request.getForceAssignment())) { 
////            
////            String primaryEngineerId = request.getEngineerIds().get(0);
////            
////            List<ItemEngineerAssignment> conflicts = itemEngineerAssignmentRepository.findOverlappingAssignmentsForEngineer(
////                primaryEngineerId, fromDate, toDate
////            ); 
////            
////            if (!conflicts.isEmpty()) {
////                ItemEngineerAssignment conflictingAssignment = conflicts.get(0);
////                ItemLocation conflictingItem = conflictingAssignment.getItemLocation();
////
////                String conflictingEngineerId = conflictingAssignment.getId().getEngineerId();
////                String engineerName = engineerRepository.findById(conflictingEngineerId)
////                    .map(Engineer::getName) 
////                    .orElse(conflictingEngineerId); 
////                
////                String message = String.format(
////                    "Engineer %s is already assigned to a task at a different location (PO: %s, District: %s) overlapping dates %s to %s. ", 
////                    engineerName, conflictingItem.getId().getPurchaseOrderId(),
////                    conflictingItem.getDistrict(), conflictingAssignment.getFromDate(), 
////                    conflictingAssignment.getToDate()
////                );
////                
////                return new AssignmentResponse("conflict", message, false);
////            }
////        }
////
////        // --- Assignment Records Creation ---
////        String customerNameForUpdate = StringUtils.trimWhitespace(request.getCustomerName());
////        List<ItemEngineerAssignment> newAssignments = new ArrayList<>();
////        int totalAssignmentsCreated = 0;
////        int totalAssignmentsAttempted = request.getAssignedItems().size() * request.getEngineerIds().size();
////
////        
////        for (SerialAssignmentRequestDto.ItemSerialDetailDto item : request.getAssignedItems()) {
////            ItemLocationId itemLocationKey = new ItemLocationId(poNumber, item.getStockId().trim().toUpperCase(), challanId, item.getSerialNumber().trim());
////            Optional<ItemLocation> itemLocationOpt = itemLocationRepository.findById(itemLocationKey);
////
////            if (itemLocationOpt.isEmpty()) continue; 
////            ItemLocation itemLocation = itemLocationOpt.get();
////
////            if (StringUtils.hasText(customerNameForUpdate) && !customerNameForUpdate.equals(itemLocation.getCustomerName())) {
////                 itemLocation.setCustomerName(customerNameForUpdate);
////            }
////
////            for (String engineerId : request.getEngineerIds()) {
////                ItemEngineerAssignmentId assignmentId = new ItemEngineerAssignmentId(poNumber, item.getStockId().trim().toUpperCase(), challanId, item.getSerialNumber().trim(), engineerId);
////                if (itemEngineerAssignmentRepository.findById(assignmentId).isPresent()) continue;
////
////                ItemEngineerAssignment assignment = new ItemEngineerAssignment();
////                assignment.setId(assignmentId);
////                assignment.setItemLocation(itemLocation); 
////                assignment.setFromDate(fromDate);
////                assignment.setToDate(toDate);
////                assignment.setStatus(STATUS_ASSIGNED); // Initial status
////                assignment.setAllocated(true);
////                assignment.setNotes("Assigned on " + LocalDate.now() + (Boolean.TRUE.equals(request.getForceAssignment()) ? " (Forced)" : ""));
////                
////                newAssignments.add(assignment);
////                totalAssignmentsCreated++;
////            }
////        }
////
////        itemEngineerAssignmentRepository.saveAll(newAssignments);
////
////        // --- Post-Assignment Response ---
////        if (totalAssignmentsCreated == totalAssignmentsAttempted) {
////            String message = String.format("Successfully created %d assignments across %d engineers.", totalAssignmentsCreated, request.getEngineerIds().size());
////            return new AssignmentResponse("success", message, false);
////        } else if (totalAssignmentsCreated > 0) {
////            String message = String.format("Partial assignment: Created %d assignments out of %d attempts. Some may have already existed.", totalAssignmentsCreated, totalAssignmentsAttempted);
////            return new AssignmentResponse("warning", message, false);
////        } else {
////            return new AssignmentResponse("error", "No new assignments were created. All selected combinations may have already been assigned.", true);
////        }
////    }
////
////    // --------------------------------------------------------------------------
////    // 3. ENGINEER TASK READ/UPDATE (Logic remains unchanged)
////    // --------------------------------------------------------------------------
////
////    @Transactional(readOnly = true)
////    public List<EngineerTaskDto> getGroupedTasksByEngineer(String engineerId) {
////        return itemLocationRepository.findGroupedAssignedTasksByEngineerId(engineerId);
////    }
////
////    @Transactional(readOnly = true)
////    public List<EngineerTaskItemDetailDto> getItemDetailsForTask(
////        String engineerId, 
////        String poNumber, 
////        LocalDate fromDate) {
////        return itemLocationRepository.findItemDetailsForTask(engineerId, poNumber, fromDate);
////    }
////
////    @Transactional
////    public AssignmentResponse updateInstallationStatus(InstallationStatusPayload payload) {
////        
////        String poNumber = StringUtils.trimWhitespace(payload.getPoNumber());
////        List<SerialStatusUpdate> updates = payload.getUpdates();
////        
////        if (updates == null || updates.isEmpty() || StringUtils.isEmpty(poNumber)) {
////            throw new IllegalArgumentException("Payload must contain a valid PO Number and a list of serial updates.");
////        }
////        
////        int totalAssignmentsUpdated = 0;
////        
////        for (SerialStatusUpdate statusUpdate : updates) {
////            
////            String serialNumber = StringUtils.trimWhitespace(statusUpdate.getSerialNumber());
////            String newStatus = StringUtils.trimWhitespace(statusUpdate.getStatus());
////            String notes = statusUpdate.getNotes() != null ? statusUpdate.getNotes() : "";
////
////            if (StringUtils.isEmpty(serialNumber) || StringUtils.isEmpty(newStatus)) {
////                System.err.println("Skipping status update: Missing serial number or new status.");
////                continue;
////            }
////
////            // NOTE: Assuming itemEngineerAssignmentRepository.updateStatusForAllEngineersBySerialAndPO exists and works as expected.
////            int rows = itemEngineerAssignmentRepository.updateStatusForAllEngineersBySerialAndPO(
////                serialNumber, 
////                poNumber, 
////                newStatus,
////                notes
////            );
////
////            totalAssignmentsUpdated += rows;
////        }
////
////        if (totalAssignmentsUpdated > 0) {
////            return new AssignmentResponse("success", 
////                                          String.format("Successfully updated status for %d assignment records (across all engineers).", totalAssignmentsUpdated), 
////                                          false);
////        } else {
////            return new AssignmentResponse("error", 
////                                          "No matching assignments found for update. Check PO and Serial Numbers.", 
////                                          true);
////        }
////    }
////    
////    // --------------------------------------------------------------------------
////    // 4. ADMIN TASK TRACKING (Read Logic - Assigned Tasks) 🚀 UPDATED LOGIC
////    // --------------------------------------------------------------------------
////
////    @Transactional(readOnly = true)
////    public List<InstallationTaskViewDto> getAssignedTasksByStatus(String status) {
////        
////        String normalizedStatus = status.toUpperCase();
////
////        switch (normalizedStatus) {
////            
////            // 1. WAITING_ALLOCATION is handled by a separate endpoint/call flow.
////            case "WAITING_ALLOCATION":
////                 return List.of(); 
////
////            // 2. Installation Not Complete: At least one serial is NOT 'DONE'.
////            case "INSTALLATION_NOT_COMPLETE": 
////                return getTasksWhereAnySerialIsNotStatus(STATUS_DONE);
////
////            // 3. 🛑 UPDATED: Installation Done by Engineer (Ready for Review)
////            // Now calls the new method that EXCLUDES tasks with a PDF.
////            case "INSTALLATION_DONE_BY_ENGINEER":
////                return getTasksReadyForEngineerReview(STATUS_DONE);
////                
////            // 4. ✅ NEW: Customer Approval Uploads (Ready for Admin Approval)
////            // Calls the new method that INCLUDES tasks with a PDF.
////            case "CUSTOMER_APPROVAL_UPLOADS":
////                return getTasksReadyForCustomerApproval(STATUS_DONE);
////                
////            // 5. Installation Completed: Using the same logic for now.
////            case "INSTALLATION_COMPLETED":
////                return getTasksReadyForCustomerApproval(STATUS_DONE);
////                
////            default:
////                throw new IllegalArgumentException("Invalid status provided for assigned task lookup: " + status);
////        }
////    }
////
////    /**
////     * Implements the logic for '2. Installation Not Complete'.
////     * Retrieves tasks where AT LEAST ONE assigned serial is NOT in the specified status (e.g., NOT "DONE").
////     * @param notStatus The status to exclude (e.g., "DONE").
////     */
////    private List<InstallationTaskViewDto> getTasksWhereAnySerialIsNotStatus(String notStatus) {
////        
////        // 1. Find all assignments that are NOT in the target status (e.g., NOT DONE).
////        List<ItemEngineerAssignment> rawAssignments = 
////            itemEngineerAssignmentRepository.findByStatusNot(notStatus); 
////        
////        // 2. Group these assignments by the unique task identifier (PO|Address).
////        Map<String, List<ItemEngineerAssignment>> groupedByTask = rawAssignments.stream()
////            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
////
////        // 3. Extract one representative assignment from each group to represent the unique task.
////        List<ItemEngineerAssignment> distinctTasks = groupedByTask.values().stream()
////            .filter(assignments -> !assignments.isEmpty()) // Should not be empty based on rawAssignments
////            .map(assignments -> assignments.get(0)) 
////            .collect(Collectors.toList());
////
////        // Use 'true' to ensure all engineers assigned to that location/PO are grouped in the DTO.
////        return mapAssignmentsToViewDto(distinctTasks, true); 
////    }
////
////    /**
////     * Implements the logic for '3. Installation Done by Engineer'.
////     * Retrieves tasks where ALL assigned serials are in the specified status (e.g., "DONE").
////     * @param requiredStatus The status all serials must match (e.g., "DONE").
////     */
////    private List<InstallationTaskViewDto> getTasksWhereAllSerialsAreStatus(String requiredStatus) {
////        
////        // 1. Get ALL currently assigned assignments (excluding WAITING_ALLOCATION).
////        List<ItemEngineerAssignment> allAssignedAssignments = 
////            itemEngineerAssignmentRepository.findByStatusNot(STATUS_WAITING_ALLOCATION); 
////
////        // 2. Group ALL assignments by the unique task identifier (PO|Address).
////        Map<String, List<ItemEngineerAssignment>> groupedByTask = allAssignedAssignments.stream()
////            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
////
////        // 3. Filter groups where ALL assignments in that group are in the requiredStatus (e.g., "DONE").
////        List<ItemEngineerAssignment> tasksReadyForReview = groupedByTask.values().stream()
////            .filter(assignments -> !assignments.isEmpty() && assignments.stream()
////                .allMatch(a -> requiredStatus.equals(a.getStatus())))
////            .map(assignments -> assignments.get(0)) // Get one representative assignment
////            .collect(Collectors.toList());
////
////        // Use 'true' to ensure all engineers assigned to that location/PO are grouped in the DTO.
////        return mapAssignmentsToViewDto(tasksReadyForReview, true);
////    }
////
////    // --------------------------------------------------------------------------
////    // 5. STATUS REVIEW ACTION (Super-Admin Approval/Rejection)
////    // --------------------------------------------------------------------------
////
////    public static class TaskReviewRequestDto {
////        private String poNumber;
////        private String engineerId; // Kept for future use if needed, though not currently used in the logic below
////        private String action; // "APPROVE" or "REJECT"
////        
////        public String getPoNumber() { return poNumber; }
////        public void setPoNumber(String poNumber) { this.poNumber = poNumber; }
////        public String getAction() { return action; }
////        public void setAction(String action) { this.action = action; }
////    }
////
////
////    @Transactional
////    public AssignmentResponse reviewInstallationTask(TaskReviewRequestDto request) { 
////        String poNumber = StringUtils.trimWhitespace(request.getPoNumber());
////        String action = StringUtils.trimWhitespace(request.getAction());
////
////        if (!StringUtils.hasText(poNumber) || !StringUtils.hasText(action)) {
////            return new AssignmentResponse("error", "Invalid PO Number or action provided.", true);
////        }
////        
////        String newStatus;
////        if ("APPROVE".equalsIgnoreCase(action)) {
////            // NOTE: You might want a new status like 'CUSTOMER_APPROVED' or 'COMPLETED' 
////            // for the final step of the lifecycle, but using DONE for now based on previous context.
////            newStatus = STATUS_DONE; 
////        } else if ("REJECT".equalsIgnoreCase(action)) {
////            newStatus = STATUS_NOT_DONE; 
////        } else {
////            return new AssignmentResponse("error", "Invalid review action. Must be 'APPROVE' or 'REJECT'.", true);
////        }
////        
////        int rows = itemEngineerAssignmentRepository.updateStatusByPO(
////            poNumber, 
////            newStatus,
////            "Super-admin review: " + action + " on " + LocalDate.now()
////        );
////
////        if (rows > 0) {
////            return new AssignmentResponse("success", 
////                String.format("Successfully processed '%s' for PO %s. Total %d assignment records updated to status '%s'.", 
////                    action, poNumber, rows, newStatus), 
////                false);
////        } else {
////            return new AssignmentResponse("warning", "No assignments found to update for PO: " + poNumber, false);
////        }
////    }
////
////    // --------------------------------------------------------------------------
////    // 6. AVAILABLE TASK READ QUERIES (Allocation Prep) 
////    // --------------------------------------------------------------------------
////
////    /**
////     * Public method called by the controller to get available tasks (WAITING_ALLOCATION).
////     */
////    @Transactional(readOnly = true)
////    public List<AvailableTaskDto> getAvailableTasks() {
////        return itemLocationRepository.findAvailableTasksGroupedByLocation();
////    }
////    
////    @Transactional(readOnly = true)
////    public List<ItemLocation> getSerialsForTask(AvailableTaskDto taskDto) {
////        
////        if (taskDto.getPoNumber() == null || taskDto.getItemId() == null || taskDto.getChallanId() == null ||
////            taskDto.getDistrict() == null || taskDto.getAddressLine1() == null || taskDto.getAddressLine2() == null) {
////            throw new IllegalArgumentException("Task grouping keys (PO, Item ID, Challan ID, District, Address Line 1, Address Line 2) cannot be null.");
////        }
////
////        return itemLocationRepository.findUnallocatedSerialsByTaskDetailsMinimal(
////            taskDto.getPoNumber().trim(),
////            taskDto.getItemId().trim(),
////            taskDto.getChallanId().trim(),
////            taskDto.getDistrict().trim(),
////            taskDto.getAddressLine1().trim(), 
////            taskDto.getAddressLine2().trim()  
////        );
////    }
////    
////    @Transactional(readOnly = true)
////    public SerialsDetailDto getSerialsForSelectedTask(AvailableTaskDto taskDto) {
////        
////        if (taskDto.getPoNumber() == null || taskDto.getItemId() == null || taskDto.getChallanId() == null ||
////            taskDto.getDistrict() == null || taskDto.getAddressLine1() == null || taskDto.getAddressLine2() == null) {  
////            throw new IllegalArgumentException("Task grouping keys (PO, Item ID, Challan ID, District, Address Line 1, Address Line 2) cannot be null.");
////        }
////        
////        String normalizedPo = taskDto.getPoNumber().trim();
////        String normalizedItemId = taskDto.getItemId().trim();
////        String normalizedChallanId = taskDto.getChallanId().trim();
////        String normalizedDistrict = taskDto.getDistrict().trim();
////        String normalizedAddressLine1 = taskDto.getAddressLine1().trim(); 
////        String normalizedAddressLine2 = taskDto.getAddressLine2().trim(); 
////        
////        List<ItemLocation> rawSerials = itemLocationRepository.findUnallocatedSerialsByTaskDetailsMinimal(
////            normalizedPo,
////            normalizedItemId,
////            normalizedChallanId,
////            normalizedDistrict,
////            normalizedAddressLine1,  
////            normalizedAddressLine2   
////        );
////
////        SerialsDetailDto resultDto = new SerialsDetailDto();
////        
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
////            resultDto.setItemDescription(firstItem.getItemDescription());
////            resultDto.setTotalQuantity((long) unallocatedSerials.size());
////            resultDto.setUnallocatedSerials(unallocatedSerials);
////            resultDto.setItemsToAssignKeys(itemsToAssignKeys); 
////        }
////        
////        return resultDto;
////    }
////
////    // --------------------------------------------------------------------------
////    // 7. PRIVATE UTILITY METHOD FOR DTO MAPPING (High-Level Logic)
////    // --------------------------------------------------------------------------
////
////    /**
////     * Groups raw assignment records by PO and Address to create the final view DTOs.
////     * @param rawAssignments The list of assignments (must contain at least one record per task group).
////     * @param includeAllEngineers Flag to aggregate all engineers assigned to the location into the DTO's engineerName field.
////     * @return List of InstallationTaskViewDto.
////     */
////    private List<InstallationTaskViewDto> mapAssignmentsToViewDto(List<ItemEngineerAssignment> rawAssignments, boolean includeAllEngineers) {
////        if (rawAssignments.isEmpty()) {
////            return List.of();
////        }
////
////        // Grouping key is PO Number and Address Line 1 to define a unique task location
////        Map<String, List<ItemEngineerAssignment>> groupedByLocation = rawAssignments.stream()
////            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
////        
////        List<InstallationTaskViewDto> result = new ArrayList<>();
////        
////        for (Map.Entry<String, List<ItemEngineerAssignment>> entry : groupedByLocation.entrySet()) {
////            List<ItemEngineerAssignment> assignments = entry.getValue();
////            if (assignments.isEmpty()) continue;
////
////            ItemEngineerAssignment firstAssignment = assignments.get(0);
////            ItemLocation location = firstAssignment.getItemLocation();
////
////            String engineersList;
////            if (includeAllEngineers) {
////                 engineersList = assignments.stream()
////                    .map(a -> {
////                        String engineerId = a.getId().getEngineerId();
////                        return engineerRepository.findById(engineerId).map(Engineer::getName).orElse(engineerId);
////                    })
////                    .distinct()
////                    .collect(Collectors.joining(", "));
////            } else {
////                // If not including all, just take the first engineer found for simplicity in the list view
////                String engineerId = firstAssignment.getId().getEngineerId();
////                engineersList = engineerRepository.findById(engineerId).map(Engineer::getName).orElse(engineerId);
////            }
////            
////            InstallationTaskViewDto dto = new InstallationTaskViewDto();
////            dto.setPoNumber(location.getId().getPurchaseOrderId());
////            dto.setChallanId(location.getId().getChallanId());
////            dto.setCustomerName(location.getCustomerName());
////            dto.setAddressLine1(location.getAddressLine1());
////            dto.setAddressLine2(location.getAddressLine2());
////            dto.setDistrict(location.getDistrict());
////            dto.setState(location.getState());
////            dto.setPinCode(location.getPinCode());
////            dto.setInstallationPdfPath(location.getInstallationPdfPath());
////            
////            dto.setEngineerName(engineersList); 
////            
////            // For tasks grouped by location, the overall status is complex. We use the status of the first serial
////            // found in the group as a representative status, though this is primarily for the client 
////            // to understand the *category* (e.g., Not Complete, Done by Engineer).
////            dto.setAssignmentStatus(firstAssignment.getStatus()); 
////            
////            result.add(dto);
////        }
////        
////        return result;
////    }
////    
//// // --------------------------------------------------------------------------
//// // 3.5. ✅ NEW: PDF PATH PERSISTENCE
//// // --------------------------------------------------------------------------
////    
////    @Transactional
////    public AssignmentResponse saveSignOffPdfPath(String poNumber, LocalDate fromDate, String pdfPath) {
////        
////        if (!StringUtils.hasText(poNumber) || fromDate == null || !StringUtils.hasText(pdfPath)) {
////            throw new IllegalArgumentException("PO Number, From Date, and PDF Path must be provided.");
////        }
////
////        // 1. Find all ItemEngineerAssignment records that belong to this task group (PO + FromDate)
////        // NOTE: This requires the findByPoNumberAndFromDate method in ItemEngineerAssignmentRepository.
////        List<ItemEngineerAssignment> assignments = itemEngineerAssignmentRepository.findById_PurchaseOrderIdAndFromDate(poNumber, fromDate);
////
////        if (assignments.isEmpty()) {
////            return new AssignmentResponse("warning", "No active assignments found for the given PO and Date to link the PDF.", false);
////        }
////
////        int updatedCount = 0;
////        List<ItemLocation> locationsToUpdate = new ArrayList<>();
////        
////        // 2. Collect unique ItemLocation records from the assignments
////        // This ensures that even if a serial number is assigned to multiple engineers,
////        // we only update its ItemLocation record once.
////        Map<ItemLocationId, ItemLocation> uniqueLocations = assignments.stream()
////            .map(ItemEngineerAssignment::getItemLocation)
////            .collect(Collectors.toMap(ItemLocation::getId, loc -> loc, (existing, replacement) -> existing));
////
////        // 3. Update the installationPdfPath on the unique ItemLocation records
////        for (ItemLocation location : uniqueLocations.values()) {
////            // Only update if the path is different (to minimize unnecessary saves)
////            if (!pdfPath.equals(location.getInstallationPdfPath())) {
////                location.setInstallationPdfPath(pdfPath);
////                locationsToUpdate.add(location);
////                updatedCount++;
////            }
////        }
////        
////        // 4. Save all updated ItemLocation records
////        if (!locationsToUpdate.isEmpty()) {
////            itemLocationRepository.saveAll(locationsToUpdate);
////        }
////
////        return new AssignmentResponse("success", 
////            String.format("Successfully saved PDF path to %d unique ItemLocation records for PO %s.", updatedCount, poNumber), 
////            false);
////    }
////    
////    private List<InstallationTaskViewDto> getTasksReadyForEngineerReview(String requiredStatus) {
////        
////        // 1. Get ALL assignments that are in the requiredStatus (e.g., DONE).
////        // We fetch all assigned assignments, then filter for those where ALL are DONE.
////        List<ItemEngineerAssignment> allAssignedAssignments = 
////                itemEngineerAssignmentRepository.findByStatusNot(STATUS_WAITING_ALLOCATION); 
////
////        // 2. Group ALL assignments by the unique task identifier (PO|Address).
////        Map<String, List<ItemEngineerAssignment>> groupedByTask = allAssignedAssignments.stream()
////            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
////
////        // 3. Filter groups where:
////        //    a) ALL assignments in that group are in the requiredStatus ("DONE")
////        //    b) The associated ItemLocation record DOES NOT have a PDF path.
////        List<ItemEngineerAssignment> tasksReadyForReview = groupedByTask.values().stream()
////            .filter(assignments -> {
////                if (assignments.isEmpty()) return false;
////                
////                // a) Check if ALL serials in the group are in the required status
////                boolean allSerialsDone = assignments.stream()
////                    .allMatch(a -> requiredStatus.equals(a.getStatus()));
////                if (!allSerialsDone) return false;
////                
////                // b) Check if the associated ItemLocation has a PDF path.
////                // Since all ItemLocations for a task share the PO/Address, we check one.
////                ItemLocation representativeLocation = assignments.get(0).getItemLocation();
////                boolean hasPdf = StringUtils.hasText(representativeLocation.getInstallationPdfPath());
////                
////                return !hasPdf; // Return TRUE only if ALL DONE AND NO PDF
////            })
////            .map(assignments -> assignments.get(0)) // Get one representative assignment
////            .collect(Collectors.toList());
////
////        return mapAssignmentsToViewDto(tasksReadyForReview, true);
////    }
////    
////    
////    
////    private List<InstallationTaskViewDto> getTasksReadyForCustomerApproval(String requiredStatus) {
////        
////        // 1. Get ALL assignments that are DONE AND have the PDF path present using the dedicated repository query.
////        // This efficiently retrieves all records matching both criteria.
////        List<ItemEngineerAssignment> rawAssignments = 
////            itemEngineerAssignmentRepository.findDoneAssignmentsWithPdfPath(requiredStatus);
////
////        // 2. Group these assignments by the unique task identifier (PO|Address).
////        Map<String, List<ItemEngineerAssignment>> groupedByTask = rawAssignments.stream()
////            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
////
////        // 3. Extract one representative assignment from each group to represent the unique task.
////        List<ItemEngineerAssignment> distinctTasks = groupedByTask.values().stream()
////            .filter(assignments -> !assignments.isEmpty())
////            .map(assignments -> assignments.get(0)) // Get one representative assignment
////            .collect(Collectors.toList());
////
////        // 4. Map the distinct tasks to the view DTO.
////        return mapAssignmentsToViewDto(distinctTasks, true);
////    }
////}
//
//
//
////[[[[[[[[[[[[[[[24-10-20251]]]]]]]]]]]]]]]
//package com.super_admin_erp.service;
//
//import com.super_admin_erp.dto.SerialAssignmentRequestDto;
//import com.super_admin_erp.dto.AssignmentResponse;
//import com.super_admin_erp.dto.AvailableTaskDto;
//import com.super_admin_erp.dto.EngineerTaskDto;
//import com.super_admin_erp.dto.EngineerTaskItemDetailDto;
//import com.super_admin_erp.dto.InstallationStatusPayload;
//import com.super_admin_erp.dto.InstallationTaskViewDto; 
//import com.super_admin_erp.dto.SerialStatusUpdate;
//import com.super_admin_erp.dto.SerialsDetailDto;
//import com.super_admin_erp.model.Engineer;
//import com.super_admin_erp.model.ItemEngineerAssignment;
//import com.super_admin_erp.model.ItemEngineerAssignmentId;
//import com.super_admin_erp.model.ItemLocation;
//import com.super_admin_erp.model.ItemLocationId;
//import com.super_admin_erp.repository.EngineerRepository;
//import com.super_admin_erp.repository.ItemEngineerAssignmentRepository;
//import com.super_admin_erp.repository.ItemLocationRepository;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.util.StringUtils;
//
//import java.time.LocalDate;
//import java.util.ArrayList;
//import java.util.HashSet;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.Set;
//import java.util.stream.Collectors;
//
//@Service
//public class EngineerAllocationService {
//
//    // --------------------------------------------------------------------------
//    // 1. UPDATED STATUS CONSTANTS
//    // --------------------------------------------------------------------------
//    private static final String STATUS_WAITING_ALLOCATION = "WAITING_ALLOCATION";
//    private static final String STATUS_ASSIGNED = "ASSIGNED";         
//    private static final String STATUS_IN_PROGRESS = "IN_PROGRESS";   
//    private static final String STATUS_DONE = "DONE";                 
//    private static final String STATUS_NOT_DONE = "NOT_DONE";   
//    private static final String STATUS_COMPLETED = "COMPLETED";
//
//    @Autowired
//    private ItemLocationRepository itemLocationRepository;
//
//    @Autowired
//    private ItemEngineerAssignmentRepository itemEngineerAssignmentRepository;
//
//    @Autowired
//    private EngineerRepository engineerRepository;
//
//    // --------------------------------------------------------------------------
//    // 2. ADMIN TASK ALLOCATION 
//    // --------------------------------------------------------------------------
//@Transactional
//public AssignmentResponse assignSerialsToEngineer(SerialAssignmentRequestDto request) {
//    
//    // --- Validation (Omitted for brevity, assumed unchanged) ---
//    if (request.getAssignedItems() == null || request.getAssignedItems().isEmpty()) {
//        throw new IllegalArgumentException("No items were selected for assignment.");
//    }
//    if (request.getEngineerIds() == null || request.getEngineerIds().isEmpty()) {
//        throw new IllegalArgumentException("At least one engineer must be selected for assignment.");
//    }
//
//    LocalDate fromDate = request.getFromDate();
//    LocalDate toDate = request.getToDate();
//
//    String poNumber = StringUtils.trimWhitespace(request.getPoNumber());
//    String addressLine1 = StringUtils.trimWhitespace(request.getAddressLine1());
//    String addressLine2 = StringUtils.trimWhitespace(request.getAddressLine2());
//    String district = StringUtils.trimWhitespace(request.getDistrict());
//    String challanId = StringUtils.trimWhitespace(request.getChallanId());
//    
//    // --- CONFLICT CHECKS (Omitted for brevity, assumed unchanged) ---
//    // ... (Your conflict check logic remains here) ...
//
//    // --- Assignment Records Creation ---
//    String customerNameForUpdate = StringUtils.trimWhitespace(request.getCustomerName());
//    List<ItemEngineerAssignment> newAssignments = new ArrayList<>();
//    // 🔑 ADDED: Set to collect unique ItemLocation entities that need updating
//    Set<ItemLocation> updatedLocations = new HashSet<>(); 
//    
//    int totalAssignmentsCreated = 0;
//    int totalAssignmentsAttempted = request.getAssignedItems().size() * request.getEngineerIds().size();
//
//    
//    for (SerialAssignmentRequestDto.ItemSerialDetailDto item : request.getAssignedItems()) {
//        ItemLocationId itemLocationKey = new ItemLocationId(poNumber, item.getStockId().trim().toUpperCase(), challanId, item.getSerialNumber().trim());
//        Optional<ItemLocation> itemLocationOpt = itemLocationRepository.findById(itemLocationKey);
//
//        if (itemLocationOpt.isEmpty()) continue; 
//        ItemLocation itemLocation = itemLocationOpt.get();
//
//        // 1. Update Customer Name (Existing Logic)
//        if (StringUtils.hasText(customerNameForUpdate) && !customerNameForUpdate.equals(itemLocation.getCustomerName())) {
//             itemLocation.setCustomerName(customerNameForUpdate);
//        }
//
//        // 2. 🔑 CRITICAL FIX: Update the master 'isAllocated' flag on ItemLocation
//        // This is what removes the task from the "Waiting for Allocation" list.
//        if (Boolean.FALSE.equals(itemLocation.isAllocated())) { // Corrected getter: isAllocated()
//            
//            // ✅ NEW CORRECTED SETTER
//            itemLocation.setAllocated(true); // Corrected setter: setAllocated(true)
//            
//            updatedLocations.add(itemLocation); // Collect the item for saving
//        }
//
//
//        for (String engineerId : request.getEngineerIds()) {
//            ItemEngineerAssignmentId assignmentId = new ItemEngineerAssignmentId(poNumber, item.getStockId().trim().toUpperCase(), challanId, item.getSerialNumber().trim(), engineerId);
//            // Check if this specific serial/engineer combination already exists
//            if (itemEngineerAssignmentRepository.findById(assignmentId).isPresent()) continue;
//
//            ItemEngineerAssignment assignment = new ItemEngineerAssignment();
//            assignment.setId(assignmentId);
//            assignment.setItemLocation(itemLocation); // Link the updated ItemLocation
//            assignment.setFromDate(fromDate);
//            assignment.setToDate(toDate);
//            assignment.setStatus(STATUS_ASSIGNED); // Initial status
//            assignment.setAllocated(true); // For the join table (already correct)
//            assignment.setNotes("Assigned on " + LocalDate.now() + (Boolean.TRUE.equals(request.getForceAssignment()) ? " (Forced)" : ""));
//            
//            newAssignments.add(assignment);
//            totalAssignmentsCreated++;
//        }
//    }
//
//    // 3. Save ALL new ItemEngineerAssignment records
//    itemEngineerAssignmentRepository.saveAll(newAssignments);
//
//    // 4. 🔑 CRITICAL STEP: Save the updated ItemLocation records to persist the isAllocated = true flag!
//    itemLocationRepository.saveAll(updatedLocations);
//
//
//    // --- Post-Assignment Response ---
//    if (totalAssignmentsCreated == totalAssignmentsAttempted) {
//        String message = String.format("Successfully created %d assignments across %d engineers.", totalAssignmentsCreated, request.getEngineerIds().size());
//        return new AssignmentResponse("success", message, false);
//    } else if (totalAssignmentsCreated > 0) {
//        String message = String.format("Partial assignment: Created %d assignments out of %d attempts. Some may have already existed.", totalAssignmentsCreated, totalAssignmentsAttempted);
//        return new AssignmentResponse("warning", message, false);
//    } else {
//        return new AssignmentResponse("error", "No new assignments were created. All selected combinations may have already been assigned.", true);
//    }
//}
//
//    // --------------------------------------------------------------------------
//    // 3. ENGINEER TASK READ/UPDATE (Logic remains unchanged)
//    // --------------------------------------------------------------------------
//
//    @Transactional(readOnly = true)
//    public List<EngineerTaskDto> getGroupedTasksByEngineer(String engineerId) {
//        return itemLocationRepository.findGroupedAssignedTasksByEngineerId(engineerId);
//    }
//
//    @Transactional(readOnly = true)
//    public List<EngineerTaskItemDetailDto> getItemDetailsForTask(
//        String engineerId, 
//        String poNumber, 
//        LocalDate fromDate) {
//        return itemLocationRepository.findItemDetailsForTask(engineerId, poNumber, fromDate);
//    }
//
//    @Transactional
//    public AssignmentResponse updateInstallationStatus(InstallationStatusPayload payload) {
//        
//        String poNumber = StringUtils.trimWhitespace(payload.getPoNumber());
//        List<SerialStatusUpdate> updates = payload.getUpdates();
//        
//        if (updates == null || updates.isEmpty() || StringUtils.isEmpty(poNumber)) {
//            throw new IllegalArgumentException("Payload must contain a valid PO Number and a list of serial updates.");
//        }
//        
//        int totalAssignmentsUpdated = 0;
//        
//        for (SerialStatusUpdate statusUpdate : updates) {
//            
//            String serialNumber = StringUtils.trimWhitespace(statusUpdate.getSerialNumber());
//            String newStatus = StringUtils.trimWhitespace(statusUpdate.getStatus());
//            String notes = statusUpdate.getNotes() != null ? statusUpdate.getNotes() : "";
//
//            if (StringUtils.isEmpty(serialNumber) || StringUtils.isEmpty(newStatus)) {
//                System.err.println("Skipping status update: Missing serial number or new status.");
//                continue;
//            }
//
//            // NOTE: Assuming itemEngineerAssignmentRepository.updateStatusForAllEngineersBySerialAndPO exists and works as expected.
//            int rows = itemEngineerAssignmentRepository.updateStatusForAllEngineersBySerialAndPO(
//                serialNumber, 
//                poNumber, 
//                newStatus,
//                notes
//            );
//
//            totalAssignmentsUpdated += rows;
//        }
//
//        if (totalAssignmentsUpdated > 0) {
//            return new AssignmentResponse("success", 
//                                          String.format("Successfully updated status for %d assignment records (across all engineers).", totalAssignmentsUpdated), 
//                                          false);
//        } else {
//            return new AssignmentResponse("error", 
//                                          "No matching assignments found for update. Check PO and Serial Numbers.", 
//                                          true);
//        }
//    }
//    
//    // --------------------------------------------------------------------------
//    // 4. ADMIN TASK TRACKING (Read Logic - Assigned Tasks) 🚀 UPDATED LOGIC
//    // --------------------------------------------------------------------------
//
//    @Transactional(readOnly = true)
//    public List<InstallationTaskViewDto> getAssignedTasksByStatus(String status) {
//        
//        String normalizedStatus = status.toUpperCase();
//
//        switch (normalizedStatus) {
//            
//            // 1. WAITING_ALLOCATION is handled by a separate endpoint/call flow.
//            case "WAITING_ALLOCATION":
//                 return List.of(); 
//
//            // 2. Installation Not Complete: At least one serial is NOT 'DONE'.
//            case "INSTALLATION_NOT_COMPLETE": 
//                return getTasksWhereAnySerialIsNotStatus(STATUS_DONE);
//
//            // 3. 🛑 UPDATED: Installation Done by Engineer (Ready for Review)
//            // Now calls the new method that EXCLUDES tasks with a PDF.
//            case "INSTALLATION_DONE_BY_ENGINEER":
//                return getTasksReadyForEngineerReview(STATUS_DONE);
//                
//            // 4. ✅ NEW: Customer Approval Uploads (Ready for Admin Approval)
//            // Calls the new method that INCLUDES tasks with a PDF.
//            case "CUSTOMER_APPROVAL_UPLOADS":
//                return getTasksReadyForCustomerApproval(STATUS_DONE);
//                
//            // 5. Installation Completed: Using the same logic for now.
//            case "INSTALLATION_COMPLETED":
//                return getTasksCompleted();
//                
//            default:
//                throw new IllegalArgumentException("Invalid status provided for assigned task lookup: " + status);
//        }
//    }
//
//    /**
//     * Implements the logic for '2. Installation Not Complete'.
//     * Retrieves tasks where AT LEAST ONE assigned serial is NOT in the specified status (e.g., NOT "DONE").
//     * @param notStatus The status to exclude (e.g., "DONE").
//     */
//    private List<InstallationTaskViewDto> getTasksWhereAnySerialIsNotStatus(String notStatus) {
//        
//        // 1. Find all assignments that are NOT in the target status (e.g., NOT DONE).
//        List<ItemEngineerAssignment> rawAssignments = 
//            itemEngineerAssignmentRepository.findByStatusNot(notStatus); 
//        
//        // 2. Group these assignments by the unique task identifier (PO|Address).
//        Map<String, List<ItemEngineerAssignment>> groupedByTask = rawAssignments.stream()
//            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
//
//        // 3. Extract one representative assignment from each group to represent the unique task.
//        List<ItemEngineerAssignment> distinctTasks = groupedByTask.values().stream()
//            .filter(assignments -> !assignments.isEmpty()) // Should not be empty based on rawAssignments
//            .map(assignments -> assignments.get(0)) 
//            .collect(Collectors.toList());
//
//        // Use 'true' to ensure all engineers assigned to that location/PO are grouped in the DTO.
//        return mapAssignmentsToViewDto(distinctTasks, true); 
//    }
//
//    /**
//     * Implements the logic for '3. Installation Done by Engineer'.
//     * Retrieves tasks where ALL assigned serials are in the specified status (e.g., "DONE").
//     * @param requiredStatus The status all serials must match (e.g., "DONE").
//     */
//    private List<InstallationTaskViewDto> getTasksWhereAllSerialsAreStatus(String requiredStatus) {
//        
//        // 1. Get ALL currently assigned assignments (excluding WAITING_ALLOCATION).
//        List<ItemEngineerAssignment> allAssignedAssignments = 
//            itemEngineerAssignmentRepository.findByStatusNot(STATUS_WAITING_ALLOCATION); 
//
//        // 2. Group ALL assignments by the unique task identifier (PO|Address).
//        Map<String, List<ItemEngineerAssignment>> groupedByTask = allAssignedAssignments.stream()
//            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
//
//        // 3. Filter groups where ALL assignments in that group are in the requiredStatus (e.g., "DONE").
//        List<ItemEngineerAssignment> tasksReadyForReview = groupedByTask.values().stream()
//            .filter(assignments -> !assignments.isEmpty() && assignments.stream()
//                .allMatch(a -> requiredStatus.equals(a.getStatus())))
//            .map(assignments -> assignments.get(0)) // Get one representative assignment
//            .collect(Collectors.toList());
//
//        // Use 'true' to ensure all engineers assigned to that location/PO are grouped in the DTO.
//        return mapAssignmentsToViewDto(tasksReadyForReview, true);
//    }
//
//    // --------------------------------------------------------------------------
//    // 5. STATUS REVIEW ACTION (Super-Admin Approval/Rejection)
//    // --------------------------------------------------------------------------
//
//    public static class TaskReviewRequestDto {
//        private String poNumber;
//        private String engineerId; // Kept for future use if needed, though not currently used in the logic below
//        private String action; // "APPROVE" or "REJECT"
//        
//        public String getPoNumber() { return poNumber; }
//        public void setPoNumber(String poNumber) { this.poNumber = poNumber; }
//        public String getAction() { return action; }
//        public void setAction(String action) { this.action = action; }
//    }
//
//
//    @Transactional
//    public AssignmentResponse reviewInstallationTask(TaskReviewRequestDto request) { 
//        String poNumber = StringUtils.trimWhitespace(request.getPoNumber());
//        String action = StringUtils.trimWhitespace(request.getAction());
//
//        if (!StringUtils.hasText(poNumber) || !StringUtils.hasText(action)) {
//            return new AssignmentResponse("error", "Invalid PO Number or action provided.", true);
//        }
//        
//        String newStatus;
//        if ("APPROVE".equalsIgnoreCase(action)) {
//            // NOTE: You might want a new status like 'CUSTOMER_APPROVED' or 'COMPLETED' 
//            // for the final step of the lifecycle, but using DONE for now based on previous context.
//            newStatus = STATUS_COMPLETED; 
//        } else if ("REJECT".equalsIgnoreCase(action)) {
//            newStatus = STATUS_NOT_DONE; 
//        } else {
//            return new AssignmentResponse("error", "Invalid review action. Must be 'APPROVE' or 'REJECT'.", true);
//        }
//        
//        int rows = itemEngineerAssignmentRepository.updateStatusByPO(
//            poNumber, 
//            newStatus,
//            "Super-admin review: " + action + " on " + LocalDate.now()
//        );
//
//        if (rows > 0) {
//            return new AssignmentResponse("success", 
//                String.format("Successfully processed '%s' for PO %s. Total %d assignment records updated to status '%s'.", 
//                    action, poNumber, rows, newStatus), 
//                false);
//        } else {
//            return new AssignmentResponse("warning", "No assignments found to update for PO: " + poNumber, false);
//        }
//    }
//
//    // --------------------------------------------------------------------------
//    // 6. AVAILABLE TASK READ QUERIES (Allocation Prep) 
//    // --------------------------------------------------------------------------
//
//    /**
//     * Public method called by the controller to get available tasks (WAITING_ALLOCATION).
//     */
//    @Transactional(readOnly = true)
//    public List<AvailableTaskDto> getAvailableTasks() {
//        return itemLocationRepository.findAvailableTasksGroupedByLocation();
//    }
//    
//    @Transactional(readOnly = true)
//    public List<ItemLocation> getSerialsForTask(AvailableTaskDto taskDto) {
//        
//        if (taskDto.getPoNumber() == null || taskDto.getItemId() == null || taskDto.getChallanId() == null ||
//            taskDto.getDistrict() == null || taskDto.getAddressLine1() == null || taskDto.getAddressLine2() == null) {
//            throw new IllegalArgumentException("Task grouping keys (PO, Item ID, Challan ID, District, Address Line 1, Address Line 2) cannot be null.");
//        }
//
//        return itemLocationRepository.findUnallocatedSerialsByTaskDetailsMinimal(
//            taskDto.getPoNumber().trim(),
//            taskDto.getItemId().trim(),
//            taskDto.getChallanId().trim(),
//            taskDto.getDistrict().trim(),
//            taskDto.getAddressLine1().trim(), 
//            taskDto.getAddressLine2().trim()  
//        );
//    }
//    
//    @Transactional(readOnly = true)
//    public SerialsDetailDto getSerialsForSelectedTask(AvailableTaskDto taskDto) {
//        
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
//        List<ItemLocation> rawSerials = itemLocationRepository.findUnallocatedSerialsByTaskDetailsMinimal(
//            normalizedPo,
//            normalizedItemId,
//            normalizedChallanId,
//            normalizedDistrict,
//            normalizedAddressLine1,  
//            normalizedAddressLine2   
//        );
//
//        SerialsDetailDto resultDto = new SerialsDetailDto();
//        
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
//            resultDto.setItemDescription(firstItem.getItemDescription());
//            resultDto.setTotalQuantity((long) unallocatedSerials.size());
//            resultDto.setUnallocatedSerials(unallocatedSerials);
//            resultDto.setItemsToAssignKeys(itemsToAssignKeys); 
//        }
//        
//        return resultDto;
//    }
//
//    // --------------------------------------------------------------------------
//    // 7. PRIVATE UTILITY METHOD FOR DTO MAPPING (High-Level Logic)
//    // --------------------------------------------------------------------------
//
//    /**
//     * Groups raw assignment records by PO and Address to create the final view DTOs.
//     * @param rawAssignments The list of assignments (must contain at least one record per task group).
//     * @param includeAllEngineers Flag to aggregate all engineers assigned to the location into the DTO's engineerName field.
//     * @return List of InstallationTaskViewDto.
//     */
//    private List<InstallationTaskViewDto> mapAssignmentsToViewDto(List<ItemEngineerAssignment> rawAssignments, boolean includeAllEngineers) {
//        if (rawAssignments.isEmpty()) {
//            return List.of();
//        }
//
//        // Grouping key is PO Number and Address Line 1 to define a unique task location
//        Map<String, List<ItemEngineerAssignment>> groupedByLocation = rawAssignments.stream()
//            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
//        
//        List<InstallationTaskViewDto> result = new ArrayList<>();
//        
//        for (Map.Entry<String, List<ItemEngineerAssignment>> entry : groupedByLocation.entrySet()) {
//            List<ItemEngineerAssignment> assignments = entry.getValue();
//            if (assignments.isEmpty()) continue;
//
//            ItemEngineerAssignment firstAssignment = assignments.get(0);
//            ItemLocation location = firstAssignment.getItemLocation();
//
//            String engineersList;
//            if (includeAllEngineers) {
//                 engineersList = assignments.stream()
//                    .map(a -> {
//                        String engineerId = a.getId().getEngineerId();
//                        return engineerRepository.findById(engineerId).map(Engineer::getName).orElse(engineerId);
//                    })
//                    .distinct()
//                    .collect(Collectors.joining(", "));
//            } else {
//                // If not including all, just take the first engineer found for simplicity in the list view
//                String engineerId = firstAssignment.getId().getEngineerId();
//                engineersList = engineerRepository.findById(engineerId).map(Engineer::getName).orElse(engineerId);
//            }
//            
//            InstallationTaskViewDto dto = new InstallationTaskViewDto();
//            dto.setPoNumber(location.getId().getPurchaseOrderId());
//            dto.setChallanId(location.getId().getChallanId());
//            dto.setCustomerName(location.getCustomerName());
//            dto.setAddressLine1(location.getAddressLine1());
//            dto.setAddressLine2(location.getAddressLine2());
//            dto.setDistrict(location.getDistrict());
//            dto.setState(location.getState());
//            dto.setPinCode(location.getPinCode());
//            dto.setInstallationPdfPath(location.getInstallationPdfPath());
//            
//            dto.setEngineerName(engineersList); 
//            
//            // For tasks grouped by location, the overall status is complex. We use the status of the first serial
//            // found in the group as a representative status, though this is primarily for the client 
//            // to understand the *category* (e.g., Not Complete, Done by Engineer).
//            dto.setAssignmentStatus(firstAssignment.getStatus()); 
//            
//            result.add(dto);
//        }
//        
//        return result;
//    }
//    
// // --------------------------------------------------------------------------
// // 3.5. ✅ NEW: PDF PATH PERSISTENCE
// // --------------------------------------------------------------------------
//    
//    @Transactional
//    public AssignmentResponse saveSignOffPdfPath(String poNumber, LocalDate fromDate, String pdfPath) {
//        
//        if (!StringUtils.hasText(poNumber) || fromDate == null || !StringUtils.hasText(pdfPath)) {
//            throw new IllegalArgumentException("PO Number, From Date, and PDF Path must be provided.");
//        }
//
//        // 1. Find all ItemEngineerAssignment records that belong to this task group (PO + FromDate)
//        // NOTE: This requires the findByPoNumberAndFromDate method in ItemEngineerAssignmentRepository.
//        List<ItemEngineerAssignment> assignments = itemEngineerAssignmentRepository.findById_PurchaseOrderIdAndFromDate(poNumber, fromDate);
//
//        if (assignments.isEmpty()) {
//            return new AssignmentResponse("warning", "No active assignments found for the given PO and Date to link the PDF.", false);
//        }
//
//        int updatedCount = 0;
//        List<ItemLocation> locationsToUpdate = new ArrayList<>();
//        
//        // 2. Collect unique ItemLocation records from the assignments
//        // This ensures that even if a serial number is assigned to multiple engineers,
//        // we only update its ItemLocation record once.
//        Map<ItemLocationId, ItemLocation> uniqueLocations = assignments.stream()
//            .map(ItemEngineerAssignment::getItemLocation)
//            .collect(Collectors.toMap(ItemLocation::getId, loc -> loc, (existing, replacement) -> existing));
//
//        // 3. Update the installationPdfPath on the unique ItemLocation records
//        for (ItemLocation location : uniqueLocations.values()) {
//            // Only update if the path is different (to minimize unnecessary saves)
//            if (!pdfPath.equals(location.getInstallationPdfPath())) {
//                location.setInstallationPdfPath(pdfPath);
//                locationsToUpdate.add(location);
//                updatedCount++;
//            }
//        }
//        
//        // 4. Save all updated ItemLocation records
//        if (!locationsToUpdate.isEmpty()) {
//            itemLocationRepository.saveAll(locationsToUpdate);
//        }
//
//        return new AssignmentResponse("success", 
//            String.format("Successfully saved PDF path to %d unique ItemLocation records for PO %s.", updatedCount, poNumber), 
//            false);
//    }
//    
//    private List<InstallationTaskViewDto> getTasksReadyForEngineerReview(String requiredStatus) {
//        
//        // 1. Get ALL assignments that are in the requiredStatus (e.g., DONE).
//        // We fetch all assigned assignments, then filter for those where ALL are DONE.
//        List<ItemEngineerAssignment> allAssignedAssignments = 
//                itemEngineerAssignmentRepository.findByStatusNot(STATUS_WAITING_ALLOCATION); 
//
//        // 2. Group ALL assignments by the unique task identifier (PO|Address).
//        Map<String, List<ItemEngineerAssignment>> groupedByTask = allAssignedAssignments.stream()
//            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
//
//        // 3. Filter groups where:
//        //    a) ALL assignments in that group are in the requiredStatus ("DONE")
//        //    b) The associated ItemLocation record DOES NOT have a PDF path.
//        List<ItemEngineerAssignment> tasksReadyForReview = groupedByTask.values().stream()
//            .filter(assignments -> {
//                if (assignments.isEmpty()) return false;
//                
//                // a) Check if ALL serials in the group are in the required status
//                boolean allSerialsDone = assignments.stream()
//                    .allMatch(a -> requiredStatus.equals(a.getStatus()));
//                if (!allSerialsDone) return false;
//                
//                // b) Check if the associated ItemLocation has a PDF path.
//                // Since all ItemLocations for a task share the PO/Address, we check one.
//                ItemLocation representativeLocation = assignments.get(0).getItemLocation();
//                boolean hasPdf = StringUtils.hasText(representativeLocation.getInstallationPdfPath());
//                
//                return !hasPdf; // Return TRUE only if ALL DONE AND NO PDF
//            })
//            .map(assignments -> assignments.get(0)) // Get one representative assignment
//            .collect(Collectors.toList());
//
//        return mapAssignmentsToViewDto(tasksReadyForReview, true);
//    }
//    
//    
//    
//    private List<InstallationTaskViewDto> getTasksReadyForCustomerApproval(String requiredStatus) {
//        
//        // 1. Fetch assignments that are 'DONE' AND have a PDF.
//        // This leverages the optimized repository query to get the raw assignments.
//        // The query returns all assignments where status = requiredStatus (e.g., "DONE") AND PDF EXISTS.
//        List<ItemEngineerAssignment> rawAssignments = 
//            itemEngineerAssignmentRepository.findDoneAssignmentsWithPdfPath(requiredStatus);
//
//        // 2. Group these assignments by the unique task identifier (PO|Address).
//        Map<String, List<ItemEngineerAssignment>> groupedByTask = rawAssignments.stream()
//            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
//
//        // 3. Filter groups: Exclude any task where ALL serials have been fully COMPLETED (Status 5).
//        // This is the critical step since the repository query cannot distinguish between Status 4 and 5.
//        List<ItemEngineerAssignment> distinctTasks = groupedByTask.values().stream()
//            .filter(assignments -> {
//                if (assignments.isEmpty()) return false;
//                
//                // 🔑 CRITICAL FIX: Check if ANY serial in this task group is marked as the final STATUS_COMPLETED.
//                // If the task has been APPROVED into Status 5, it should be excluded from the Status 4 list.
//                boolean anySerialsCompleted = assignments.stream()
//                    .anyMatch(a -> STATUS_COMPLETED.equals(a.getStatus())); // Assuming you defined STATUS_COMPLETED
//
//                // Only return the task if NONE of the serials are in the final COMPLETED state.
//                return !anySerialsCompleted;
//            })
//            .map(assignments -> assignments.get(0)) // Get one representative assignment
//            .collect(Collectors.toList());
//
//        // 4. Map the distinct tasks to the view DTO.
//        return mapAssignmentsToViewDto(distinctTasks, true);
//    }
//    
//    
//    
//    private List<InstallationTaskViewDto> getTasksCompleted() {
//        // 1. Get ALL currently assigned assignments (excluding WAITING_ALLOCATION).
//        List<ItemEngineerAssignment> allAssignedAssignments = 
//                itemEngineerAssignmentRepository.findByStatusNot(STATUS_WAITING_ALLOCATION); 
//
//        // 2. Group ALL assignments by the unique task identifier (PO|Address).
//        Map<String, List<ItemEngineerAssignment>> groupedByTask = allAssignedAssignments.stream()
//            .collect(Collectors.groupingBy(a -> a.getId().getPurchaseOrderId() + "|" + a.getItemLocation().getAddressLine1()));
//
//        // 3. Filter groups where: ALL assignments in that group are in the final STATUS_COMPLETED.
//        List<ItemEngineerAssignment> completedTasks = groupedByTask.values().stream()
//            .filter(assignments -> !assignments.isEmpty() && assignments.stream()
//                // 🔑 CORE FIX: ONLY include tasks where ALL serials are in STATUS_COMPLETED
//                .allMatch(a -> STATUS_COMPLETED.equals(a.getStatus())))
//            .map(assignments -> assignments.get(0)) // Get one representative assignment
//            .collect(Collectors.toList());
//
//        return mapAssignmentsToViewDto(completedTasks, true);
//    }
//}
