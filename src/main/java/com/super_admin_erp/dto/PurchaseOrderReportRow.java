package com.super_admin_erp.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderReportRow {
    private String poNumber;
    private LocalDate poDate;
    private String customerName;
    private String customerDepartment;
    private String customerType;
    private String poType;
    private String rfpUploadPath;
    private String bidUploadPath;
    private String poUploadPath;

}