package com.super_admin_erp.dto;

import java.time.LocalDate;

public interface PoStatusReport {

	String getFinancialYear();

	String getPoType();

	String getPoNumber();

	String getStatus();
	String getStatuss();

	String getCustomerName();

	LocalDate getOrderDate();

	String getPoMoveTo();

	String getPoGenerationDate();

	String getEddDate();

	String getAddDate();

	String getInpectionDate();
	String getDeliveryChallanDate();

	String getInstallationReportDate();

	String getBillDate();

	String getPaymentReceiptDate();

}
