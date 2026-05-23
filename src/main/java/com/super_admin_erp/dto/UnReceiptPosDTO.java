package com.super_admin_erp.dto;

import java.time.LocalDate;

public class UnReceiptPosDTO {
    private String poNumber;
    private LocalDate poDate;
    private LocalDate endDate;
    private LocalDate maxEddDate;
    private String customerName;
    private String customerDistrict;
    private long pendingSince;
    private String viewPdf;

    public UnReceiptPosDTO() {}

    public UnReceiptPosDTO(String poNumber, LocalDate poDate, LocalDate endDate,
                         LocalDate maxEddDate, String customerName, String customerDistrict,
                         long pendingSince, String viewPdf) {
        this.poNumber = poNumber;
        this.poDate = poDate;
        this.endDate = endDate;
        this.maxEddDate = maxEddDate;
        this.customerName = customerName;
        this.customerDistrict = customerDistrict;
        this.pendingSince = pendingSince;
        this.viewPdf = viewPdf;
    }

    // Getters and Setters
    public String getPoNumber() {
        return poNumber;
    }

    public void setPoNumber(String poNumber) {
        this.poNumber = poNumber;
    }

    public LocalDate getPoDate() {
        return poDate;
    }

    public void setPoDate(LocalDate poDate) {
        this.poDate = poDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public LocalDate getMaxEddDate() {
        return maxEddDate;
    }

    public void setMaxEddDate(LocalDate maxEddDate) {
        this.maxEddDate = maxEddDate;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerDistrict() {
        return customerDistrict;
    }

    public void setCustomerDistrict(String customerDistrict) {
        this.customerDistrict = customerDistrict;
    }

    public long getPendingSince() {
        return pendingSince;
    }

    public void setPendingSince(long pendingSince) {
        this.pendingSince = pendingSince;
    }

    public String getViewPdf() {
        return viewPdf;
    }

    public void setViewPdf(String viewPdf) {
        this.viewPdf = viewPdf;
    }
}