package com.super_admin_erp.dto;

import java.time.LocalDate;
import java.util.List;

import com.super_admin_erp.model.ItemLocationId;

import lombok.Data;

@Data // Lombok for getters/setters/etc.
public class TaskAssignmentRequestDto {
    // The list of serials (composite keys) being assigned
    private List<ItemLocationId> itemsToAssignKeys;

    // The list of engineers receiving this assignment
    private List<String> engineerIds; 
    
    // Assignment/Schedule Details (common to all assignments in this batch)
    private LocalDate fromDate;
    private LocalDate toDate;
    
    // Static Task Details (These are copied to the assignment table for easier querying)
    private String customerName; 
    private String status = "ASSIGNED"; // Default initial status
}