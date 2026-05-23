package com.super_admin_erp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AmcBifurcationDTO {
	  private String poNumber;
	    private List<AmcBifurcationDetailDTO> details;
}
