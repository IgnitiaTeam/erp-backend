package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
//@AllArgsConstructor
public class ApiResponseOemRegister {
	private boolean success;
    private String message;

    public ApiResponseOemRegister(boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
