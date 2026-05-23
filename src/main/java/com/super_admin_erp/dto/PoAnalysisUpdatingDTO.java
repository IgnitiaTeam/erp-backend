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
public class PoAnalysisUpdatingDTO {

	 private String poType;
	 private String poNumber;
	 private String analysisId;
	 private String allowChanges;
	 private List<ProductLineItemBifurcationDTO> products;
//	 private List<AmcLineItemBifurcationDTO> services;
	 private List<AmcBifurcationDetailDTO> services;
	 
	 private List<JobWorkAnalysisDTO> jobWorks;

}
