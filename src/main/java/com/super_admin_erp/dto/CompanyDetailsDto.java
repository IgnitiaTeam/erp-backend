package com.super_admin_erp.dto;

import java.util.List;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDetailsDto {

	private String companyName;
	private String registeredOfficeAdd1;
	private String registeredOfficeAdd2;
	private String registeredOfficeCountryCode;
	private String registeredOfficeCountryName;
	private String registeredOfficeState;
	private String registeredOfficeDistrict;
	private String registeredOfficePincode;
	private String registeredOfficePhone;
	
	
	
	
	
	private String corporateOfficeAdd1;
	private String corporateOfficeAdd2;
	private String corporateOfficeCountryCode;
	private String corporateOfficeCountryName;
	private String corporateOfficeState;
	private String corporateOfficeDistrict;
	private String corporateOfficePincode;
	private String corporateOfficePhone;
	
	private String email;
	private String gstin;
	private String panNumber;
	
	private String gemId;
	
	private String eTenderId;
	

//	@Column(name = "logo", columnDefinition = "BYTEA")
	private byte[] logo; 
	
	private boolean isActive;
	
//	@Column(name = "db_name")
    private String dbName;   
    
    
}
