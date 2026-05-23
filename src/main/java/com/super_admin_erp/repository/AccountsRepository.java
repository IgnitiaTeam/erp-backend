package com.super_admin_erp.repository;

import java.sql.Date;
import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.Accounts;
import com.super_admin_erp.model.PurchaseOrder;


public interface AccountsRepository extends JpaRepository<Accounts, String> {

//	 boolean existsByVoucherNo(String voucherNo);
	 
	  @Query(value = "SELECT account_id FROM accounts ORDER BY CAST(SUBSTRING(account_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastAccountsId();
	  
	  List<Accounts> findByPoNumber(PurchaseOrder poNumber);
	  
//	  @Query(value = """
//			  SELECT (COALESCE(SUM(bp.total_amt_with_tax), 0)/1)::numeric(11,2),
//			      (COALESCE(SUM(a.total_effective_payment), 0)/1)::numeric(11,2),
//			      (COALESCE(SUM(a.it_tds), 0)/1)::numeric(11,2),
//			      (COALESCE(SUM(a.gst_tds), 0)/1)::numeric(11,2),
//			      (COALESCE(SUM(a.other_deduction), 0)/1)::numeric(11,2)
//			  FROM billing_po bp left join  accounts a on a.po_number=bp.po_number and a.voucher_no=bp.voucher_no
//			  WHERE DATE(bp.invoice_date) BETWEEN :startDate AND :endDate
//			""", nativeQuery = true)
//			List<Object[]> getDeductionsByFinancialYear(
//			    @Param("startDate") Date startDate,
//			    @Param("endDate") Date endDate
//			);
//			@Query(value = """
//			 SELECT (COALESCE(SUM(bp.total_amt_with_tax), 0)/1)::numeric(11,2),
//			    sum((select  (COALESCE(SUM(a.total_effective_payment), 0)/1)::numeric(11,2) from accounts a where 
//				 a.po_number=bp.po_number and a.voucher_no=bp.voucher_no)), 
//				 sum((select  (COALESCE(SUM(a.it_tds), 0)/1)::numeric(11,2) from accounts a where 
//				 a.po_number=bp.po_number and a.voucher_no=bp.voucher_no)) ,
//				 sum((select  (COALESCE(SUM(a.gst_tds), 0)/1)::numeric(11,2) from accounts a where 
//				 a.po_number=bp.po_number and a.voucher_no=bp.voucher_no)), 
//				 sum((select  (COALESCE(SUM(a.other_deduction), 0)/1)::numeric(11,2) from accounts a where 
//				 a.po_number=bp.po_number and a.voucher_no=bp.voucher_no)) 
//			  FROM billing_po bp
//			  WHERE DATE(bp.invoice_date) BETWEEN :startDate AND :endDate
//			""", nativeQuery = true)
//			List<Object[]> getDeductionsByFinancialYear(
//					@Param("startDate") Date startDate,
//					@Param("endDate") Date endDate
//					);
	  @Query(value = """
			  SELECT 
			      -- Billing amount from BOTH billing_po and billing_cash
			      (
			          SELECT COALESCE(SUM(total_amt_with_tax),0)::numeric(11,2)
			          FROM (
			              SELECT bp.total_amt_with_tax, bp.invoice_date
			              FROM billing_po bp

			              UNION ALL

			              SELECT bc.total_amt_with_tax, bc.invoice_date
			              FROM billing_cash bc
			          ) AS combined_billing
			          WHERE DATE(combined_billing.invoice_date) 
			                BETWEEN :startDate AND :endDate
			      ) AS billing_total,

			      -- total_effective_payment (ONLY billing_po related)
			      COALESCE(SUM(
			          (
			              SELECT COALESCE(SUM(a.total_effective_payment),0)
			              FROM accounts a
			              WHERE a.po_number = bp.po_number
			              AND a.voucher_no = bp.voucher_no
			          )
			      ),0)::numeric(11,2),

			      -- it_tds
			      COALESCE(SUM(
			          (
			              SELECT COALESCE(SUM(a.it_tds),0)
			              FROM accounts a
			              WHERE a.po_number = bp.po_number
			              AND a.voucher_no = bp.voucher_no
			          )
			      ),0)::numeric(11,2),

			      -- gst_tds
			      COALESCE(SUM(
			          (
			              SELECT COALESCE(SUM(a.gst_tds),0)
			              FROM accounts a
			              WHERE a.po_number = bp.po_number
			              AND a.voucher_no = bp.voucher_no
			          )
			      ),0)::numeric(11,2),

			      -- other_deduction
			      COALESCE(SUM(
			          (
			              SELECT COALESCE(SUM(a.other_deduction),0)
			              FROM accounts a
			              WHERE a.po_number = bp.po_number
			              AND a.voucher_no = bp.voucher_no
			          )
			      ),0)::numeric(11,2)

			  FROM billing_po bp
			  WHERE DATE(bp.invoice_date) BETWEEN :startDate AND :endDate
			  """, nativeQuery = true)
			  List<Object[]> getDeductionsByFinancialYear(
			          @Param("startDate") Date startDate,
			          @Param("endDate") Date endDate
			  );

			boolean existsByBillingPo_VoucherNo(String voucherNo);
			
//			boolean existsByBillingCash_VoucherNo(String voucherNo);
			
			@Query("""
					SELECT new map(

					 a.accountId as accountId,
					 a.poNumber.poNumber as poNumber,
					 c.customerName as customerName,

					 a.receivingDate as receivingDate,
					 a.amountReceived as amountReceived,
					 a.balanceAmount as balanceAmount,

					 a.itTds as itTds,
					 a.gstTds as gstTds,
					 a.lateDeliveryCharges as lateDeliveryCharges,
					 a.otherDeduction as otherDeduction,
					 a.securityDeduction as securityDeduction,
					 a.safetyDeduction as safetyDeduction,

					 a.totalDeductedAmt as totalDeductedAmt,
					 a.totalEffectivePayment as totalEffectivePayment,

					 a.modeOfPayment as modeOfPayment,
					 a.transactionNumber as transactionNumber,
					 a.transactionDate as transactionDate,

					 a.receiverBankName as receiverBankName,
					 a.depositorBankName as depositorBankName,

					 a.chequeNo as chequeNo,
					 a.chequeDate as chequeDate,
					 a.issuingBankName as issuingBankName,
					 a.clearanceDate as clearanceDate,

					 a.amount as amount,
					 a.paymentType as paymentType,

					 a.billingPo.voucherNo as voucherNo

					)

					FROM Accounts a
					LEFT JOIN a.customerId c
					WHERE a.poNumber.poNumber = :poNumber
					""")
					List<Map<String,Object>> findPayments(@Param("poNumber") String poNumber);

			
}
