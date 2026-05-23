package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerOfficeMasterDto {


	private String customerOfficeId;

	private String customerId;

    private String officeName;
 
  
    private String officeAddress1;

    private String officeAddress2;

    private String officeState;

    private String officeDistrict;

    private Integer officePincode;

    private String officeEmail;

    private Long officerContact;

    private String officeType;

    private String officeGstin;

}