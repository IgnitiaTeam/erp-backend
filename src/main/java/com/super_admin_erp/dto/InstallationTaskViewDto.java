package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;

// DTO representing a task that has been assigned to an engineer and is in progress or awaiting review.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InstallationTaskViewDto implements Serializable {

    // --- Task Grouping Keys (From ItemLocation) ---
    private String poNumber;
    private String challanId;
    
    // --- Location/Customer Details (From ItemLocation) ---
    private String customerName;    
    private String addressLine1;
    private String addressLine2;    
    private String district;
    private String state;
    private String pinCode;
    private String installationPdfPath;
    // --- Assignment Details (From ItemEngineerAssignment/EngineerMaster) ---
    
    // The name of the assigned engineer (Resolved by the backend service)
    private String engineerName;      
    
    // The current status of the assignment (e.g., ASSIGNED, IN_PROGRESS, DONE)
    private String assignmentStatus;
    
    // A unique identifier for the assignment group is often useful for POST actions
    // private Long assignmentGroupId; 
}