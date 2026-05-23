package com.super_admin_erp.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.BillingPo;

public interface BillingPoRepository extends JpaRepository<BillingPo, String> {
//	Optional<BillingPo> findByVoucherNo(String voucherNo);
//	
//	@Query("select c.voucherNo from BillingPo c")
//	List<String> findAllVoucherList();
//	
//	@Query("select c.invoiceNo from BillingPo c where voucherNo=:voucherNo")
//	 List<String> findPoNumberByVoucherNo(String voucherNo);
//	
//	Optional<BillingPo> findByInvoiceNo(String invoiceNo);
	
//	 @Query("SELECT b FROM BillingPo b WHERE b.poNumber.poNumber = :poNumber")
//	    List<BillingPo> findByPoNumber(@Param("poNumber") String poNumber);
	
//	[[[[[[[[[[[[[new code 05 feb 2026]]]]
	
	@Query("""
		    SELECT DISTINCT b
		    FROM BillingPo b
		    LEFT JOIN FETCH b.items
		    WHERE b.poNumber.poNumber = :poNumber
		""")
		List<BillingPo> findByPoNumber(@Param("poNumber") String poNumber);

	 
	  BillingPo findByVoucherNo(String voucherNo);
	  
	  @Query(value = """
	    	    SELECT DISTINCT c.customer_id, c.customer_name
	    	    FROM billing_po dc
	    	    JOIN purchase_order p ON dc.po_number = p.po_number
	    	    JOIN customer_master c ON p.customer_id = c.customer_id
	    	""", nativeQuery = true)
	    	List<Object[]> findAllCustomersWithIds();
	    	
//	    	boolean existsByBillingPo_VoucherNo(String voucherNo);
	    	
	    	@Query("""
	    			SELECT new map(

	    			 b.voucherNo as voucherNo,
	    			 b.paymentDate as paymentDate,
	    			 c.customerName as customerName,
	    			 b.poNumber.poNumber as poNumber,

	    			 b.totalOrderedVal as totalOrderedVal,
	    			 b.totalBalanceVal as totalBalanceVal,

	    			 b.invoiceDate as invoiceDate,
	    			 b.totalTaxableAmt as totalTaxableAmt,
	    			 b.totalTax as totalTax,
	    			 b.totalAmtWithTax as totalAmtWithTax,

	    			 b.totalIgst as totalIgst,
	    			 b.totalCgst as totalCgst,
	    			 b.totalSgst as totalSgst,

	    			 b.particulars as particulars,
	    			 b.billPath as billPath

	    			)

	    			FROM BillingPo b
	    			LEFT JOIN b.customerId c
	    			WHERE b.poNumber.poNumber = :poNumber
	    			""")
	    	List<Map<String,Object>> findBillingSummary(@Param("poNumber") String poNumber);

}
