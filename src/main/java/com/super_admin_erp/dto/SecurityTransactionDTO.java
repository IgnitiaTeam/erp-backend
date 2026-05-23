// File: com.super_admin_erp.dto.SecurityTransactionDTO.java

package com.super_admin_erp.dto;

import lombok.Data;

// NOTE: We are using Double for amount/rate fields to align with JSON input from Angular,
// and rely on the Service Layer to convert these to BigDecimal before saving to the database.

@Data
public class SecurityTransactionDTO {
    
    // --- Common & Deposit Details ---
    private String transactionId;
    private Integer depositCategory; // 0 for EMD, 1 for Security

    // EMD Key
    private String bidNo; 
    private String bidDate; 
    
    // Security Key
    private String poNumber;
    private String poDate; 

    // Customer
    private String customerId; 
    private String customerName; 

    // Financial
    private Double depositAmount; // Double to match JSON input from Angular (Original Deposit Amount)
    private String depositMode; // BG, FDR, DD, Online
    private Double interestRate; // Double to match JSON input from Angular

    // Instrument/Online Details
    private String instrumentNo; // BG No., FDR No., DD No., or Online Transaction/Reference No.
    private String bankName; // Beneficiary Bank Name (Customer's bank for instrument)
    private String accountNo; // Frontend uses this to store: Guarantor Bank (BG) OR Online sub-mode (RTGS/NEFT/CC)
    private String tenure; // Date string for BG Expiry or FDR Maturity
    private String issuingBranch;
    private String issuedDate; 
    private String status;
    
    // --- Return Details (only used for return processing and display) ---
    private String cancellationDate;
    
    // Additional fields for Return flow distinction and data:
    private String returnReferenceNo; // Maps to transactionId in the ReturnDTO
    private Double returnAmount; // Double to match JSON input (Actual amount returned)
    private String returnMode; // SameMode or AccountTransfer (REPLACED 'returnMethod' for consistency with model)
    private String originalTransactionId; // Used in return flow

    // **********************************************
    // NEW FIELD ADDED
    // **********************************************
    private String returnRemark; // Stores the remark/reason for the return
}