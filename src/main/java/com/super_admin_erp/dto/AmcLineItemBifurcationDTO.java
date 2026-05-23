package com.super_admin_erp.dto;

import java.time.LocalDate;

import com.super_admin_erp.model.Oem;
import com.super_admin_erp.model.Vendor;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AmcLineItemBifurcationDTO {

	private String poItemId;
	private int sno;
    private String description;
    private boolean own;
    private String oemId;
    private String VendorId;
    private String itemType;
    private Integer qty;
    private Double unitPrice;
    private double totalPrice;
    private LocalDate startDate;    // maps to entity startDate
    private LocalDate endDate;
    private String taxPer;
    private String taxValue;
    private String grandTotal;
//    private String totAmtWithTax;
}
