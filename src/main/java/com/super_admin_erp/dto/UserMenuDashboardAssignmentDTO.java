package com.super_admin_erp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserMenuDashboardAssignmentDTO {
    private Long userId;
    private Long menuId;
    private String menuName;
    private List<Long> dashboardMenuIds;

    // Constructor without menuName (for request)
    public UserMenuDashboardAssignmentDTO(Long userId, Long menuId, List<Long> dashboardMenuIds) {
        this.userId = userId;
        this.menuId = menuId;
        this.dashboardMenuIds = dashboardMenuIds;
    }
}