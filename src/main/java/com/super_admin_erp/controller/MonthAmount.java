package com.super_admin_erp.controller;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MonthAmount {
    private int month;
    private BigDecimal totalAmount;
    public MonthAmount(int month, BigDecimal totalAmount) {
        this.month = month;
        this.totalAmount = totalAmount;
    }
   
}