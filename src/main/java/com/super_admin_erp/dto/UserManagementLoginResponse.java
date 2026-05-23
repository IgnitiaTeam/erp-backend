package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserManagementLoginResponse {
	private String message;
    private String userType;
    private String dbName;
    private String userName;
    private String userEmail;
    private String companyId;
    private String companyName;
    private boolean firstLogin;
    
    
}
