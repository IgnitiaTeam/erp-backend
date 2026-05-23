package com.super_admin_erp.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDate;
import java.util.ArrayList; 
import java.util.List;     
//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Table(name = "item_location")
//public class ItemLocation {
//
//
//    @EmbeddedId
//    private ItemLocationId id;
//
//
//    @Column(name = "item_description",columnDefinition = "text")
//    private String itemDescription;
//    
//    @Column(name="serial_number",columnDefinition = "text")
//    private String serialNumber; // Redundant but kept as per your model 
//
//    // Address fields
//    @Column(name = "address_line1",columnDefinition = "text")
//    private String addressLine1;
//    @Column(name = "address_line2",columnDefinition = "text")
//    private String addressLine2;
//    @Column(name = "district",length = 60)
//    private String district;
//    @Column(name = "state",length = 60)
//    private String state;
//    @Column(name = "pincode",length = 8)
//    private String pinCode;
//    @Column(name = "contact",precision = 10, scale = 0)
//    private Long contact;
//
//    // Flag to indicate the location has been saved
//    private boolean saved;
//
//    // --- 🎯 NEW FIELD FOR PDF PATH ---
//    @Column(name = "installation_pdf_path", columnDefinition = "text")
//    private String installationPdfPath;
//    // --- END NEW FIELD ---
//
//    // We only keep is_allocated and customer_name in ItemLocation
//    // is_allocated now means "is available for assignment"
//    @Column(name = "is_allocated", nullable = false)
//    private boolean isAllocated = false; 
//    
//    // Customer name is kept here as it's the property of the item/task group, not the engineer assignment
//    @Column(name = "customer_name", columnDefinition = "text") 
//    private String customerName; 
//
//    // --- One-to-Many Relationship to the Join Table ---
//    @OneToMany(mappedBy = "itemLocation", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<ItemEngineerAssignment> assignments = new ArrayList<>();
//
//    // --- END MODIFIED FIELDS ---
//    
//    @ManyToOne
//    @JoinColumn(name = "customer_office_id",referencedColumnName = "customer_office_id")
//    private CustomerOfficeMaster customerOfficeMaster;
//}


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "item_location")
public class ItemLocation {

    // --- Composite Key ---
    @EmbeddedId
    private ItemLocationId id;

    // --- Data Fields from Schema Image ---

    // 'status' column from schema
    @Column(name = "status", length = 50)
    private String status;
    
    @Column(name = "item_type", length = 20)
    private String itemType;

    
    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "customer_id")
    private CustomerMaster customerMaster;

    // --- Relationships (Simplified) ---

    // ManyToOne to CustomerOfficeMaster (Placeholder for relationship logic, based on customer_office_id)
    // NOTE: If this is the FK, you must manage inserts/updates correctly or remove this relationship.
    // Assuming you want the relationship:
    @ManyToOne
    @JoinColumn(name = "customer_office_id", referencedColumnName = "customer_office_id")
    private CustomerOfficeMaster customerOfficeMaster;
    
//    [[[[[[[[[[[[[[[[new code 12 feb]]]]]]]]]]]]]]]]
    @Column(name = "warrenty_date")
    private LocalDate warrentyDate;

    @Column(name = "installation_date")
    private LocalDate installationDate;


    // One-to-Many Relationship to the Join Table (ItemEngineerAssignment - Placeholder)
//    @OneToMany(mappedBy = "itemLocation", cascade = CascadeType.ALL, orphanRemoval = true)
//    private List<ItemEngineerAssignment> assignments = new ArrayList<>();
}