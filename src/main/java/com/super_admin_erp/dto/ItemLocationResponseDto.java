package com.super_admin_erp.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemLocationResponseDto {

    // ----------- Identification Fields -----------
    private String poNumber;
    private String stockId;
    private String serialno;   // single serial per row

    // ----------- Description From Stock Table -----------
    private String description;

    // ----------- Address From CustomerOfficeMaster -----------
    private String address1;
    private String address2;
    private String state;
    private String district;
    private String pincode;

    // ----------- Customer & Office Identifiers -----------
    private String customerId;
    private String customerOfficeId;

    // ----------- Frontend Flag Fields (required for your UI state logic) -----------
    private Boolean otherAddress;           // always false in fetched items (unless saved)
    private String customerOrOfficeAddress; // typically "Office"
}
