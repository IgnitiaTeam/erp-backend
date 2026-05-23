package com.super_admin_erp.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface BillingReportDTOReport {
	
	 String getVoucherNo();           // voucher_no
	    LocalDate getInvoiceDate();      // invoice_date
	    String getPoNumber();            // po_number
	    LocalDate getPoDate();           // po_date
	    String getCustomerName();        // customer_name
	    BigDecimal getBillingAmount();   // billing_amount
	    BigDecimal getReceivedAmount();  // received_amount
	    BigDecimal getBalanceAmount();   // balance_amount
}

