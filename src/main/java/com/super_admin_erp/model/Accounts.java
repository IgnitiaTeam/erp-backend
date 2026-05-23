package com.super_admin_erp.model;

import java.sql.Date;

import org.springframework.data.annotation.Reference;

import groovy.transform.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="accounts")
public class Accounts {
	
	@Id
	@Column(name = "account_id",length = 10)
	private String accountId;
	

	@ManyToOne
	@JoinColumn(name = "po_number",referencedColumnName = "po_number")
	private PurchaseOrder poNumber;
	
	@ManyToOne
	@JoinColumn(name = "customer_id",referencedColumnName = "customer_id")
	private CustomerMaster customerId;
	

	@Column(name = "receiving_date")
	private Date receivingDate;
	

	
	@Column(name = "amount_received")
	private double amountReceived;
	
	@Column(name = "balance_amount")
	private double balanceAmount;
	
		
	@Column(name = "it_tds")
	private double itTds;
	
	@Column(name = "gst_tds")
	private double gstTds;
	
	@Column(name = "late_delivery_charges")
	private double lateDeliveryCharges;
	
	@Column(name = "other_deduction")
	private double otherDeduction;
	
	
	@Column(name = "security_deduction")
	private double securityDeduction;
	
	
	@Column(name = "safety_deduction")
	private double safetyDeduction;
	
	
	
	@Column(name = "total_deducted_amt")
	private double totalDeductedAmt;
	
	@Column(name = "total_effective_payment")
	private double totalEffectivePayment;
	
//	=============================================================================================
	
	@Column(name = "mode_of_payment",length = 20)
	private String modeOfPayment;
	
	@Column(name = "transaction_number",columnDefinition = "text")
	private String transactionNumber;
	
	@Column(name = "transaction_date")
	private Date transactionDate;
	
	@Column(name = "account_number",length = 20)
	private Long accountNumber;
//=============================================================================================
	
	@Column(name = "receiver_bank_name",columnDefinition = "text")
	private String receiverBankName;
	
	@Column(name = "depositor_bank_name",columnDefinition = "text")
	private String depositorBankName;
	
//==========================================================================================
	
	
	@Column(name = "cheque_no",length = 20)
	private String chequeNo;
	
	@Column(name = "cheque_date")
	private Date chequeDate;
	
	@Column(name = "issuing_bank_name",columnDefinition = "text")
	private String issuingBankName;
	
	@Column(name = "clearance_date")
	private Date clearanceDate;
	
//	--------------------------------------------------------
	
	@Column(name = "amount")
	private double amount;
	
	@Column(name = "payment_type",length = 30)
	private String paymentType;
	
//	[[[[[[[[[[[[[[[[[[new added on 04 feb 2026]]]]]]]]]]]]]]]]]]
	@ManyToOne
	@JoinColumn(name = "voucher_no",referencedColumnName = "voucher_no")
	private BillingPo billingPo;
//	
//	@Column(name = "aging_days")
//	private double agingDays;
//	
	
}
