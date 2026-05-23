package com.super_admin_erp.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter

public class AllPendingPosDataDto {

	private String poNUmber;
	private Date poDate;
	private String poUploadPath;
	private String customerName;
	private String customerDistrict;
	private String status;
	public AllPendingPosDataDto(String poNUmber, Date poDate, String poUploadPath, String customerName,
			String customerDistrict, String status) {
		super();
		this.poNUmber = poNUmber;
		this.poDate = poDate;
		this.poUploadPath = poUploadPath;
		this.customerName = customerName;
		this.customerDistrict = customerDistrict;
		this.status = status;
	}
	
	
	
}
