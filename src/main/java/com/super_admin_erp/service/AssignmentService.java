package com.super_admin_erp.service;

import java.util.List;

public interface AssignmentService {
	void assignDashboardsToUserMenu(Long userMenuId, List<Long> dashboardMenuIds);
}
