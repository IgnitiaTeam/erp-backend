package com.super_admin_erp.dto;

import java.sql.Date;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PartialInspectionItemDTOMIS {
	private String referenceNo;
    private String partNo;
    private String description;
    private Date inspectionDate;
    private Integer qty;

    

    
}

