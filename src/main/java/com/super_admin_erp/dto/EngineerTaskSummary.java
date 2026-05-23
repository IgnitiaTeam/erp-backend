package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EngineerTaskSummary {

    private String poNumber;
    private String officeAddressId;
    private String customerId;
    private LocalDate assignDate;
    private boolean isAllocated;
}
