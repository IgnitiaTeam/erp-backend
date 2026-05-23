package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdminDto {

	 private Long id;

	    private String companyName;
	    private String companyId;
	    private String adminName;
	    private String adminEmail;
	    private String phoneNumber;
	    private String password;
}
