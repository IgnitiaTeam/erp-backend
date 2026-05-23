package com.super_admin_erp.dto;

import java.util.List;

import lombok.Data;

@Data
public class AssignRoleRequest {
	private Long userId;
    private List<Long> roleIds;
}
