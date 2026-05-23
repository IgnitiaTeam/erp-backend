package com.super_admin_erp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "security_transactions")
public class SecurityDeposit {

    // --- Composite Primary Key ---
    @EmbeddedId
    private SecurityDepositId id;

    // --- Security Identification and Core Details ---

    @Column(name = "po_date")
    private LocalDate poDate;

    // --- Customer Details ---
    @Column(name = "customer_id", length = 50, nullable = false)
    private String customerId;

    @Column(name = "customer_name", length = 255)
    private String customerName;

    // --- Financial & Mode Details (BG or FDR) ---

    @Column(name="deposit_amount", precision = 15, scale = 2, nullable = false)
    private BigDecimal depositAmount;

    @Column(name = "deposit_mode", length = 20, nullable = false)
    private String depositMode; // Must be 'BG' or 'FDR'

    @Column(name = "issued_date", nullable = false)
    private LocalDate issuedDate;

    @Column(name = "issuing_branch", length = 255)
    private String issuingBranch;

    // --- Date/Interest Details (Unified Fields) ---

    // For BG: Expiry Date, For FDR: Maturity Date
    @Column(name = "tenure_date")
    private LocalDate tenureDate;

    // Only for FDR
    @Column(name = "interest_rate", precision = 5, scale = 2)
    private BigDecimal interestRate;

    // --- Mode-Specific Details ---

    // Only for BG
    @Column(name = "guarantor_bank", length = 255)
    private String guarantorBank;

    // --- Status and Return Details ---

    @Column(name = "status", length = 20, nullable = false)
    private String status; // Active, Returned, Cancelled

    @Column(name = "cancellation_date")
    private LocalDate cancellationDate; // Date the original deposit was returned/cancelled

    // Existing field for return tracking
    @Column(name = "return_mode", length = 20)
    private String returnMode; // SameMode or AccountTransfer

    // **********************************************
    // NEW FIELDS ADDED FOR RETURN TRACKING
    // **********************************************

    /**
     * Stores the actual amount returned to the customer. This can be less than deposit_amount.
     */
    @Column(name = "return_amount", precision = 15, scale = 2)
    private BigDecimal returnAmount;

    /**
     * Stores the unique ID/Reference Number of the outward payment (return).
     * Since there is no online transaction, this captures the reference (e.g., Cheque No., new BG No. for refund).
     */
    @Column(name = "return_reference_no", length = 100)
    private String returnReferenceNo;

    /**
     * Stores the user-provided remark/reason for the return/cancellation.
     * Mapped as TEXT for maximum flexibility.
     */
    @Column(name = "return_remark", columnDefinition = "TEXT")
    private String returnRemark; // NEW FIELD with TEXT column definition
}