package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PoJobWorkDto {

    private String poJobWorkId;   // ✅ NEW (required for delete)

    private int sno;
    private String description;
    private LocalDate tentativeDate;
    
    // ✅ ADD THIS
    private Double unitPrice;
}
