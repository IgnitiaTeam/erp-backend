package com.super_admin_erp.dto;

import java.time.LocalDate;

public class UnChallanedPoDTO {
    private String poNumber;
    private LocalDate poDate;
    private LocalDate endDate;
    private String customerName;
    private String customerDistrict;
    private long pendingSince;
    private String viewPdf;

    public UnChallanedPoDTO() {}

    public UnChallanedPoDTO(String poNumber, LocalDate poDate, LocalDate endDate,
                         String customerName, String customerDistrict,
                         long pendingSince, String viewPdf) {
        this.poNumber = poNumber;
        this.poDate = poDate;
        this.endDate = endDate;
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