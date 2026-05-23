package com.super_admin_erp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import com.super_admin_erp.dto.AccountsRequestDto;
import com.super_admin_erp.dto.InspectionRequestDto;
import com.super_admin_erp.model.Accounts;
import com.super_admin_erp.model.BillingPo;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.Inspection;
import com.super_admin_erp.model.InspectionItems;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockItems;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.BillingPoRepository;
import com.super_admin_erp.repository.CustomerMasterRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;

@Service
public class AccountsService {

	@Autowired
	private AccountsRepository accountsRepository;
	
	@Autowired
	private CustomerMasterRepository customerMasterRepository;
	
	@Autowired
	private PurchaseOrderRepository purchaseOrderRepository;
	
	@Autowired
	private BillingPoRepository billingPoRepository;
	
	public void save(AccountsRequestDto request) {

    Accounts acc = new Accounts();

    String lastId = accountsRepository.findLastAccountsId();
    int startId = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
    AtomicInteger nextId = new AtomicInteger(startId);

    String newAccountId = "Ac" + nextId.getAndIncrement();
    acc.setAccountId(newAccountId);

    Optional<CustomerMaster> optionalCustomer = customerMasterRepository.findById(request.getCustomerId());
    if (optionalCustomer.isPresent()) {
        CustomerMaster customer1 = optionalCustomer.get();
        acc.setCustomerId(customer1);
    } else {
        System.out.println("Customer ID NOT FOUND");
    }

    PurchaseOrder po_number = purchaseOrderRepository.findByPoNumber(request.getPoNumber())
            .orElseThrow(() -> new RuntimeException("Purchase Order not found " + request.getPoNumber()));

    acc.setPoNumber(po_number);

    // ✅ ✅ ✅ NEW: Save Voucher No (BillingPo FK)
    if (request.getVoucherNo() != null && !request.getVoucherNo().trim().isEmpty()) {

        BillingPo billingPo = billingPoRepository.findById(request.getVoucherNo())
                .orElseThrow(() ->
                        new RuntimeException("Billing Po Voucher not found: " + request.getVoucherNo()));

        acc.setBillingPo(billingPo);
    } else {
        acc.setBillingPo(null);
    }

    acc.setReceivingDate(request.getReceivingDate());
    acc.setAmountReceived(request.getAmountReceived());
    acc.setBalanceAmount(request.getBalanceAmount());

    acc.setItTds(request.getItTds());
    acc.setGstTds(request.getGstTds());

    acc.setLateDeliveryCharges(request.getLateDeliveryCharges());
    acc.setOtherDeduction(request.getOtherDeduction());
    acc.setSecurityDeduction(request.getSecurityDeduction());
    acc.setSafetyDeduction(request.getSafetyDeduction());

    acc.setTotalDeductedAmt(request.getTotalDeductedAmt());
    acc.setTotalEffectivePayment(request.getTotalEffectivePayment());

    acc.setModeOfPayment(request.getModeOfPayment());
    acc.setTransactionNumber(request.getTransactionNumber());
    acc.setTransactionDate(request.getTransactionDate());

    if (request.getAccountNumber() != null && !request.getAccountNumber().isEmpty()) {
        acc.setAccountNumber(Long.parseLong(request.getAccountNumber()));
    } else {
        acc.setAccountNumber(0L);
    }

    acc.setReceiverBankName(request.getReceiverBankName());
    acc.setDepositorBankName(request.getDepositorBankName());
    acc.setReceivingDate(request.getReceivingDate());

    acc.setChequeNo(request.getChequeNo());
    acc.setChequeDate(request.getChequeDate());
    acc.setIssuingBankName(request.getIssuingBankName());
    acc.setClearanceDate(request.getClearanceDate());

    acc.setAmount(request.getAmount());
    acc.setPaymentType(request.getPaymentType());

    accountsRepository.save(acc);
}

	
	
	public List<Accounts> getAccountsPoDataByPoNumber(String poNumber) {
		

		 PurchaseOrder po_number=purchaseOrderRepository.findByPoNumber(poNumber)
		        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+poNumber));
		        

        return accountsRepository.findByPoNumber(po_number);
    }
	
	
	public void update(String accountId, AccountsRequestDto request) {

	    Accounts acc = accountsRepository.findById(accountId)
	            .orElseThrow(() -> new RuntimeException("Account not found: " + accountId));

	    // ✅ update voucher
	    if (request.getVoucherNo() != null && !request.getVoucherNo().trim().isEmpty()) {
	        BillingPo billingPo = billingPoRepository.findById(request.getVoucherNo())
	                .orElseThrow(() -> new RuntimeException("Voucher not found: " + request.getVoucherNo()));
	        acc.setBillingPo(billingPo);
	    }
	    
	    Optional<CustomerMaster> optionalCustomer = customerMasterRepository.findById(request.getCustomerId());
	    if (optionalCustomer.isPresent()) {
	        CustomerMaster customer1 = optionalCustomer.get();
	        acc.setCustomerId(customer1);
	    } else {
	        System.out.println("Customer ID NOT FOUND");
	    }

	    acc.setReceivingDate(request.getReceivingDate());
	    acc.setAmountReceived(request.getAmountReceived());
	    acc.setBalanceAmount(request.getBalanceAmount());

	    acc.setItTds(request.getItTds());
	    acc.setGstTds(request.getGstTds());
	    acc.setLateDeliveryCharges(request.getLateDeliveryCharges());
	    acc.setOtherDeduction(request.getOtherDeduction());
	    acc.setSecurityDeduction(request.getSecurityDeduction());
	    acc.setSafetyDeduction(request.getSafetyDeduction());

	    acc.setTotalDeductedAmt(request.getTotalDeductedAmt());
	    acc.setTotalEffectivePayment(request.getTotalEffectivePayment());

	    acc.setModeOfPayment(request.getModeOfPayment());
	    acc.setTransactionNumber(request.getTransactionNumber());
	    acc.setTransactionDate(request.getTransactionDate());

	    if (request.getAccountNumber() != null && !request.getAccountNumber().isEmpty()) {
	        acc.setAccountNumber(Long.parseLong(request.getAccountNumber()));
	    } else {
	        acc.setAccountNumber(0L);
	    }

	    acc.setReceiverBankName(request.getReceiverBankName());
	    acc.setDepositorBankName(request.getDepositorBankName());

	    acc.setChequeNo(request.getChequeNo());
	    acc.setChequeDate(request.getChequeDate());
	    acc.setIssuingBankName(request.getIssuingBankName());
	    acc.setClearanceDate(request.getClearanceDate());

	    acc.setPaymentType(request.getPaymentType());

	    accountsRepository.save(acc);
	}

	public void delete(String accountId) {

	    Accounts acc = accountsRepository.findById(accountId)
	            .orElseThrow(() -> new RuntimeException("Account not found: " + accountId));

	    accountsRepository.delete(acc);
	}

	
}
