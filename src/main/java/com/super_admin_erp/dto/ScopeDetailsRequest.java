package com.super_admin_erp.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScopeDetailsRequest {
    
    @NotBlank(message = "PO Number is required")
    private String poNumber;
    
    @NotNull(message = "Date is required")
    private LocalDate date;
    
    @NotBlank(message = "Initiated By is required")
    private String initiatedBy;
    
    @NotBlank(message = "Communicated Via is required")
    private String communicatedVia;
    
    private String pdfFileName;
    private String pdfFilePath;
}