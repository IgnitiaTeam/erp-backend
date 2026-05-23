package com.super_admin_erp.dto;

import java.util.List;

public class SubmissionResponseDTO {
    private String message;
    private boolean success;
    private int savedCount;
    private List<String> errors;
    
    // Default constructor
    public SubmissionResponseDTO() {}
    
    // Constructor with main fields
    public SubmissionResponseDTO(String message, boolean success, int savedCount) {
        this.message = message;
        this.success = success;
        this.savedCount = savedCount;
    }
    
    // Constructor with all fields
    public SubmissionResponseDTO(String message, boolean success, int savedCount, List<String> errors) {
        this.message = message;
        this.success = success;
        this.savedCount = savedCount;
        this.errors = errors;
    }
    
    // Getters and Setters
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
    
    public boolean isSuccess() {
        return success;
    }
    
    public void setSuccess(boolean success) {
        this.success = success;
    }
    
    public int getSavedCount() {
        return savedCount;
    }
    
    public void setSavedCount(int savedCount) {
        this.savedCount = savedCount;
    }
    
    public List<String> getErrors() {
        return errors;
    }
    
    public void setErrors(List<String> errors) {
        this.errors = errors;
    }
    
    @Override
    public String toString() {
        return "SubmissionResponseDTO{" +
                "message='" + message + '\'' +
                ", success=" + success +
                ", savedCount=" + savedCount +
                ", errors=" + errors +
                '}';
    }
}