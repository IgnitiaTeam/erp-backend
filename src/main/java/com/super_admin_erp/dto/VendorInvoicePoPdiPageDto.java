package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.super_admin_erp.model.AnalysisPoProduct;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.GeneratePoAmc;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.Oem;
import com.super_admin_erp.model.VendorPoInvoice;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class VendorInvoicePoPdiPageDto {
    private String vendorInvoiceId;
    private String vendorInvoiceNo;
    private List<InvoiceItemDto> items;
//    private List<GeneratePoAmc> itemsAmc;
    
    private List<InvoiceSubItemDto> subItems;  // newly added rows
    @Data
	public static class InvoiceItemDto {	
    	
    	private String invoiceItemId;
//    	series INVI1,INVI2,INVI3
    	
    	private String description;
    	
    	private Integer qtyOrdered;
    	private Integer prevQty;
    	private Integer currentQty;
    	private Date eddDate;
    	private Date addDate;
    	private String itemIdGpo;
    	private String itemSerials;
    	
    	
	}
    
    @Data
   	public static class InvoiceSubItemDto {	
       	
       	private String invoiceItemId;
//       	series INVI1,INVI2,INVI3
       	
       	private String description;
       	
       	private Integer qtyOrdered;
       	private Integer prevQty;
       	private Integer currentQty;
       	private Date eddDate;
       	private Date addDate;
       	private String parentId;
       	private String itemSerials;
       	
       	
   	}
    
}