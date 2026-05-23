package com.super_admin_erp.dto;

public class ApiResponseAdmin {
	 private boolean success;
	    private String message;

	    public ApiResponseAdmin() {}

	    public ApiResponseAdmin(boolean success, String message) {
	        this.success = success;
	        this.message = message;
	    }

	    // getters and setters
	    public boolean isSuccess() {
	        return success;
	    }
	    public void setSuccess(boolean success) {
	        this.success = success;
	    }
	    public String getMessage() {
	        return message;
	    }
	    public void setMessage(String message) {
	        this.message = message;
	    }
}
