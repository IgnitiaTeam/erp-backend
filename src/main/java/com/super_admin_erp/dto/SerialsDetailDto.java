package com.super_admin_erp.dto;

import com.super_admin_erp.model.ItemLocationId;
import java.io.Serializable;
import java.util.List;

// DTO representing the detailed breakdown of unallocated serials for a selected task group.
public class SerialsDetailDto implements Serializable {

    // --- Header/Grouping Details (Common to all serials in the list) ---
    private String poNumber;
    private String challanId;
    private String itemDescription;
    private String customerName; 
    
    // Address fields for location confirmation
    private String addressLine1;
    private String addressLine2;
    private String district;
    private String state;
    private String pinCode;
    
    // --- Aggregated/Core Data ---
    private Long totalQuantity; // The count of serials returned
    
    // The list of actual serial numbers (for display)
    private List<String> unallocatedSerials; 
    
    // The list of full composite keys (CRITICAL for the assignment POST payload, API 4)
    private List<ItemLocationId> itemsToAssignKeys; 

    // Default No-Args Constructor
    public SerialsDetailDto() {}

    // =========================================================
    // Getters and Setters (Omitted for brevity in this response, but mandatory)
    // =========================================================
    
    // Example Getters:
    public String getPoNumber() { return poNumber; }
    public String getItemDescription() {
		return itemDescription;
	}

	public void setItemDescription(String itemDescription) {
		this.itemDescription = itemDescription;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getAddressLine1() {
		return addressLine1;
	}

	public void setAddressLine1(String addressLine1) {
		this.addressLine1 = addressLine1;
	}

	public String getAddressLine2() {
		return addressLine2;
	}

	public void setAddressLine2(String addressLine2) {
		this.addressLine2 = addressLine2;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getPinCode() {
		return pinCode;
	}

	public void setPinCode(String pinCode) {
		this.pinCode = pinCode;
	}

	public void setPoNumber(String poNumber) { this.poNumber = poNumber; }

    public String getChallanId() { return challanId; }
    public void setChallanId(String challanId) { this.challanId = challanId; }

    public Long getTotalQuantity() { return totalQuantity; }
    public void setTotalQuantity(Long totalQuantity) { this.totalQuantity = totalQuantity; }
    
    // ... all other getters/setters for address, customerName, itemDescription ...

    public List<String> getUnallocatedSerials() { return unallocatedSerials; }
    public void setUnallocatedSerials(List<String> unallocatedSerials) { this.unallocatedSerials = unallocatedSerials; }
    
    public List<ItemLocationId> getItemsToAssignKeys() { return itemsToAssignKeys; }
    public void setItemsToAssignKeys(List<ItemLocationId> itemsToAssignKeys) { this.itemsToAssignKeys = itemsToAssignKeys; }
}