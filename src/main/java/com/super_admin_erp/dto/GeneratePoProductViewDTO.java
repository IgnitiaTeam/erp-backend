package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.GenerateProductTerms;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GeneratePoProductViewDTO {
	 
	private Long id;
	private String distributorName;
	    private String gemPoNumber;
	    private String referenceNo;
	    private Double totalAmount;
	    private Double gst;
	    private Double gstAmount;
	    private Double grandTotal;
	    private String note;
	    private String addDateStatus;
	    private String eddDateStatus;
	    private String inspectionStatus;
	    
	  

//	    private List<GeneratePoItem> items;
//	    private List<GeneratePoTerm> terms;
	    private List<GeneratePoItemViewDTO> items;
	    private List<GeneratePoTermViewDTO> terms;
}
