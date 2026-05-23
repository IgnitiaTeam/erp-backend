package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Vendor;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter
public class VendorPoInvoiceDTO {

    private String invoiceNo;
    private String fyId;
    private Date invoiceDate;
    private String ewayBillChallanNo;
    private Date ewayBillChallanDate;
    private Date invoiceReceivedDate;
    
    private String transporter;
    private String vehicleNo;

	private String billPath;
	private String InvoicePath;

    private String vendorId;
    private String poNumber;
    private String vendorPoNumber;

    
    
    private List<ItemDTO> items = new ArrayList<>();
    private List<SubItemDTO> SubItems = new ArrayList<>();
    
    

    @Getter @Setter
    public static class ItemDTO {
    	
        private String description;
        private Integer qtyOrdered;
        private Integer prevQty;
        private Integer currentQty;
//        private Date eddDate;
        private Date addDate;
        private String itemIdGpo;
        private String invoiceItemId;
        private String itemSerials;
        
          
     
    }
    
    @Getter @Setter
    public static class SubItemDTO {
    	
        private String description;
        private Integer qtyOrdered;
        private Integer prevQty;
        private Integer currentQty;
//        private Date eddDate;
        private Date addDate;
        private String itemIdGpo;
        private String parentItemId;
        private String itemSerials;
        private String partNo;
        
          
     
    }
}