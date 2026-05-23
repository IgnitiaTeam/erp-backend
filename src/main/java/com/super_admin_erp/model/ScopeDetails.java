package com.super_admin_erp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "scope_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScopeDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "PO Number is required")
    @Column(name = "po_number", nullable = false, columnDefinition = "TEXT")
    private String poNumber;

    @Column(name = "pdf_file_name", length = 500)
    private String pdfFileName;

    @Column(name = "pdf_file_path", length = 1000)
    private String pdfFilePath;

    @NotBlank(message = "Communication method is required")
    @Column(name = "communicated_via", nullable = false, length = 50)
    private String communicatedVia;

    @NotBlank(message = "Initiator is required")
    @Column(name = "initiated_by", nullable = false, length = 50)
    private String initiatedBy;

    @NotNull(message = "Date is required")
    @Column(name = "date", nullable = false)
    private LocalDate date;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "po_number", referencedColumnName = "po_number", 
                insertable = false, updatable = false)
    private ScopeMain scopeMain;
}