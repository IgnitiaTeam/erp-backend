package com.super_admin_erp.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ScopeMainDTO {
    private Long id;
    private String poNumber;
    private String poType;
    
    @JsonFormat(pattern = "dd/MM/yy")
    private LocalDate poDate;
    
    private String customerId;
    private String customerName;
    
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime createdAt;
    
    @JsonFormat(pattern = "dd/MM/yyyy HH:mm:ss")
    private LocalDateTime updatedAt;
    
    private List<ScopeDetailsDTO> scopeDetails = new ArrayList<>();
    private Integer totalEntries = 0;
}