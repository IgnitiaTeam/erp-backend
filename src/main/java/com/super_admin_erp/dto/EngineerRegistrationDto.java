package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EngineerRegistrationDto {
    private String name;
    private String email;
    private String password;
    private String confirmPassword;
    private String qualification;
    private String specialization;
    private String designation;
    private String mobile;
    private String location;
    // Add other fields relevant to both models
    private String companyName;
    private String companyId;
    private String dbName;
    private String phoneNumber;
}