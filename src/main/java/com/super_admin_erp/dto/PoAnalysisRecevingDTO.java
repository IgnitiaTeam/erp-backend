package com.super_admin_erp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PoAnalysisRecevingDTO {

	 private String poType;
	 private String poNumber;
	 private String allowChanges;
	 private String poMoveTo;
	 private List<ProductLineItemBifurcationDTO> products;
	 private List<AmcLineItemBifurcationDTO> services;
	 private List<JobWorkAnalysisDTO> jobWorks; 
}
