package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "service_order_history")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ServiceOrderHistory {

    @Id
    @Column(name = "equip_id", nullable = false, length = 50)
    private String equipId;   // Primary Key (varchar)

    // ⭐ FOREIGN KEY → purchase_order.po_number
    @ManyToOne
    @JoinColumn(name = "po_number", referencedColumnName = "po_number")
    private PurchaseOrder purchaseOrder;

    @Column(name = "start_dt")
    private LocalDate startDt;

    @Column(name = "end_dt")
    private LocalDate endDt;
}
