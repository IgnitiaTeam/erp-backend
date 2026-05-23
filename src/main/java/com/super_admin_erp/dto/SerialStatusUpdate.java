package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SerialStatusUpdate {

//    // PO number to which this serial belongs
//    private String poNumber;
//
//    // Stock ID (used as part of composite key)
//    private String stockId;
//
//    // Serial number identifier (part of composite key)
//    private String serialNumber;
//
//    // Updated status (e.g., NOT_DONE, DONE, DOA, HELP)
//    private String status;
//
//    // Optional remarks or engineer comments
//    private String remarks;
    
    
    
    
    private String poNumber;
    private String stockId;
    private String serialNumber;
    private String status;
    private String remarks;

    private String customerOfficeId;  // 🔥 NEW IMPORTANT FIELD

    private String warrentyDate;
    
}
