package com.super_admin_erp.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DeliveryChallanInfoDTO {

	
	 private String description;
	 private String serialno;
	 private String district;
	 private String itemIdGpo;
	 
	 private String address1;
	 private String address2;
	 private String state;
	 private String pincode;
	 private String otherAddress;
	 private String customerOrOfficeAddress;
	 private String customerOfficeId;
	 private String customerId;
	 private String stockId;
      
}
