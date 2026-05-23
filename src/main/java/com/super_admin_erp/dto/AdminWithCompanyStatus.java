package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class AdminWithCompanyStatus {

	 private Long id;
	    private String adminName;
	    private String companyName;
	    private String  isActive;
	
}
