package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "security") // Recommended to rename for clarity, e.g., 'security_transaction'
public class SecurityTransaction {

    @Id
    @Column(name = "transaction_id", length = 20)
    private String transactionId;

    // 0 = EMD, 1 = Security
    @Column(name = "deposit_category", nullable = false)
    private Integer depositCategory;

    // Core Identifiers
    @Column(name = "customer_id", nullable = false, length = 10)
    private String customerId;

    // --- NEW FIELD: To link the Return record back to the original Deposit record ---
    @Column(name = "original_tx_id", length = 20)
    private String originalTransactionId; // The ID of the initial deposit (NULL for original deposits)

    // --- NEW FIELD: To distinguish between Deposit (1) and Return (0) transactions ---
    // (Alternative to using depositCategory, which is already tied to EMD/Security)
    // Using a simple Integer/Enum for type is better for the same table structure
    @Column(name = "transaction_type", nullable = false)
    private Integer transactionType; // 1 = DEPOSIT, 0 = RETURN

    // EMD Specific Fields (Nullable for Security)
    @Column(name = "bid_no")
    private String bidNo;

    @Column(name = "bid_date")
    private LocalDate bidDate;

    // Security Specific Fields (Nullable for EMD)
    @Column(name = "po_number")
    private String poNumber;

    @Column(name = "po_date")
    private LocalDate poDate;

    // Mode & Financial Details
    @Column(name = "deposit_amount", nullable = false)
    private Double depositAmount;

    @Column(name = "deposit_mode", nullable = false, length = 15)
    private String depositMode; // e.g., "BG", "FDR", "RTGS/NEFT"

    @Column(name = "instrument_no", length = 50)
    private String instrumentNo;

    @Column(name = "bank_name", length = 100)
    private String bankName;

    @Column(name = "account_no", length = 50)
    private String accountNo;
    
    // --- NEW FIELD: For RTGS/NEFT IFSC Code ---
    @Column(name = "ifsc_code", length = 20)
    private String ifscCode; // Required for electronic transfers

    @Column(name = "tenure", length = 20)
    private String tenure; // Duration/validity period

    @Column(name = "issuing_branch", columnDefinition = "text")
    private String issuingBranch;

    @Column(name = "issued_date", nullable = false)
    private LocalDate issuedDate;

    // Status Field
    @Column(name = "status", length = 30) // Increased length to accommodate 'Returned (RTGS/NEFT)'
    private String status; // e.g., 'Active', 'Returned (Instrument)', 'Returned (RTGS/NEFT)'

    // --- NEW FIELD: The date the instrument/deposit was cancelled/returned ---
    @Column(name = "cancellation_date")
    private LocalDate cancellationDate; 
}