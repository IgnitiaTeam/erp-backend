package com.super_admin_erp.model;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * Composite Primary Key for the Installation entity.
 * Uses installation_date, serial_number, and po_number.
 */
@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode // Essential for composite keys
public class InstallationId implements Serializable {

//	private static final long serialVersionUID = 1L;

    // Primary Key component (Installation Date) - CRITICAL
	@Column(name = "installation_date")
	private LocalDate installationDate;

    // Primary Key component (Serial Number) - Set to TEXT for consistency
	@Column(name = "serial_number", columnDefinition = "text")
	private String serialNumber;
	
    // Primary Key component (PO Number) - Set to TEXT for consistency
	@Column(name = "po_number", columnDefinition = "text")
	private String poNumber;
}