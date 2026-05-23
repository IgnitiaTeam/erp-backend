package com.super_admin_erp.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AfterGeneratePoItemViewDTO {
	private Long itemId;
	 private String partNo;
	    private String description;
	    private int qty;
	    private double unitPrice;
	    private double totalPrice;
	    
	    private Date addDate;
	    private Date eddDate;
	    private Date inspectionDate;
	    private Integer eddQty;
	    private Integer addQty;
	  
	   
}
