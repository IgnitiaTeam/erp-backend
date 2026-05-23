package com.super_admin_erp.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.math.BigDecimal; // Use BigDecimal for amounts

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SecurityTransactionReturnDTO {
    
    // -------------------------------------------------------------------------
    // CORE FIELDS FOR LOOKUP AND UPDATE
    // -------------------------------------------------------------------------
    
    /**
     * The unique ID of the original deposit record to be updated.
     * For EMD: This maps to EmdDeposit.originalTransactionId.
     * For Security: This is the Instrument ID (part of the composite key).
     */
    private String originalTransactionId;
    
    /**
     * The unique ID/Reference Number of the NEW outward payment (the actual return).
     * This is mapped to EmdDeposit.returnReferenceNo / SecurityDeposit.returnReferenceNo.
     */
    private String transactionId; // The new return reference number
    
    /**
     * Category of the deposit: 0 for EMD, 1 for Security.
     */
    private Integer depositCategory;
    
    // -------------------------------------------------------------------------
    // RETURN-SPECIFIC DETAILS TO BE SAVED ON THE ORIGINAL RECORD
    // -------------------------------------------------------------------------

    /**
     * The specific amount returned to the customer. (Maps to return_amount field).
     */
    private BigDecimal returnAmount; 
    
    /**
     * The date the return/cancellation took place. (Maps to cancellation_date field).
     */
    private LocalDate cancellationDate;
    
    // **********************************************
    // NEW FIELDS ADDED FOR RETURN FLOW
    // **********************************************
    
    /**
     * The chosen method for returning the deposit (e.g., SameMode, AccountTransfer).
     * Maps to EmdDeposit.returnMode / SecurityDeposit.returnMode.
     */
    private String returnMode; 

    /**
     * The user-provided remark or reason for the return/cancellation.
     * Maps to EmdDeposit.returnRemark / SecurityDeposit.returnRemark.
     */
    private String remark; 
    
    // -------------------------------------------------------------------------
    // FIELDS REQUIRED TO CONSTRUCT THE COMPOSITE KEY FOR SECURITY DEPOSITS (Category 1)
    // -------------------------------------------------------------------------

    /**
     * Mandatory for Security Deposits (Category 1) to form the composite key 
     * with originalTransactionId (which is the Instrument ID).
     * Optional/Ignored for EMD.
     */
    private String poNumber;
}