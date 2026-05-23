package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class POAmcDto {
	
	private int sno;
  	private String serialNo;
	private String description;
	private  String quantity;
	private String costPerEquipment;

}
