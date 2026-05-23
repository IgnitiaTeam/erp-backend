package com.super_admin_erp.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PoEddMaxEddDateDto {

	  private String poNumber;
	    private LocalDate maxEddDate;
}
