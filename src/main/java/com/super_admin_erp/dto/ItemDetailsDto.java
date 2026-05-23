//package com.super_admin_erp.dto;
//
//import java.io.Serializable;
//import java.util.List;
//
//public class ItemDetailsDto implements Serializable {
//
//    private String itemId;
//    private String itemDescription;
//    private Long quantity; // ✅ changed to Long
//    private String oemId;
//    private String oemName;
//    private List<String> serialNumbers;
//
//    // ✅ Constructor for JPQL projection (matches repository query)
//    public ItemDetailsDto(String itemId, String itemDescription, Long quantity, String oemId, String oemName) {
//        this.itemId = itemId;
//        this.itemDescription = itemDescription;
//        this.quantity = quantity;
//        this.oemId = oemId;
//        this.oemName = oemName;
//    }
//
//    public ItemDetailsDto() {}
//
//    // Getters and Setters
//    public String getItemId() { return itemId; }
//    public void setItemId(String itemId) { this.itemId = itemId; }
//
//    public String getItemDescription() { return itemDescription; }
//    public void setItemDescription(String itemDescription) { this.itemDescription = itemDescription; }
//
//    public Long getQuantity() { return quantity; }
//    public void setQuantity(Long quantity) { this.quantity = quantity; }
//
//    public String getOemId() { return oemId; }
//    public void setOemId(String oemId) { this.oemId = oemId; }
//
//    public String getOemName() { return oemName; }
//    public void setOemName(String oemName) { this.oemName = oemName; }
//
//    public List<String> getSerialNumbers() { return serialNumbers; }
//    public void setSerialNumbers(List<String> serialNumbers) { this.serialNumbers = serialNumbers; }
//}




package com.super_admin_erp.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * DTO representing detailed item information for Engineer Allocation.
 * Includes item info, quantity, OEM info, serial numbers, and serial statuses.
 */
public class ItemDetailsDto implements Serializable {

    private String itemId;
    private String itemDescription;
    private Long quantity;
    private String oemId;
    private String oemName;
    private List<String> serialNumbers; // Used for "Waiting for Allocation"
    private List<Map<String, String>> serialDetails; // Used for "Installation Not Done" (serial + status)

    // ✅ Constructor for JPQL projection (matches repository query)
    public ItemDetailsDto(String itemId, String itemDescription, Long quantity, String oemId, String oemName) {
        this.itemId = itemId;
        this.itemDescription = itemDescription;
        this.quantity = quantity;
        this.oemId = oemId;
        this.oemName = oemName;
    }

    public ItemDetailsDto() {}

    // ======== Getters & Setters ========

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getItemDescription() { return itemDescription; }
    public void setItemDescription(String itemDescription) { this.itemDescription = itemDescription; }

    public Long getQuantity() { return quantity; }
    public void setQuantity(Long quantity) { this.quantity = quantity; }

    public String getOemId() { return oemId; }
    public void setOemId(String oemId) { this.oemId = oemId; }

    public String getOemName() { return oemName; }
    public void setOemName(String oemName) { this.oemName = oemName; }

    public List<String> getSerialNumbers() { return serialNumbers; }
    public void setSerialNumbers(List<String> serialNumbers) { this.serialNumbers = serialNumbers; }

    public List<Map<String, String>> getSerialDetails() { return serialDetails; }
    public void setSerialDetails(List<Map<String, String>> serialDetails) { this.serialDetails = serialDetails; }
}
