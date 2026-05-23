package com.super_admin_erp.dto;

import java.io.Serializable;
import java.sql.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class BillingPaymentPendingDetailsDto implements Serializable {

    private String poType;
    private String poNumber;
    private Date poDate;

    private String customerName;

    private String officeAddress1;
    private String officeAddress2;
    private String officeDistrict;
    private String officeState;
    private String officePincode;

    // ✅ Must match exactly 9 columns selected in query
    public BillingPaymentPendingDetailsDto(
            String poType,
            String poNumber,
            Date poDate,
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
        this.customerName = customerName;
        this.officeAddress1 = officeAddress1;
        this.officeAddress2 = officeAddress2;
        this.officeDistrict = officeDistrict;
        this.officeState = officeState;
        this.officePincode = officePincode;
    }
}
