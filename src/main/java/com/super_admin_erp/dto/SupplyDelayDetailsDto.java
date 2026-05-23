package com.super_admin_erp.dto;

import java.io.Serializable;
import java.sql.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SupplyDelayDetailsDto implements Serializable {

    private String poType;
    private String poNumber;

    // ✅ End Date & Challan Date
    private Date endDate;
    private Date challanDate;
    private Integer delayDays;

    // Customer Info
    private String customerName;

    // Office Address
    private String officeAddress1;
    private String officeAddress2;
    private String officeDistrict;
    private String officeState;
    private String officePincode;

    // ✅ Constructor order must match query SELECT
    public SupplyDelayDetailsDto(
            String poType,
            String poNumber,
            Date endDate,
            Date challanDate,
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
        this.endDate = endDate;
        this.challanDate = challanDate;
        this.delayDays = delayDays;
        this.customerName = customerName;
        this.officeAddress1 = officeAddress1;
        this.officeAddress2 = officeAddress2;
        this.officeDistrict = officeDistrict;
        this.officeState = officeState;
        this.officePincode = officePincode;
    }
}
