package com.super_admin_erp.dto;

import java.util.List;

import com.super_admin_erp.model.CompanyMaster;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDetailsWithUserCountDto {

	 private Long companyId;
	    private String companyName;
	    private String email;
	    private int totalAdmins;
	    private int totalUsers;
	    private String logoBase64;
	    private boolean active;
}
