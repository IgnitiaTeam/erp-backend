package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.super_admin_erp.model.AnalysisPoProduct;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.GeneratePoAmc;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.Oem;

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

public class GeneratePoItemsEddPageDto {
    private String vendorPoNumber;
    private List<GeneratePoProductDto> items;
//    private List<GeneratePoAmc> itemsAmc;
    
    @Data
	public static class GeneratePoProductDto {	
		private String itemId;
	//   GP1,GP2
		private String description;
		private String partNo;
		private String modelNo;
		private Oem oem;
		private String itemType;
		private Integer qty;
		private Double unitPrice;
		private Double totalPrice;
		private Date addDate;
		private Date eddDate;
		private Integer eddQty;
		private Integer addQty;
		private Integer addQtyAccepted;
		private Integer addQtyRejected;
	}
    
    
}