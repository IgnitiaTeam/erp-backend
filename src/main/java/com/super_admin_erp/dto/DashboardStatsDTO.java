package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardStatsDTO {

	private long totalCompanies;
    private long totalAdmins;
    private long activeCompanies;
    private long inactiveCompanies;
	
}
