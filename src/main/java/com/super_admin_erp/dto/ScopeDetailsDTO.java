package com.super_admin_erp.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScopeDetailsDTO {
    private Long id;
    private String poNumber;
    private String pdfFileName;
    private String pdfFilePath;
    private String communicatedVia;
    private String initiatedBy;
    
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate date;
    
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime createdAt;
    
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime updatedAt;
}