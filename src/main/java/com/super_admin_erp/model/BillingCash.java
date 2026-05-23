package com.super_admin_erp.model;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name = "billing_cash")
public class BillingCash {

    @Id
    @Column(name = "voucher_no", length = 100)
    private String voucherNo;

    @ManyToOne
    @JoinColumn(name = "customer_id", referencedColumnName = "customer_id")
    private CustomerMaster customerId;

    // NEW for cash-sale: store which office address was used
    @ManyToOne
    @JoinColumn(name = "customer_office_id", referencedColumnName = "customer_office_id")
    private CustomerOfficeMaster customerOfficeId;

    @Column(name = "particulars", length = 100)
    private String particulars;

    @Column(name = "invoice_date")
    private Date invoiceDate;

    @Column(name = "total_taxable_amt")
    private Double totalTaxableAmt;

    @Column(name = "total_tax")
    private Double totalTax;

    @Column(name = "total_amt_with_tax")
    private Double totalAmtWithTax;

    @Column(name = "total_igst")
    private Double totalIgst;

    @Column(name = "total_cgst")
    private Double totalCgst;

    @Column(name = "total_sgst")
    private Double totalSgst;

    @Column(name = "bill_path", columnDefinition = "text")
    private String billPath;
    
    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "billingCash", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<BillingCashItem> items = new ArrayList<>();
    
    @OneToMany(mappedBy = "billingCash", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<BillingCashLineItem> lineItems = new ArrayList<>();
}