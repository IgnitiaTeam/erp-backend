package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BillingCashRequestDTO {

    // ================= HEADER =================
    private String voucherNumber;   // invoice no
    private Date invoiceDate;
    private String particulars;

    // ================= RELATIONS (IDs from frontend) =================
    private String customerId;          // e.g. "C3"
    private String customerOfficeId;    // e.g. "CO1"

    // ================= TOTALS =================
    private Double totalTaxableValue;
    private Double totalIgstValue;
    private Double totalCgstValue;
    private Double totalSgstValue;
    private Double totalTaxes;
    private Double totAmtWithTaxes;

    // ================= LINE ITEMS (Description + Quantity) =================
    private List<BillingCashLineItemDTO> lineItems;

    // ================= TAX ITEMS (existing) =================
    private List<BillingCashItemDTO> items;

    // ---------- Line Items ----------
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BillingCashLineItemDTO {
        private String description;
        private Double quantity; // use Integer if you want only whole numbers
    }

    // ---------- Tax Items ----------
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BillingCashItemDTO {
        private Double rate;                // tax %
        private Double taxableValue;

        private Double igst;
        private Double cgst;
        private Double sgst;

        private Double totalTax;
        private Double totalTaxAndAmount;

        private String taxType;             // "IGST" or "CGST_SGST"
        private String taxMode;             // "INCLUSIVE" or "EXCLUSIVE"
    }
}