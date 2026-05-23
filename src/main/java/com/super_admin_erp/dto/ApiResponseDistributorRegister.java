package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
//@AllArgsConstructor
public class ApiResponseDistributorRegister {
	private boolean success;
    private String message;

    public ApiResponseDistributorRegister(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
