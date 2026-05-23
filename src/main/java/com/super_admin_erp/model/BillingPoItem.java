package com.super_admin_erp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "billing_po_item")
public class BillingPoItem {

    @Id
    @Column(name = "item_id",length = 10)
    private String itemId;
    
    @Column(name = "tax_per")
    private Double taxPer; // 0, 5, 12, 18, 28
    
    @Column(name = "taxable_value")
    private Double taxableValue;
    @Column(name = "igst")
    private Double igst;
    @Column(name = "cgst")
    private Double cgst;
    @Column(name = "sgst")
    private Double sgst;
    @Column(name = "total_tax")
    private Double totalTax;
    
    @Column(name = "total_amt_with_tax")
    private Double totalAmtWithTax;
    
    
    @Column(name = "tax_type",length = 10)
    private String taxType;  // "IGST" or "CGST_SGST"
    @Column(name = "tax_mode",length = 15)
    private String taxMode;  // "INCLUSIVE" or "EXCLUSIVE"

    @ManyToOne
    @JoinColumn(name = "voucher_no")
    @JsonBackReference
    private BillingPo billingPo;

  
}
