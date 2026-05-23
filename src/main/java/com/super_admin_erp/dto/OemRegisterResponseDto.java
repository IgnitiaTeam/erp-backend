package com.super_admin_erp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OemRegisterResponseDto {
	public String id;
    public String name;
    public String address1;
    public String address2;
    public String address3;
    public String phone;
    public String state;
    public String district;
    public String pincode;
    public String email;
    public String pan;
    public String gstin;
    public List<OemContactDTO> contacts;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class OemContactDTO {
        public String name;
        public String designation;
        public String email;
        
        public String number;
    }
}
