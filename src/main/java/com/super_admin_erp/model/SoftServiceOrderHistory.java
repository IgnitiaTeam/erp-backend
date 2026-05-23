package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "soft_service_order_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SoftServiceOrderHistory {

    @Id
    @Column(name = "software_id", nullable = false, length = 50)
    private String softwareId;   // Primary Key

    // ⭐ FOREIGN KEY → purchase_order.po_number
    @ManyToOne
    @JoinColumn(name = "po_number", referencedColumnName = "po_number")
    private PurchaseOrder purchaseOrder;

    @Column(name = "start_dt")
    private LocalDate startDt;

    @Column(name = "end_dt")
    private LocalDate endDt;
}
