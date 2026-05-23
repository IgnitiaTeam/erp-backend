package com.super_admin_erp.dto;


import java.sql.Date;
import java.time.LocalDate;
//import java.util.Date;
import java.util.List;

import com.super_admin_erp.model.Oem;

import jakarta.persistence.Column;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GeneratePoRequestDto {


  
    private String vendorPoNumber;
    private String vendorId;
    private Date vendorPoDate;
    
    private String poNumber;
   
    private String poType;
    private String note;
    
    private Double total;
    private Double gst;
    private Double gstAmount;
    private Double grandTotal;
    
   
    
    private String multiLocationPath;
    private String specialTermsPath;
    private String coverLetterPath;
    
   
    private String itemSno;
    private String itemId;
    private String itemDistributor;
    private String itemPO;
    
    private String selectedYearId;
 

    private List<ItemDTO> items;
    private List<ItemAmcDto> itemsAmc;
    
    private List<TermDTO> terms;
    private List<TermAmcDTO> termsAmc;
    
    

    @Data
    public static class ItemDTO {

        private String partNo;
        private String modelNo;
        private String description;

        private Integer qty;
        private Double unitPrice;

        // ✅ NEW (old total renamed as Item Total)
        private Double itemTotal;

        // ✅ NEW
        private Double discountPercentage;

        // ✅ Final total after discount
        private Double totalPrice;

        // ✅ NEW TAX FIELDS
        private Integer taxPer;
        private Double taxValue;

        // ✅ NEW
        private Double grandTotal;

        private Integer itmeSno;
        private String analysisItemId;
        private String oemId;
        private String itemType;
    }

    
    @Data
    public static class ItemAmcDto{
    	
    	private String description;
    
    	private LocalDate startDate;   	
    	private LocalDate endDate;
    	private Integer qty;
    	private Double unitPrice;
    	private Double totalPrice;
    	private String oemId;
        private String itemType;
        private String analysisAmcItemId;
    }

    @Data
    public static class TermDTO {
        private String termName;
        private String termValue;
    }
    @Data
    public static class TermAmcDTO {
        private String termName;
        private String termValue;
    }
   

}
