package com.super_admin_erp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneratePoItemViewDTO {

	 private String partNo;
	    private String description;
	    private int qty;
	    private double unitPrice;
	    private double totalPrice;
}
