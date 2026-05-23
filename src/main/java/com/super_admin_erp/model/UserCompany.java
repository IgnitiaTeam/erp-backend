package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="user_company")
public class UserCompany {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="company_name",columnDefinition = "text")
	private String companyName;
	
//	@Lob
	@Column(name = "logo", columnDefinition = "BYTEA")
	private byte[] logo; //storing the image as byte array
	
	
	@Column(name="registered_office_add1",columnDefinition = "text")
	private String registeredOfficeAdd1;
	
	@Column(name="registered_office_add2",columnDefinition = "text")
	private String registeredOfficeAdd2;
	
	@Column(name="registered_office_country_code",length = 3)
	private String registeredOfficeCountryCode;
	
	@Column(name="registered_office_country_name",length = 10)
	private String registeredOfficeCountryName;
	
	@Column(name="registered_office_state",length = 60)
	private String registeredOfficeState;
	
	@Column(name="registered_office_district",length = 60)
	private String registeredOfficeDistrict;
	
	@Column(name="registered_office_pincode",length = 8)
	private String registeredOfficePincode;
	
	@Column(name="registered_office_phone",length = 10)
	private String registeredOfficePhone;

	
	@Column(name="corporate_office_add1",columnDefinition = "text")
	private String corporateOfficeAdd1;
	
	@Column(name="corporate_office_add2",columnDefinition = "text")
	private String corporateOfficeAdd2;
	
	@Column(name="corporate_office_country_code",length = 3)
	private String corporateOfficeCountryCode;
	
	@Column(name="corporate_office_country_name",length = 10)
	private String corporateOfficeCountryName;
	
	@Column(name="corporate_office_state",length = 60)
	private String corporateOfficeState;
	
	@Column(name="corporate_office_district",length = 60)
	private String corporateOfficeDistrict;
	
	@Column(name="corporate_office_pincode",length = 8)
	private String corporateOfficePincode;
	
	@Column(name="corporate_office_phone",length = 10)
	private String corporateOfficePhone;
	
	
	@Column(name="email",length = 60)
	private String email;
	
	@Column(name="gstin",length = 16)
	private String gstin;
	
	@Column(name="pan_number",length = 10)
	private String panNumber;
	
	@Column(name = "gem_id",columnDefinition = "text")
	private String gemId;
	
	@Column(name = "e_tender_id",nullable = true,columnDefinition = "text")
	private String eTenderId;
	
	
	@Column(nullable = true)
	private boolean isActive=true;
	
	@Column(name = "db_name",length = 10)
    private String dbName; 
	
}
