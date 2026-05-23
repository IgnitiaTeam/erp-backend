package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EngineerTaskItemDetailDto {
    
    // Fields directly from the engineer_allocation table for the serial view
    private String serialNumber;
    private String itemDescription;
    private String stockId; // Useful for identifying the item type
    
    private String status;
    private String notes;
    // Getters, Setters, Constructors
}

