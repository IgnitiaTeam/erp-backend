package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class EngineerTaskResponse {

    private String poNumber;
    private String customerId;
    private String customerName;

    private String customerOfficeId;
    private String addressLine1;
    private String addressLine2;
    private String district;
    private String state;
    private String pinCode;

    private long totalItems;
    private String assignDate; // ISO String
}
