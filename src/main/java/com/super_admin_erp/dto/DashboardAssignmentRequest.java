package com.super_admin_erp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DashboardAssignmentRequest {
    private Long menuId;
    private List<Long> dashboardMenuId;
}
