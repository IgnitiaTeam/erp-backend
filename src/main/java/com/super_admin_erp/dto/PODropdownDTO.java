package com.super_admin_erp.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PODropdownDTO {
    private String poNumber;
    
    @JsonFormat(pattern = "dd/MM/yy")
    private LocalDate poDate;
    
    private String customerName;
}