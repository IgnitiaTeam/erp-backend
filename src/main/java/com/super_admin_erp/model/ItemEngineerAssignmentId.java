package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects; 

// 🎯 FIX: Changed to public to be visible to the repository package
//@Embeddable
//@Getter
//@Setter
//@NoArgsConstructor
//// Note: Using @EqualsAndHashCode and @ToString from Lombok is often cleaner, but 
//// we'll keep the manual implementation for equals/hashCode as provided in the original code.
//public class ItemEngineerAssignmentId implements Serializable {
//    
//    // Composite ID components that link to the ItemLocation's primary key
//    @Column(name = "purchase_order_id", length = 30)
//    private String purchaseOrderId;
//    
//    @Column(name = "stock_id", length = 10)
//    private String stockId;
//    
//    @Column(name = "challan_id", length = 50)
//    private String challanId;
//    
//    @Column(name = "serial_number", columnDefinition = "text")
//    private String serialNumber;
//
//    // The second part of the composite key for this assignment table
//    @Column(name = "engineer_id", length = 30)
//    private String engineerId; 
//
//    // Constructor to match the fields
//    public ItemEngineerAssignmentId(String purchaseOrderId, String stockId, String challanId, String serialNumber, String engineerId) {
//        this.purchaseOrderId = purchaseOrderId;
//        this.stockId = stockId;
//        this.challanId = challanId;
//        this.serialNumber = serialNumber;
//        this.engineerId = engineerId;
//    }
//    
//    // Manual Getters/Setters included for completeness (Lombok handles this if not specified)
//    public String getPurchaseOrderId() { return purchaseOrderId; }
//    public void setPurchaseOrderId(String purchaseOrderId) { this.purchaseOrderId = purchaseOrderId; }
//    public String getStockId() { return stockId; }
//    public void setStockId(String stockId) { this.stockId = stockId; }
//    public String getChallanId() { return challanId; }
//    public void setChallanId(String challanId) { this.challanId = challanId; }
//    public String getSerialNumber() { return serialNumber; }
//    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }
//    public String getEngineerId() { return engineerId; }
//    public void setEngineerId(String engineerId) { this.engineerId = engineerId; }
//
//
//    // equals and hashCode implementation
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        ItemEngineerAssignmentId that = (ItemEngineerAssignmentId) o;
//        return Objects.equals(purchaseOrderId, that.purchaseOrderId) && 
//               Objects.equals(stockId, that.stockId) && 
//               Objects.equals(challanId, that.challanId) && 
//               Objects.equals(serialNumber, that.serialNumber) && 
//               Objects.equals(engineerId, that.engineerId);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(purchaseOrderId, stockId, challanId, serialNumber, engineerId);
//    }
//}






@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class ItemEngineerAssignmentId implements Serializable {

    // PO Number (text)
    @Column(name = "po_number", columnDefinition = "text")
    private String poNumber;

    // Office/Customer Address ID
    @Column(name = "office_address_id", length = 30)
    private String officeAddressId;

    // Engineer ID
    @Column(name = "er_id", length = 30)
    private String engineerId;

    // Customer ID
    @Column(name = "customer_id", length = 5)
    private String customerid;

    // NEW: assign date (each date in the range becomes a separate row)
    @Column(name = "assign_date")
    private LocalDate assignDate;
}