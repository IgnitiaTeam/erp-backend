package com.super_admin_erp.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.VendorPoInvoice;

public interface VendorPoInvoiceRepository  extends JpaRepository<VendorPoInvoice, String>{

//	List<VendorPoInvoice> findByIssuedPo(String issuedPo);
//	
	List<VendorPoInvoice> findByInvoiceNo(String invoiceNo);
//	
	
	@Query("SELECT v FROM VendorPoInvoice v LEFT JOIN FETCH v.items WHERE v.invoiceNo = :invoiceNo ")
	 List<VendorPoInvoice> findByInvoiceNoWithItems(@Param("invoiceNo") String invoiceNo);
//	@Query("SELECT v FROM VendorPoInvoice v LEFT JOIN FETCH v.items WHERE v.invoiceNo = :invoiceNo")
//	VendorPoInvoice findByInvoiceNoWithItems(@Param("invoiceNo") String invoiceNo);
	
	
//	if using optional then need to use .map
//	Optional<VendorPoInvoice> findByChallanNo(String challanNo);
	
	
	
//	Optional<VendorPoInvoice> findByChallanNo(String challanNo);
//	/* ① – full entities                                                            */
//    List<VendorPoInvoice> findAllByIssuedPo(String issuedPo);
//
//    /* ② – plain list of distinct challan numbers (if you only need the numbers)    */
//    @Query("select distinct c.challanNo from IssuedPoChallan c where c.issuedPo = :issuedPo")
//    List<String> findDistinctChallanNoByIssuedPo(@Param("issuedPo") String issuedPo);
//    
//    
//    @Query("select distinct c.challanNo from IssuedPoChallan c where c.issuedPo = :issuedPo  AND c.faultStatus IS NULL")
//    List<String> findDistinctChallanNoByIssuedPoInspection(@Param("issuedPo") String issuedPo);
//    
//    @Query("select distinct c.issuedPo from IssuedPoChallan c ")
//    List<String> findDistinctIssuedPo();
//    
//    @Query("select distinct c.distributor from IssuedPoChallan c ")
//    List<String> findDistinctDistributors();
//    
//    
//    
//    
//    @Query("select distinct c.recPo from IssuedPoChallan c where c.distributor =:distributor")
//    List<String> findGemByDistributor(String distributor);
//    
////    
//    @Query("select distinct c.issuedPo from IssuedPoChallan c where c.recPo = :recPo")
//    List<String> findByReceivedPo(String recPo);
    
	  @Query(value = "SELECT invoice_id FROM vendor_po_invoice ORDER BY CAST(SUBSTRING(invoice_id FROM 4) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
	  String findLastVendorInvoiceId();
    
	  
	  
//		VendorPoInvoice findByInvoiceNo(String invoiceNo);
//[[[[[[[[[[[new code NIkhil]]]]]]]]]]]
	  
	  @Query("SELECT v FROM VendorPoInvoice v WHERE v.vendorPoNumber.vendorPoNumber = :vpo")
	    List<VendorPoInvoice> findByVendorPoNumber(@Param("vpo") String vendorPoNumber);
	  
	  @Query("""
			  SELECT new map(
			   i.invoiceNo as invoiceNo,
			   i.invoiceDate as invoiceDate,
			   i.invoiceReceivedDate as invoiceReceivedDate,
			   i.transporter as transporter,
			   i.vehicleNo as vehicleNo,
			   i.ewayBillChallanNo as ewayBillChallanNo,

			   gp.vendorPoNumber as vendorPoNumber,   

			   i.ewayBillChallanDate as ewayBillChallanDate,
			   i.status as status,
			   v.name as vendorName
			  )
			  FROM VendorPoInvoice i
			  LEFT JOIN i.vendor v
			  LEFT JOIN i.vendorPoNumber gp      
			  WHERE i.poNumber.poNumber = :poNumber
			  """)
			  List<Map<String,Object>> findInvoiceSummary(@Param("poNumber") String poNumber);
}
