package com.super_admin_erp.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.AdminDashboardStatsDTO;
import com.super_admin_erp.dto.UserMenuAssignmentDTO;
import com.super_admin_erp.model.User;
import com.super_admin_erp.model.UserMenu;
import com.super_admin_erp.model.UserMenuAssignment;
import com.super_admin_erp.repository.UserMenuAssignmentRepository;
import com.super_admin_erp.repository.UserMenuRepository;
import com.super_admin_erp.repository.UserRepository;
import java.util.*;
import java.util.stream.Collectors;
@Service
public class AdminDashboardService {

	@Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMenuRepository userMenuRepository;

    @Autowired
    private UserMenuAssignmentRepository userMenuAssignmentRepository;

    public  AdminDashboardStatsDTO getDashboardStats() {
        AdminDashboardStatsDTO stats = new AdminDashboardStatsDTO();
        stats.setTotalUsers(userRepository.count());
        stats.setTotalUserMenus(userMenuRepository.count());

        List<UserMenuAssignment> allAssignments = userMenuAssignmentRepository.findAll();
        Map<Object, List<Object>> userMenuMap = allAssignments.stream()
                .collect(Collectors.groupingBy(
                        a -> a.getUserId(),
                        Collectors.mapping(a -> a.getMenuId(), Collectors.toList())
                ));

        List<User> users = userRepository.findAll();
        List<UserMenu> menus = userMenuRepository.findAll();

        Map<Long, String> menuMap = menus.stream()
                .collect(Collectors.toMap(UserMenu::getId, UserMenu::getMenuName));

        List<UserMenuAssignmentDTO> assignments = new ArrayList<>();

        for (User user : users) {
            List<String> assignedMenuNames = Optional.ofNullable(userMenuMap.get(user.getId()))
                    .orElse(Collections.emptyList())
                    .stream()
                    .map(menuMap::get)
                    .collect(Collectors.toList());

            if (!assignedMenuNames.isEmpty()) {
                UserMenuAssignmentDTO dto = new UserMenuAssignmentDTO();
                dto.setUserName(user.getUserName());
                dto.setMenuNames(assignedMenuNames);
                assignments.add(dto);
            }
        }

        stats.setAssignments(assignments);
        return stats;
    }
}
