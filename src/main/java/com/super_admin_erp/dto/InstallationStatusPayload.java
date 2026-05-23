package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InstallationStatusPayload {
    
    // Grouping keys for the task
    private String engineerId;
    private String poNumber;
    
    // 💡 NOTE: The frontend used a placeholder for itemId, but since we are updating 
    // based on PO/Engineer/Serial, this field is optional but kept for compatibility 
    // if the backend needs a common identifier for the item type.
    private String itemId; // Represents the Stock ID or similar identifier if needed
    
    // The list of individual serial numbers and their status updates
    private List<SerialStatusUpdate> updates;
}