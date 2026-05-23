package com.super_admin_erp.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChangePasswordRequest {

	  private String userEmail;
	    private String currentPassword;
	    private String newPassword;
}
