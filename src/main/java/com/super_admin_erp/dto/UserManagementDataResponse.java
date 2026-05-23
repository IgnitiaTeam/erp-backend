package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserManagementDataResponse {

	
	private Long userId;
	private String message;
	private String companyId;
	private String companyName;
	private String dbName;
	private boolean isActive;
	private String password;
	private String phoneNumber;
	private String userEmail;
	private String userName;
	private String userType;
	private String designation;
		
}
