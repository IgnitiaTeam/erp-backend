package com.super_admin_erp.dto;

import java.time.LocalDate;
import java.util.List;

import com.super_admin_erp.model.FinancialYear;

import lombok.Getter;
import lombok.Setter;

@Getter

@Setter
//public class DeliveryChallanDTO {
//    
//	private String challanNo;
//    private LocalDate challanDate;
//    private String vendorId;
//    private String poNumber;
////    private String issuedPo;
//    private String deliveryType;
//    private String shipTo;
//    private String courierName;
//    private String courierPodNo;
//    private String vehicleNo;
//    private String customerName;
//    
//    
//    private Integer totalQty;
//    private Double totalAmount;
//    private Double totalMeter;
//    private Integer totalBox;
//    private String  selectedYearId;
//    private FinancialYear financialYear;
//    
//    private Double enteredAmount;
//    
//    private String address1;
//    private String address2;
////    private String address3;
//    
//    private String state;
//    private String district;
//    private String pincode;
//    private String printBox; private String customerOfficeId;
//    
//    private List<DeliveryChallanItemDTO> items;
//}





public class DeliveryChallanDTO {

    private String challanNo;
    private LocalDate challanDate;
    private String vendorId;
    private String poNumber;
    private String deliveryType;
    private String shipTo;
    private String courierName;
    private String courierPodNo;
    private String vehicleNo;
    private String customerName;

    private Integer totalQty;
    private Double totalAmount;
    private Double totalMeter;
    private Integer totalBox;

    private String selectedYearId;
    private FinancialYear financialYear;

    private Double enteredAmount;

    private String address1;
    private String address2;
    private String state;
    private String district;
    private String pincode;
    private String printBox;
    private String notes;

    private String customerOfficeId;

    private List<ItemDTO> items;

    // ---------------------------------------------------------------
    // ⭐ INNER DTO (NO SECOND FILE). EVERYTHING INSIDE ONE DTO CLASS.
    // ---------------------------------------------------------------
    @Getter
    @Setter
    public static class ItemDTO {

        private String itemId;
        private String description;
        private String hsn;

        private Integer qtyOrdered;
        private Integer qtySupplied;
        private Integer qtyToBeSupplied;

        private String type;
        private Integer box;

        private String partNo;
        private String serialNo;

        private String itemIdGpo;

        // ⭐ NEW REQUIRED FIELDS (Split stock ID)
        private String stockId;          // Example → "GP1"
        private String stockPoNumber;    // Example → "GEMC-511687777231887"
    }
}