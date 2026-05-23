package com.super_admin_erp.dto;

import java.io.Serializable;
import java.sql.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VendorOrderPendingDetailsDto implements Serializable {

    // PO Info
    private String poType;
    private String poNumber;
    private Date poDate;

    // ✅ Vendor PO Info (Generated Date + Delay Days)
    private Date vendorPoDate;
    private Integer delayDays;

    // Customer Info
    private String customerName;

    // Office Address
    private String officeAddress1;
    private String officeAddress2;
    private String officeDistrict;
    private String officeState;
    private String officePincode;   // ✅ STRING (IMPORTANT)

    // ✅ Constructor for native query mapping (must match SELECT order exactly)
    public VendorOrderPendingDetailsDto(
            String poType,
            String poNumber,
            Date poDate,
            Date vendorPoDate,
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
        this.vendorPoDate = vendorPoDate;
        this.delayDays = delayDays;
        this.customerName = customerName;
        this.officeAddress1 = officeAddress1;
        this.officeAddress2 = officeAddress2;
        this.officeDistrict = officeDistrict;
        this.officeState = officeState;
        this.officePincode = officePincode;
    }
}
