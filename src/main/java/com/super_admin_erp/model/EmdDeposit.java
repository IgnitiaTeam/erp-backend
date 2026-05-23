package com.super_admin_erp.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.math.BigDecimal;

@Data // Generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor // Generates a constructor with no arguments
@AllArgsConstructor // Generates a constructor with all arguments
@Builder // Provides a fluent builder API for creating instances
@Entity
@Table(name = "emd_transactions")
public class EmdDeposit {

    // --- EMD Identification and Core Details ---

    @Id
    @Column(name = "bid_no", length = 50, nullable = false)
    private String bidNo; // PRIMARY KEY

    @Column(name = "original_transaction_id", length = 100, unique = true, nullable = false)
    private String originalTransactionId; // Unique ID from FE for search/logging

    @Column(name = "bid_date")
    private LocalDate bidDate;

    // --- Customer Details ---
    @Column(name = "customer_id", length = 50, nullable = false)
    private String customerId; // Linked to CustomerMaster

    // --- Financial & Mode Details ---

    @Column(name="deposit_amount", precision = 15, scale = 2, nullable = false)
    private BigDecimal depositAmount; // The amount of the original deposit

    @Column(name = "deposit_mode", length = 20, nullable = false)
    private String depositMode; // DD, BG, FDR, Online

    @Column(name = "instrument_id", length = 50, nullable = false)
    private String instrumentId; // Instrument No. OR Online Transaction/Reference No.

    @Column(name = "issued_date", nullable = false)
    private LocalDate issuedDate;

    @Column(name = "issuing_branch", length = 50)
    private String issuingBranch;

    @Column(name = "beneficiary_bank_name", length = 50)
    private String beneficiaryBankName; // The bank that issued the instrument

    // --- Date/Interest Details (Unified Fields) ---

    // For BG: Expiry Date, For FDR: Maturity Date, For DD/Online: NULL
    @Column(name = "tenure_date")
    private LocalDate tenureDate;

    // Only for FDR
    @Column(name = "interest_rate", precision = 5, scale = 2)
    private BigDecimal interestRate;

    // --- Mode-Specific Details ---

    // Only for BG (Guarantor Bank)
    @Column(name = "guarantor_bank", length = 100)
    private String guarantorBank;

    // Only for Online (RTGS/NEFT/CC)
    @Column(name = "online_sub_mode", length = 20)
    private String onlineSubMode;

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
     * Stores the unique Transaction ID/Reference Number of the outward payment (return).
     * This maps to the frontend's 'returnReferenceNo'.
     */
    @Column(name = "return_reference_no", length = 50)
    private String returnReferenceNo;

    /**
     * Stores the user-provided remark/reason for the return/cancellation.
     * Mapped as TEXT for maximum flexibility.
     */
    @Column(name = "return_remark", columnDefinition = "TEXT")
    private String returnRemark; // NEW FIELD with TEXT column definition
}