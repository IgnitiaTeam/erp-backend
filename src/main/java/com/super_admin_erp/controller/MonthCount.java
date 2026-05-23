package com.super_admin_erp.controller;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class MonthCount {
    private int month; // 1–12
    private long count;

    public MonthCount(int month, long count) {
        this.month = month;
        this.count = count;
    }

    
}