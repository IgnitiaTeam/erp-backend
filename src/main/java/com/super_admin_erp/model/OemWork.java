package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "oem_work")
public class OemWork {

    // --- Composite Key ---
    @EmbeddedId
    private OemWorkId id;

    // --- Data Fields from Schema Image ---
    
    @Column(name = "oem_id", length = 30)
    private String oemId;

    // 🔥 CORRECTED: Date when the OEM Reference was given (First 'date' field)
    @Column(name = "oem_reference_date") // Mapped to the first 'date' in the schema
    private LocalDate oemReferenceDate; 
    
    @Column(name = "oem_installation_date")
    private LocalDate oemInstallationDate; 

    @Column(name = "status", length = 50)
    private String status;
    
    // 🔥 CORRECTED: Date when the status was changed (Second 'date' field)
    @Column(name = "status_change_date") // Mapped to the second 'date' in the schema
    private LocalDate statusChangeDate;

    // --- Relationships ---

    // 1. Foreign Key (vendor_po) to VendorPoInvoice (Assumed link to invoice_id)
    @ManyToOne
    @JoinColumn(name = "vendor_po_number", referencedColumnName = "vendor_po_number", nullable = false)
    private GeneratePo vendorPoNumber; 

    // 2. Relationship back to ItemLocation (The specific item/serial being tracked)
//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumns({
//        @JoinColumn(name = "po_number", referencedColumnName = "po_number", insertable = false, updatable = false),
//        @JoinColumn(name = "serial_number", referencedColumnName = "serial_number", insertable = false, updatable = false),
//        @JoinColumn(name = "stock_id", referencedColumnName = "stock_id", insertable = false, updatable = false)
//    })
//    private ItemLocation itemLocation;
    
 // ⭐ NEW FIELD — Store the PDF path returned after upload
    @Column(name = "oem_pdf_path", columnDefinition = "text")
    private String pdfPath;
}