package com.super_admin_erp.dto;

import java.io.Serializable;
import java.sql.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ReceiptDelayDetailsDto implements Serializable {

    // PO Info
    private String poType;
    private String poNumber;
    private Date poDate;

    // ✅ Vendor PO Info
    private String vendorPoNumber;

    // ✅ Product/Item Info
    private String itemId;
    private String description;
    private Integer qty;

    // ✅ Receipt Delay Dates
    private Date eddDate;
    private Date addDate;
    private Integer delayDays;

    // Customer Info
    private String customerName;

    // Office Address
    private String officeAddress1;
    private String officeAddress2;
    private String officeDistrict;
    private String officeState;
    private String officePincode;

    // ✅ Constructor must match SELECT order exactly
    public ReceiptDelayDetailsDto(
            String poType,
            String poNumber,
            Date poDate,
            String vendorPoNumber,
            String itemId,
            String description,
            Integer qty,
            Date eddDate,
            Date addDate,
            Integer delayDays,
            String customerName,
            String officeAddress1,
            String officeAddress2,
            String officeDistrict,
            String officeState,
            String officePincode
    ) {
        this.poType = poType;
        this.poNumber = poNumber;
        this.poDate = poDate;
        this.vendorPoNumber = vendorPoNumber;
        this.itemId = itemId;
        this.description = description;
        this.qty = qty;
        this.eddDate = eddDate;
        this.addDate = addDate;
        this.delayDays = delayDays;
        this.customerName = customerName;
        this.officeAddress1 = officeAddress1;
        this.officeAddress2 = officeAddress2;
        this.officeDistrict = officeDistrict;
        this.officeState = officeState;
        this.officePincode = officePincode;
    }
}
