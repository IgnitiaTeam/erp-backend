package com.super_admin_erp.model;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Composite Primary Key for the IrUpload entity (ir_upload_table).
 * Uses po_number, customer_id, and customer_office_id.
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class IrUploadId implements Serializable {

    @Column(name = "po_number", columnDefinition = "text")
    private String poNumber;

    @Column(name = "customer_id", length = 30)
    private String customerId;

    @Column(name = "customer_office_id", length = 30)
    private String customerOfficeId;

    @Column(name = "ir_sign_date")
    private LocalDate irSignDate; // part of PK
}
