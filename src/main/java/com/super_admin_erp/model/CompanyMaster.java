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
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "company_master")
public class CompanyMaster {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "company_name", length = 100)
	private String companyName;

	@Column(name = "registerd_office_add1", columnDefinition = "text")
	private String registeredOfficeAdd1;

	@Column(name = "registerd_office_add2", columnDefinition = "text")
	private String registeredOfficeAdd2;

	@Column(name = "registerd_office_country_code", length = 5)
	private String registeredOfficeCountryCode;

	@Column(name = "registerd_office_country_name", length = 50)
	private String registeredOfficeCountryName;

	@Column(name = "registerd_office_state", length = 50)
	private String registeredOfficeState;

	@Column(name = "registerd_office_district", length = 50)
	private String registeredOfficeDistrict;

	@Column(name = "registerd_office_pincode", length = 8)
	private String registeredOfficePincode;

	@Column(name = "registerd_office_phone", length = 10)
	private String registeredOfficePhone;

//	=====================================================================================================
	@Column(name = "corporate_office_add1", columnDefinition = "text")
	private String corporateOfficeAdd1;
	
	@Column(name = "corporate_office_add2", columnDefinition = "text")
	private String corporateOfficeAdd2;
	
	@Column(name = "corporate_office_country_code", length = 5)
	private String corporateOfficeCountryCode;
	
	@Column(name = "corporate_office_country_name", length = 50)
	private String corporateOfficeCountryName;
	
	@Column(name = "corporate_office_state", length = 50)
	private String corporateOfficeState;
	
	@Column(name = "corporate_office_district", length = 50)
	private String corporateOfficeDistrict;
	
	@Column(name = "corporate_office_pincode", length = 8)
	private String corporateOfficePincode;
	
	@Column(name = "corporate_office_phone", length = 10)
	private String corporateOfficePhone;

	@Column(name = "email", length = 50)
	private String email;
	
	@Column(name = "gstin", length = 16)
	private String gstin;
	
	@Column(name = "pan_number", length = 10)
	private String panNumber;

	@Column(nullable = true)
	private String gemId;

	@Column(name = "e_tender_id",nullable = true)
	private String eTenderId;

	// @Lob
	@Column(name = "logo", columnDefinition = "BYTEA")
	private byte[] logo; // storing the image as byte array

	@Column(name = "is_active" ,nullable = true)
	private boolean isActive;

	@Column(name = "db_name",length = 10)
	private String dbName; // This column stores the dynamic DB name for each company

}
