package com.super_admin_erp.dto;

import java.util.List;

import com.super_admin_erp.model.UserMenu;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponseUserDashboard {
	
	 private Long userId;
	    private String userName;
	    private String designation;
	    private String phoneNumber;
	    private List<UserMenu> menus;

}
