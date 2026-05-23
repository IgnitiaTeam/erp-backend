package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {
	private String status;
    private String message;
    private Object data;
    
    public ApiResponse(boolean success, String message) {
        this.status = success ? "success" : "error";
        this.message = message;
        this.data = null; // Default data to null for this constructor
    }
}
