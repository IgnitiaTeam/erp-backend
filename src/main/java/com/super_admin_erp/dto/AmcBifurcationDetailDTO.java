package com.super_admin_erp.dto;

import java.time.LocalDate;

import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.model.Oem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AmcBifurcationDetailDTO {

    private String itemId;          // ✅ analysis_amc item id (ASxxx)
    private String poItemId;        // ✅ PoItemAmc id
    private Boolean isNew;          // ✅ true => force new row

    private int sno;
    private String description;
    private boolean own;

    private String oemId;
    private Oem oem;

    private String distributorId;
    private Vendor distributor;

    private String itemType;

    private int qty;
    private double unitPrice;
    private double totalPrice;

    private String taxPer;
    private String taxValue;
    private String grandTotal;

    private LocalDate startDate;
    private LocalDate endDate;
}

