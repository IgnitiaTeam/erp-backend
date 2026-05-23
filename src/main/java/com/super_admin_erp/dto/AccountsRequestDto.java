package com.super_admin_erp.dto;

import java.sql.Date;
import java.util.List;

import com.super_admin_erp.dto.InspectionRequestDto.InspectionItemDTO;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.PurchaseOrder;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountsRequestDto {
	
	private String poNumber;
	private String customerId;

	
	private Date receivingDate;
	
	private double amountReceived;
	private double balanceAmount;
	
	private double itTds;
	private double gstTds;
	private double lateDeliveryCharges;
	private double otherDeduction;
	private double securityDeduction;
	private double safetyDeduction;
	
	
	private double totalDeductedAmt;
	private double totalEffectivePayment;
	
	
	
	private String modeOfPayment;
	private String transactionNumber;
	private Date transactionDate;
	private String accountNumber;
	
	private String receiverBankName;
	private String depositorBankName;
	
	
	private String chequeNo;
	private Date chequeDate;
	private String issuingBankName;
	private Date clearanceDate;

	private double amount;
	
	private String paymentType;
	
	private String voucherNo;
	

}
