package com.super_admin_erp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.model.UserMenuDashboardAssignment;
import com.super_admin_erp.repository.UserMenuDashboardAssignmentRepository;
import com.super_admin_erp.service.AssignmentService;

import lombok.RequiredArgsConstructor;
@Service
@RequiredArgsConstructor
public class AssignmentServiceImpl implements AssignmentService {

	
	 private final UserMenuDashboardAssignmentRepository assignmentRepository;

	    @Override
	    public void assignDashboardsToUserMenu(Long userMenuId, List<Long> dashboardMenuIds) {
	        // Remove old assignments first
	        assignmentRepository.deleteByMenuId(userMenuId);

	        // Save new assignments
	        for (Long dashboardMenuId : dashboardMenuIds) {
	            UserMenuDashboardAssignment assignment = new UserMenuDashboardAssignment();
	            assignment.setMenuId(userMenuId);
	            assignment.setDashboardMenuId(dashboardMenuId);
	            assignmentRepository.save(assignment);
	        }
	    }
}
