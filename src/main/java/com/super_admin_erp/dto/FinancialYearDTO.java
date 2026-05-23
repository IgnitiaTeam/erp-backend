package com.super_admin_erp.dto;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FinancialYearDTO {
    private Long id;
    private String displayName;
    private LocalDate startDate;   // you can parse to LocalDate later
    private LocalDate endDate;
    private Boolean selectedYear;
}
