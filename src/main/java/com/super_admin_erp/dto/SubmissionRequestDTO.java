package com.super_admin_erp.dto;

import java.util.List;

public class SubmissionRequestDTO {
    private String customerId;
    private String customerName;
    private List<ChallanConfirmationDTO> challans;
    
    // Default constructor
    public SubmissionRequestDTO() {}
    
    // Constructor with all fields
    public SubmissionRequestDTO(String customerId, String customerName, List<ChallanConfirmationDTO> challans) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.challans = challans;
    }
    
    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public List<ChallanConfirmationDTO> getChallans() {
        return challans;
    }
    
    public void setChallans(List<ChallanConfirmationDTO> challans) {
        this.challans = challans;
    }
    
    @Override
    public String toString() {
        return "SubmissionRequestDTO{" +
                "customerId='" + customerId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", challans=" + challans +
                '}';
    }
}