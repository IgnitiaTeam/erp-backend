package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemDetailDto {

	private String poItemId;
	private String serialNo;
	private String description;
    private String quantity;
    private String unit;
    private String unitPrice;
    private String totalPrice;
    
}
