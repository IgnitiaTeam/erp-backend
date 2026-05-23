package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "soft_b2b_detail")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SoftB2bDetail {

    @Id
    @Column(name = "software_id", nullable = false, length = 50)
    private String softwareId;   // Primary Key (varchar)

    // ⭐ FOREIGN KEY → vendor.vendor_id
    @ManyToOne
    @JoinColumn(name = "vendor_id", referencedColumnName = "vendor_id")
    private Vendor vendor;

    // ⭐ FOREIGN KEY → purchase_order.po_number
    @ManyToOne
    @JoinColumn(name = "po_number", referencedColumnName = "po_number")
    private PurchaseOrder purchaseOrder;
}
