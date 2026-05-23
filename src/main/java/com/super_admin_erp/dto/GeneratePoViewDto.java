package com.super_admin_erp.dto;


import java.sql.Date;
import java.time.LocalDate;
//import java.util.Date;
import java.util.List;

import com.super_admin_erp.dto.GeneratePoViewDto.ItemAmcDto;
import com.super_admin_erp.dto.GeneratePoViewDto.ItemDTO;
import com.super_admin_erp.dto.GeneratePoViewDto.TermAmcDTO;
import com.super_admin_erp.dto.GeneratePoViewDto.TermDTO;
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
public class GeneratePoViewDto {


	  
    private String vendorPoNumber;
    
    private String vendorId;
    private String vendorName;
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
    private String status;
    private String cancelReason;
    private String cancelUserName;
    private String customerName;
    private String customerAddress;
 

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
        private Double totalPrice;
        
        private Date eddDate; //new date wanted

        private Integer itmeSno;
        private Long itemId;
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

