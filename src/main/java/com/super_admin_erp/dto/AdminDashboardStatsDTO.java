package com.super_admin_erp.dto;

import java.util.List;

public class AdminDashboardStatsDTO {

	private long totalUsers;
    private long totalUserMenus;
    private List<UserMenuAssignmentDTO> assignments;

    // Getters & setters
    public long getTotalUsers() { return totalUsers; }
    public void setTotalUsers(long totalUsers) { this.totalUsers = totalUsers; }

    public long getTotalUserMenus() { return totalUserMenus; }
    public void setTotalUserMenus(long totalUserMenus) { this.totalUserMenus = totalUserMenus; }

    public List<UserMenuAssignmentDTO> getAssignments() { return assignments; }
    public void setAssignments(List<UserMenuAssignmentDTO> assignments) { this.assignments = assignments; }
}
