package com.super_admin_erp.dto;

import java.util.List;

import com.super_admin_erp.model.UserMenu;

//import com.super_admin_erp.model.UserMenu;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class LoginResponse {
	private Long userId;
    private String username;
    private List<UserMenu> assignedMenus;
}
