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
public class AlertDto {

    private String type;

    private String poNumber;

    private String stockId;

    private String serialNumber;

    private String description;

    private LocalDate expiryDate;

    private Long daysRemaining;
}