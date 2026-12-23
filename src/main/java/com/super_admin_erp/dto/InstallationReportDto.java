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
public class InstallationReportDto {

    private String poNumber;

    private String serialNumber;

    private String customerId;

    private String customerName;

    private String addressLine1;

    private String addressLine2;

    private String district;

    private String state;

    private Integer pinCode;

    private String customerOfficeId;

    private String engineerName;

    private LocalDate installationDate;
}