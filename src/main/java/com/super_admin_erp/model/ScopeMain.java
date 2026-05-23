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
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "scope_main")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScopeMain {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "PO Number is required")
    @Column(name = "po_number", nullable = false, unique = true, length = 50)
    private String poNumber;

    @NotBlank(message = "PO Type is required")
    @Column(name = "po_type", nullable = false, length = 20)
    private String poType;

    @NotNull(message = "PO Date is required")
    @Column(name = "po_date", nullable = false)
    private LocalDate poDate;

    @NotBlank(message = "Customer ID is required")
    @Column(name = "customer_id", nullable = false, length = 20)
    private String customerId;

    @NotBlank(message = "Customer Name is required")
    @Column(name = "customer_name", nullable = false, length = 255)
    private String customerName;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    // One-to-Many relationship - removed to avoid circular reference issues
    @OneToMany(mappedBy = "scopeMain", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ScopeDetails> scopeDetails = new ArrayList<>();
}