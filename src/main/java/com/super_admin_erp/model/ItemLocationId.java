//package com.super_admin_erp.model;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Embeddable;
//import java.io.Serializable;
//import java.util.Objects;
//
//@Embeddable
//public class ItemLocationId {
//
//	 @Column(name = "purchase_order_id",length = 30)
//    private String purchaseOrderId;   // FK to Purchase_Order
//	 @Column(name = "stock_id",length = 10)
//    private String stockId;           // FK to Stock
//	 @Column(name = "challan_id",length = 50)
//    private String challanId;         // FK to DeliveryChallan
//	 @Column(name = "serial_no",columnDefinition = "text")
//	 private String serialNo;
//	 
//
//    public ItemLocationId() {}
//
//    public ItemLocationId(String purchaseOrderId, String stockId, String challanId, String serailNo) {
//        this.purchaseOrderId = purchaseOrderId;
//        this.stockId = stockId;
//        this.challanId = challanId;
//        this.serialNo=serailNo;
//    }
//
//    // Getters/Setters
//    public String getPurchaseOrderId() {
//        return purchaseOrderId;
//    }
//    public void setPurchaseOrderId(String purchaseOrderId) {
//        this.purchaseOrderId = purchaseOrderId;
//    }
//    public String getStockId() {
//        return stockId;
//    }
//    public void setStockId(String stockId) {
//        this.stockId = stockId;
//    }
//    public String getChallanId() {
//        return challanId;
//    }
//    public void setChallanId(String challanId) {
//        this.challanId = challanId;
//    }
//
//    
//    
//    public String getSerialNo() {
//		return serialNo;
//	}
//
//	public void setSerialNo(String serialNo) {
//		this.serialNo = serialNo;
//	}
//
//	// equals & hashCode
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof ItemLocationId)) return false;
//        ItemLocationId that = (ItemLocationId) o;
//        return Objects.equals(purchaseOrderId, that.purchaseOrderId) &&
//               Objects.equals(stockId, that.stockId) &&
//               Objects.equals(challanId, that.challanId) && 
//               Objects.equals(serialNo, that.serialNo);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(purchaseOrderId, stockId, challanId);
//    }
//}


//nikhil new code




//
//@Embeddable
//public class ItemLocationId implements Serializable {
//
//	 @Column(name = "purchase_order_id",length = 30)
//	 private String purchaseOrderId;
//	 @Column(name = "stock_id",length = 10)
//	 private String stockId;
//	 @Column(name = "challan_id",length = 50)
//	 private String challanId;
//
//     // 🛠️ CORRECTED: Field name is 'serialNumber' for Java/JSON consistency
//	 @Column(name = "serial_no",columnDefinition = "text")
//	 private String serialNumber;
//
//
//	 public ItemLocationId() {}
//
//    // 🛠️ CORRECTED: Constructor parameter uses 'serialNumber'
//    public ItemLocationId(String purchaseOrderId, String stockId, String challanId, String serialNumber) {
//        this.purchaseOrderId = purchaseOrderId;
//        this.stockId = stockId;
//        this.challanId = challanId;
//        this.serialNumber = serialNumber;
//    }
//
//    // Getters/Setters
//    public String getPurchaseOrderId() {
//        return purchaseOrderId;
//    }
//    public void setPurchaseOrderId(String purchaseOrderId) {
//        this.purchaseOrderId = purchaseOrderId;
//    }
//    public String getStockId() {
//        return stockId;
//    }
//    public void setStockId(String stockId) {
//        this.stockId = stockId;
//    }
//    public String getChallanId() {
//        return challanId;
//    }
//    public void setChallanId(String challanId) {
//        this.challanId = challanId;
//    }
//
//    // 🛠️ CORRECTED: Getter name is 'getSerialNumber()' for JSON serializer
//    public String getSerialNumber() {
//		return serialNumber;
//	}
//
//    // 🛠️ CORRECTED: Setter name is 'setSerialNumber()'
//	public void setSerialNumber(String serialNumber) {
//		this.serialNumber = serialNumber;
//	}
//
//	// equals & hashCode
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof ItemLocationId)) return false;
//        ItemLocationId that = (ItemLocationId) o;
//        return Objects.equals(purchaseOrderId, that.purchaseOrderId) &&
//               Objects.equals(stockId, that.stockId) &&
//               Objects.equals(challanId, that.challanId) &&
//                // Ensure serialNumber is included in equals check
//               Objects.equals(serialNumber, that.serialNumber);
//    }
//
//    @Override
//    public int hashCode() {
//        // Ensure all primary key components are included
//        return Objects.hash(purchaseOrderId, stockId, challanId, serialNumber);
//    }
//}


//[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]
//[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[[]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]]



//
//@Embeddable
//public class ItemLocationId implements Serializable {
//
//	 @Column(name = "purchase_order_id",length = 30)
//	 private String purchaseOrderId;
//	 @Column(name = "stock_id",length = 10)
//	 private String stockId;
//	 @Column(name = "challan_id",length = 50)
//	 private String challanId;
//
//     // 🛠️ CORRECTED: Field name is 'serialNumber' for Java/JSON consistency
//	 @Column(name = "serial_no",columnDefinition = "text")
//	 private String serialNumber;
//
//
//	 public ItemLocationId() {}
//
//    // 🛠️ CORRECTED: Constructor parameter uses 'serialNumber'
//    public ItemLocationId(String purchaseOrderId, String stockId, String challanId, String serialNumber) {
//        this.purchaseOrderId = purchaseOrderId;
//        this.stockId = stockId;
//        this.challanId = challanId;
//        this.serialNumber = serialNumber;
//    }
//
//    // Getters/Setters
//    public String getPurchaseOrderId() {
//        return purchaseOrderId;
//    }
//    public void setPurchaseOrderId(String purchaseOrderId) {
//        this.purchaseOrderId = purchaseOrderId;
//    }
//    public String getStockId() {
//        return stockId;
//    }
//    public void setStockId(String stockId) {
//        this.stockId = stockId;
//    }
//    public String getChallanId() {
//        return challanId;
//    }
//    public void setChallanId(String challanId) {
//        this.challanId = challanId;
//    }
//
//    // 🛠️ CORRECTED: Getter name is 'getSerialNumber()' for JSON serializer
//    public String getSerialNumber() {
//		return serialNumber;
//	}
//
//    // 🛠️ CORRECTED: Setter name is 'setSerialNumber()'
//	public void setSerialNumber(String serialNumber) {
//		this.serialNumber = serialNumber;
//	}
//
//	// equals & hashCode
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (!(o instanceof ItemLocationId)) return false;
//        ItemLocationId that = (ItemLocationId) o;
//        return Objects.equals(purchaseOrderId, that.purchaseOrderId) &&
//               Objects.equals(stockId, that.stockId) &&
//               Objects.equals(challanId, that.challanId) &&
//                // Ensure serialNumber is included in equals check
//               Objects.equals(serialNumber, that.serialNumber);
//    }
//
//    @Override
//    public int hashCode() {
//        // Ensure all primary key components are included
//        return Objects.hash(purchaseOrderId, stockId, challanId, serialNumber);
//    }
//}


package com.super_admin_erp.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


//[[[[[[[[[[[[[[[[[[[[[[[[[[[10-Nov-2025]]]]]]]]]]]]]]]]]]]]]]]]]]]

@Embeddable
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode // Important for composite keys
public class ItemLocationId implements Serializable {

//	private static final long serialVersionUID = 1L;

	// Use columnDefinition = "text" as requested for PO Number (assuming it was
	// meant for PO, though not in the snippet)
	@Column(name = "po_number", columnDefinition = "text")
	private String poNumber;

	// Primary Key component (Stock ID)
	@Column(name = "stock_id", length = 10)
	private String stockId;

	// Primary Key component (Serial Number) - Set to TEXT as requested
	@Column(name = "serial_number", columnDefinition = "text")
	private String serialNumber;
}
