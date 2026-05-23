package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.List;

import org.hibernate.bytecode.internal.bytebuddy.PrivateAccessorException;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
//public class InspectionRequestDto {
//
//	
//	private Long id;
//	
//	 private String distributorName;
//	    private String gemPo;
//	    private String referenceNumber;
//	    private String inspectionPname;
//	    private String inspectionType;
//	    private String newInspectionPname;
//	    private String newInspectionDesignation;
//	    private String newInspectionAgency;
//	    private String generalRemark;
//	    private boolean  fullVerification;
//	    private Date inspectionDate;
//	    private String faultStatus;
//	    private String challanNo;
//
//    private List<InspectionItemDTO> items;
//  
//    @Data
//    public static class InspectionItemDTO {
//
//    	private Long id;
//        private String description;
//        private Integer qty;
//        private boolean verified;
//        private String remarks;
//		private Integer getAcceptedQty;
//		private Integer getRejectedQty;
//		private Integer invoiceQty;
////		private String serialNo;
//		 private String acceptedSerials;
//		 private String rejectedSerials;
//		 private String itemIdGpo;
//		 
//			private Integer acceptedQty;
//			private Integer rejectedQty;
//		
//		 
//		
//    }
//
//}

public class InspectionRequestDto {

//		private Long id;

	private String vendorId;

	private String poNumber;

	private String vendorPoNumber;

	private String invoiceNo;

	private Date invoiceDate;

	private String inspectionPname;
	private String inspectionType;
	private String newInspectionPname;
	private String newInspectionDesignation;
	private String newInspectionAgency;

	private String generalRemark;
	private boolean fullVerification;
	private Date inspectionDate;
	private String faultStatus;

	private List<InspectionItemDTO> items;
	private List<InspectionSubItemDTO> subItems;

	@Data
	public static class InspectionItemDTO {

		private Long id;
		private String description;
		private Integer qty;
		private boolean verified;
		private String remarks;
		private Integer acceptedQty;
		private Integer rejectedQty;
		private Integer invoiceQty;
//		private String serialNo;
		private String acceptedSerials;
		private String rejectedSerials;
		private String itemIdGpo;
		private String itemType;

	}
	
	@Data
	public static class InspectionSubItemDTO {

		private Long id;
		private String description;
		private Integer qty;
		private boolean verified;
		private String remarks;
		private Integer acceptedQty;
		private Integer rejectedQty;
		private Integer invoiceQty;
//		private String serialNo;
		private String acceptedSerials;
		private String rejectedSerials;
		private String parentId;
		private String itemType;

	}

}
