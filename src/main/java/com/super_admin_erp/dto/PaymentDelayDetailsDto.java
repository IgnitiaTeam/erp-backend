package com.super_admin_erp.dto;

import java.io.Serializable;
import java.sql.Date;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class PaymentDelayDetailsDto implements Serializable {

    // PO Info
    private String poType;
    private String poNumber;

    // ✅ Payment Dates
    private Date invoiceDate;     // billing_po.invoice_date
    private Date receivingDate;   // accounts.receiving_date
    private Integer delayDays;    // receivingDate - invoiceDate

    // Customer Info
    private String customerName;

    // Office Address
    private String officeAddress1;
    private String officeAddress2;
    private String officeDistrict;
    private String officeState;
    private String officePincode;   // ✅ STRING

    // ✅ Constructor for native query mapping (must match SELECT order exactly)
    public PaymentDelayDetailsDto(
            String poType,
            String poNumber,
            Date invoiceDate,
            Date receivingDate,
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
        this.invoiceDate = invoiceDate;
        this.receivingDate = receivingDate;
        this.delayDays = delayDays;
        this.customerName = customerName;
        this.officeAddress1 = officeAddress1;
        this.officeAddress2 = officeAddress2;
        this.officeDistrict = officeDistrict;
        this.officeState = officeState;
        this.officePincode = officePincode;
    }
}
