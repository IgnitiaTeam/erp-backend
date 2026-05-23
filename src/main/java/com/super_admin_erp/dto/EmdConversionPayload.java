package com.super_admin_erp.dto;

import java.time.LocalDate;

public class EmdConversionPayload {

    // The transaction ID of the original EMD record being converted.
    private String originalTransactionId; 

    // New Purchase Order (PO) Number for the resulting Security Deposit.
    private String newPoNumber;

    // New Instrument Number (Security Key/ID) for the resulting Security Deposit.
    private String newInstrumentNo;

    // The date the conversion/release is effective.
    private LocalDate conversionDate;

    // Remark detailing the reason or specifics of the conversion.
    private String remark;

    // --- Constructors ---

    public EmdConversionPayload() {
    }

    public EmdConversionPayload(String originalTransactionId, String newPoNumber, String newInstrumentNo, LocalDate conversionDate, String remark) {
        this.originalTransactionId = originalTransactionId;
        this.newPoNumber = newPoNumber;
        this.newInstrumentNo = newInstrumentNo;
        this.conversionDate = conversionDate;
        this.remark = remark;
    }

    // --- Getters and Setters ---

    public String getOriginalTransactionId() {
        return originalTransactionId;
    }

    public void setOriginalTransactionId(String originalTransactionId) {
        this.originalTransactionId = originalTransactionId;
    }

    public String getNewPoNumber() {
        return newPoNumber;
    }

    public void setNewPoNumber(String newPoNumber) {
        this.newPoNumber = newPoNumber;
    }

    public String getNewInstrumentNo() {
        return newInstrumentNo;
    }

    public void setNewInstrumentNo(String newInstrumentNo) {
        this.newInstrumentNo = newInstrumentNo;
    }

    public LocalDate getConversionDate() {
        return conversionDate;
    }

    public void setConversionDate(LocalDate conversionDate) {
        this.conversionDate = conversionDate;
    }

    public String getRemark() {
        return remark;
    }

    public void setRemark(String remark) {
        this.remark = remark;
    }
}