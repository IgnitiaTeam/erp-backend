package com.super_admin_erp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name = "billing_cash_line_item")
public class BillingCashLineItem {

    @Id
    @Column(name = "line_item_id", length = 15)
    private String lineItemId;   // e.g. LI1, LI2...

    @Column(name = "description", columnDefinition = "text", nullable = false)
    private String description;

    @Column(name = "quantity")
    private Double quantity;     // use Integer if you want only whole numbers

    @ManyToOne
    @JoinColumn(name = "voucher_no", referencedColumnName = "voucher_no")
    @JsonBackReference
    private BillingCash billingCash;
}