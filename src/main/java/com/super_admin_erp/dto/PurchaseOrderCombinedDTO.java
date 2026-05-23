package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.MergePurchaseOrder;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Vendor;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter
public class PurchaseOrderCombinedDTO {

    private String poNumber;
        private List<ItemDto> items = new ArrayList<>();
        private List<ItemDtoAmc> itemsAmc = new ArrayList<>();

    @Getter @Setter
    public static class ItemDto {
    	private Long id;
        private String poItemId;
        private String combinedPoItemId;
        private int Sno;
        private String combinedSno;
         private String unit;
       private String unitPrice;
       private String quantity;
        private String totalPrice;
        private String description;
    }
    
    @Getter @Setter
    public static class ItemDtoAmc {
    	private Long id;
    	  private String poItemId;
    	  private String combinedPoItemId;
        private int sno;
    	    private String combinedSno;
    	 private String description;
        private String quantity;
        private String unitPrice;
    }
}