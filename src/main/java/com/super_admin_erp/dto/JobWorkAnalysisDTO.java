package com.super_admin_erp.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class JobWorkAnalysisDTO {

    private String jobWorkId;     // ✅ AJ1, AJ2... (for update)
    private String poJobWorkId;   // ✅ PJ1, PJ2... (safety net)
    private Boolean isNew;        // ✅ true => insert new

    private int sno;
    private String description;
    private LocalDate startDate;
    private LocalDate endDate;
    private double estimatedCost;
}
