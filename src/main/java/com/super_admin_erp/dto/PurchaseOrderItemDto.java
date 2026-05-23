package com.super_admin_erp.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class PurchaseOrderItemDto {
	 int sno;
	    String description;
	    String hsnCode;
	    int quantity; 
	    String uom;
	    double rate;
	    double total;
	    String taxBifurcation;
}
