package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// DTO to send the result of the assignment operation back to the frontend
@Getter
@Setter
@NoArgsConstructor
// NOTE: You must update @AllArgsConstructor or manually add constructors if not using Lombok
@AllArgsConstructor 
public class AssignmentResponse {
    
    // Status can be 'success', 'warning' (for conflict), or 'error'
    private String status;
    
    // Message contains the success message or the conflict details for the prompt
    private String message;
    
    // Flag indicating if a conflict (same customer/location) was detected (optional, but good for clarity)
    private boolean sameCustomerConflict; 
    
    // ✅ NEW FIELD: The persistent path/URL of the saved PDF file
    private String pdfPath; 
    
    // If you are not using Lombok's @AllArgsConstructor:
    public AssignmentResponse(String status, String message, boolean sameCustomerConflict) {
        this.status = status;
        this.message = message;
        this.sameCustomerConflict = sameCustomerConflict;
    }
}