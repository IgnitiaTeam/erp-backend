package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EngineerTaskDto {
    
    // Grouping Keys (Combined PO and Date define the task group)
    private String poNumber;
    
    // Customer/Address Details (Grouped)
    private String customerName;
    private String addressLine1;
    private String addressLine2;
    private String district;
    private String state;
    private String pinCode;
    
    // Scheduling Detail (Crucial for grouping and display)
    // CRITICAL FIX: Must be LocalDate to match the entity and query
    private LocalDate fromDate; 
    
    // Aggregated count of serial numbers in this group
    // CRITICAL FIX: Must be Long to match the COUNT() function return type
    private Long totalItems;
}