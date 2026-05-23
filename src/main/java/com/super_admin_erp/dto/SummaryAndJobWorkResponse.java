package com.super_admin_erp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SummaryAndJobWorkResponse {
    private List<ItemStatusSummary> itemSummary;
    private List<JobWorkSummaryDto> jobWork;
}
