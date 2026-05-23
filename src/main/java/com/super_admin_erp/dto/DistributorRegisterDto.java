package com.super_admin_erp.dto;



import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DistributorRegisterDto {
    private String name;
    private String address1;
    private String address2;
    private String address3;
    
    private String phone;
    private String state;
    private String district;
    private String pincode;
    private String email;
    private String pan;
    private String gstin;

    private List<ContactDto> contacts;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ContactDto {
        private String name;
        private String designation;
        private String email;
        
        private String number;
    }
}
