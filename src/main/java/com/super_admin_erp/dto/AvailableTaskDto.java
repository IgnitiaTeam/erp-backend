package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * DTO for showing grouped tasks across multiple tabs:
 * - Waiting for Allocation
 * - Installation Not Complete
 * - Installation Done by Engineer
 * - Customer Approval Uploads
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AvailableTaskDto implements Serializable {

    private String poNumber;
    private String customerId;
    private String customerName;

    private String addressLine1;
    private String addressLine2;
    private String district;
    private String state;
    private Integer  pinCode;

    private Long quantity;              // Qty of serials/items
    private String customerOfficeId;

    private String engineerName;        // Used in Not Done + Done by Engineer

    private String pdfPath;             // Used in Customer Approval Uploads
    private LocalDate irSignDate;       // Used in Customer Approval Uploads

    // ---------------------------
    //  Custom Constructors
    // ---------------------------

    /** Constructor for "Waiting Allocation" type queries */
    public AvailableTaskDto(
            String poNumber,
            String customerId,
            String customerName,
            String addressLine1,
            String addressLine2,
            String district,
            String state,
            Integer pinCode,
            Long quantity,
            String customerOfficeId
    ) {
        this.poNumber = poNumber;
        this.customerId = customerId;
        this.customerName = customerName;
        this.addressLine1 = addressLine1;
        this.addressLine2 = addressLine2;
        this.district = district;
        this.state = state;
        this.pinCode = pinCode;
        this.quantity = quantity;
        this.customerOfficeId = customerOfficeId;
    }

    /** Constructor for queries that also include engineer name */
    public AvailableTaskDto(
            String poNumber,
            String customerId,
            String customerName,
            String addressLine1,
            String addressLine2,
            String district,
            String state,
            Integer pinCode,
            Long quantity,
            String customerOfficeId,
            String engineerName
    ) {
        this(
                poNumber,
                customerId,
                customerName,
                addressLine1,
                addressLine2,
                district,
                state,
                pinCode,
                quantity,
                customerOfficeId
        );
        this.engineerName = engineerName;
    }
}
