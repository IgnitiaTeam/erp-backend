package com.super_admin_erp.dto;

import java.util.List;

import com.super_admin_erp.model.GeneratePoProduct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PartialInspectionSummaryDTOMIS {
	
	  private String poNumber;
	    private String organisationName;
	    private int numberOfItems;
	    private int quantityOrdered;
	    private double orderValue;
	}