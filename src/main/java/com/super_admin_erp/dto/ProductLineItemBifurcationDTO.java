package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductLineItemBifurcationDTO {

    private String itemId;      // ✅ MUST MATCH ENTITY ID

    private Boolean isNew;
    private String poNumber;
    private String poItemId;
    private Integer sno;
    private String description;
    private String partNo;
    private String modelNo;
    private String vendorId;
    private String oemId;
    private String itemType;
    private Integer qty;
    private Double unitPrice;
    private Double totalPrice;
    private String taxPer;
    private String taxValue;
    private String grandTotal;
}

