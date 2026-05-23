package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class BillingPoRequestDTO {

    // ================= IDENTIFIERS =================
    private String voucherNumber;
    private String poNumber;
    private String customerId;

    // ================= HEADER =================
    private Date paymentDate;     // optional
    private Date invoiceDate;
    private String particulars;

    // ================= UI HELPERS (optional)
    // Not stored directly in BillingPo table
    private Double grossTotal;
    private Double balanceAmount;
    private String address;

    // ================= TOTALS =================
    private Double totalTaxableValue;
    private Double totalTaxes;
    private Double totAmtWithTaxes;

    private Double totalIgstValue;
    private Double totalCgstValue;
    private Double totalSgstValue;

    // ================= CHILD ITEMS =================
    private List<BillingPoItemDTO> items;


    // =====================================================
    // CHILD DTO
    // =====================================================
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BillingPoItemDTO {

        private Double rate;
        private Double taxableValue;

        private Double igst;
        private Double cgst;
        private Double sgst;

        private Double totalTax;
        private Double totalTaxAndAmount;

        private String taxType;   // IGST / CGST_SGST
        private String taxMode;   // Inclusive / Exclusive
    }
}
