package com.super_admin_erp.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode // Essential for composite keys
public class OemWorkId implements Serializable {

	private static final long serialVersionUID = 1L;

    // Primary Key component (OEM Reference Number)
	@Column(name = "oem_ref_number", length = 50) // Assuming a standard length
	private String oemRefNumber;

    // Primary Key component (PO Number) - Set to TEXT for consistency
	@Column(name = "po_number", columnDefinition = "text")
	private String poNumber;

    // Primary Key component (Serial Number) - Set to TEXT for consistency
	@Column(name = "serial_number", columnDefinition = "text")
	private String serialNumber;
	
    // Primary Key component (Stock ID)
	@Column(name = "stock_id", length = 10) // Assuming a standard length
	private String stockId;
}