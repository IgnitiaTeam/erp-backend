package com.super_admin_erp.dto;

import java.time.LocalDate;
import java.util.List;

// DTO to receive all common assignment details and a list of specific serials
public class SerialAssignmentRequestDto {

    // --- Assignment Grouping/Location Details (Common to all serials in this batch) ---
    private String poNumber;
    private String customerName;
    private String addressLine1; // Full address included
    private String addressLine2;
    private String district;
    private String state;
    private String pinCode;
    
    // 🎯 CRITICAL FIX: Missing field for ItemLocationId
    private String challanId; 

    // --- Engineer & Date Details ---
    private List<String> engineerIds; // List of engineers assigned (usually one)
    private LocalDate fromDate;
    private LocalDate toDate;
    private Boolean forceAssignment; // Flag to override conflict warnings

    // --- The critical list of all serials to be saved ---
    private List<ItemSerialDetailDto> assignedItems; 

    // Default No-Args Constructor (Mandatory)
    public SerialAssignmentRequestDto() {}
    
    // =========================================================
    // Getters and Setters for SerialAssignmentRequestDto
    // =========================================================

    public String getPoNumber() { return poNumber; }
    public void setPoNumber(String poNumber) { this.poNumber = poNumber; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getAddressLine1() { return addressLine1; }
    public void setAddressLine1(String addressLine1) { this.addressLine1 = addressLine1; }

    public String getAddressLine2() { return addressLine2; }
    public void setAddressLine2(String addressLine2) { this.addressLine2 = addressLine2; }

    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPinCode() { return pinCode; }
    public void setPinCode(String pinCode) { this.pinCode = pinCode; }
    
    // 🎯 CRITICAL FIX: Getter/Setter for the missing field
    public String getChallanId() { return challanId; }
    public void setChallanId(String challanId) { this.challanId = challanId; }

    public List<String> getEngineerIds() { return engineerIds; }
    public void setEngineerIds(List<String> engineerIds) { this.engineerIds = engineerIds; }

    public LocalDate getFromDate() { return fromDate; }
    public void setFromDate(LocalDate fromDate) { this.fromDate = fromDate; }

    public LocalDate getToDate() { return toDate; }
    public void setToDate(LocalDate toDate) { this.toDate = toDate; }

    public Boolean getForceAssignment() { return forceAssignment; }
    public void setForceAssignment(Boolean forceAssignment) { this.forceAssignment = forceAssignment; }

    public List<ItemSerialDetailDto> getAssignedItems() { return assignedItems; }
    public void setAssignedItems(List<ItemSerialDetailDto> assignedItems) { this.assignedItems = assignedItems; }

    // =========================================================
    // Inner Class for Serial Details (ItemSerialDetailDto)
    // =========================================================
    
    public static class ItemSerialDetailDto {
        private String stockId;
        private String serialNumber;
        private String itemDescription; 
        
        // Default No-Args Constructor (Mandatory)
        public ItemSerialDetailDto() {}

        // All-Args Constructor (Optional, but useful)
        public ItemSerialDetailDto(String stockId, String serialNumber, String itemDescription) {
            this.stockId = stockId;
            this.serialNumber = serialNumber;
            this.itemDescription = itemDescription;
        }

        // Getters and Setters
        public String getStockId() { return stockId; }
        public void setStockId(String stockId) { this.stockId = stockId; }

        public String getSerialNumber() { return serialNumber; }
        public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

        public String getItemDescription() { return itemDescription; }
        public void setItemDescription(String itemDescription) { this.itemDescription = itemDescription; }
    }
}