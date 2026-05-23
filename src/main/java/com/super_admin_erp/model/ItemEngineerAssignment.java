package com.super_admin_erp.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Table(name = "item_engineer_assignment") // The new join table
//public class ItemEngineerAssignment {
//
//    @EmbeddedId
//    private ItemEngineerAssignmentId id;
//
//    // --- Task/Assignment Details (Unique per engineer) ---
//    
//    @Column(name = "from_date")
//    private LocalDate fromDate;
//
//    @Column(name = "to_date")
//    private LocalDate toDate;
//
//    @Column(name = "status", length = 15 ) // e.g., "ASSIGNED", "IN_PROGRESS", "DONE"
//    private String status; 
//
//    @Column(name = "notes", columnDefinition = "text")
//    private String notes;
//    
//    @Column(name = "is_allocated", nullable = false)
//    private boolean isAllocated = true; // Assignment implies allocation
//
//    // --- Relationships ---
//    
//    // 1. ManyToOne link back to the specific ItemLocation (MANDATORY for JPA)
//    @ManyToOne(fetch = FetchType.LAZY)
//    
//    // 🎯 FIX: The order of @JoinColumn entries MUST MATCH the field order 
//    // in ItemEngineerAssignmentId (which is inherited from ItemLocationId).
//    @JoinColumns({
//        @JoinColumn(name = "purchase_order_id", referencedColumnName = "purchase_order_id", insertable = false, updatable = false), // 1. PO
//        @JoinColumn(name = "stock_id", referencedColumnName = "stock_id", insertable = false, updatable = false),                   // 2. Stock ID
//        @JoinColumn(name = "challan_id", referencedColumnName = "challan_id", insertable = false, updatable = false),               // 3. Challan ID
//        @JoinColumn(name = "serial_number", referencedColumnName = "serial_no", insertable = false, updatable = false)             // 4. Serial Number
//    })
//    private ItemLocation itemLocation;
//    // 2. ManyToOne link to the EngineerMaster table (assuming this model exists)
//    // @ManyToOne(fetch = FetchType.LAZY)
//    // @MapsId("engineerId")
//    // @JoinColumn(name = "engineer_id", referencedColumnName = "engineer_id", insertable = false, updatable = false)
//    // private EngineerMaster engineer;
//}





@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "er_assign")
public class ItemEngineerAssignment {

    // Composite Key
    @EmbeddedId
    private ItemEngineerAssignmentId id;

    // Dates removed — assignment date is now part of the composite key (id.assignDate)

    @Column(name = "remarks", columnDefinition = "text")
    private String remarks;

    @Column(name = "is_allocated", nullable = false)
    private boolean isAllocated; // keep this flag as before

    // You may add other columns here if required, but fromDate/toDate removed as requested
}