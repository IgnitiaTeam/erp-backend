package com.super_admin_erp.repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.model.PurchaseOrder;

public interface DeliveryChallanRepository extends JpaRepository<DeliveryChallan, String>{
//	commented on 2-9-2025
//		 Optional<DeliveryChallan> findTopByOrderByIdDesc();
//	    List<DeliveryChallan> findByReceivedPoId(Long poId);
	 
	 
	    // Get distinct Received PO numbers
//	    @Query("SELECT DISTINCT dc.poNumber.poNumber FROM DeliveryChallan dc WHERE dc.receivedPo IS NOT NULL AND dc.receivedPo <> ''")
//	@Query(
//		    value = """
//		        SELECT DISTINCT dc.po_number
//		        FROM delivery_challan dc
//
//		        UNION
//
//		        SELECT DISTINCT po.po_number
//		        FROM purchase_order po
//		        WHERE po.po_move_to = 'BILLING' OR po.po_move_to ='INSTALLATION'
//		        """,
//		    nativeQuery = true
//		)
//		List<String> findAllReceivedPoNumbers();
	@Query(
		    value = """
		        SELECT po_list.po_number
		        FROM (
		            SELECT dc.po_number
		            FROM delivery_challan dc

		            UNION

		            SELECT po.po_number
		            FROM purchase_order po
		            WHERE po.po_move_to IN ('BILLING', 'INSTALLATION')
		        ) po_list

		        WHERE NOT EXISTS (
		            SELECT 1
		            FROM billing_po bp
		            WHERE bp.po_number = po_list.po_number
		            GROUP BY bp.po_number, bp.total_ordered_val
		            HAVING bp.total_ordered_val - SUM(bp.total_amt_with_tax) <= 1
		        )
		        """,
		    nativeQuery = true
		)
		List<String> findAllReceivedPoNumbers();
//	@Query(value = """
//		    SELECT DISTINCT x.po_number
//		    FROM (
//		        SELECT dc.po_number
//		        FROM delivery_challan dc
//
//		        UNION
//
//		        SELECT po.po_number
//		        FROM purchase_order po
//		        WHERE po.po_move_to = 'BILLING'
//		    ) x
//		    WHERE NOT EXISTS (
//		        SELECT 1
//		        FROM accounts a
//		        WHERE a.po_number = x.po_number
//		    )
//		    """, nativeQuery = true)
//		List<String> findAllReceivedPoNumbers();

	    
	    
	    @Query(value = """
	    	    SELECT DISTINCT c.customer_id, c.customer_name
	    	    FROM delivery_challan dc
	    	    JOIN purchase_order p ON dc.po_number = p.po_number
	    	    JOIN customer_master c ON p.customer_id = c.customer_id
	    	""", nativeQuery = true)
	    	List<Object[]> findAllCustomersWithIds();


	    

//		    List<DeliveryChallan> findByReceivedPoId(Long poId);
//		 @Query("SELECT DISTINCT d.receivedPo FROM DeliveryChallan d WHERE d.receivedPo IS NOT NULL")
//		 List<String> findDistinctReceivedPoNumbers();

//		 List<DeliveryChallan> findByReceivedPo(String receivedPo);
//	    List<DeliveryChallan> findByPoNumber(PurchaseOrder poNumber);
		 
		 DeliveryChallan findByChallanNo(String challanNo);
		 
		 
		 	List<DeliveryChallan> findByPoNumber(PurchaseOrder poNumber);
		 
//		 @Query(value = "SELECT challan_no FROM delivery_challan ORDER BY CAST(SUBSTRING(challan_no FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
//		 String findLastDeliveryChallanNo();
		 
		 @Query(
				  value = "SELECT challan_no FROM delivery_challan ORDER BY CAST(challan_no AS INTEGER) DESC LIMIT 1", 
				  nativeQuery = true
				)
				String findLastDeliveryChallanNo();
		 
		 @Query(value = """
				    SELECT challan_no
				    FROM delivery_challan
				    WHERE fy_id = :fyId
				    ORDER BY CAST(
				        regexp_replace(challan_no, '.*/(\\d{4})$', '\\1'
				    ) AS INTEGER) DESC
				    LIMIT 1
				    """, nativeQuery = true)
				String findLastDeliveryChallanNumberwORKING1(@Param("fyId") String fyId);
		 
		 
		 
		 @Query(value = """
				    SELECT challan_no
				    FROM delivery_challan
				    WHERE fy_id = :fyId
				    ORDER BY CAST(
				        regexp_replace(challan_no, '^.*/(\\d{4})/.*$', '\\1')
				    AS INTEGER) DESC
				    LIMIT 1
				    """, nativeQuery = true)
				String findLastDeliveryChallanNumberWorkning2(@Param("fyId") String fyId);
		 
		 
		 @Query(value = """
				    SELECT challan_no
				    FROM delivery_challan
				    WHERE fy_id = :fyId
				    ORDER BY CAST(
				        regexp_replace(challan_no, '^.*/([0-9]{4})/.*$', '\\1')
				    AS INTEGER) DESC
				    LIMIT 1
				    """, nativeQuery = true)
				String findLastDeliveryChallanNumber(@Param("fyId") String fyId);

		 
		 @Query(value = "SELECT challan_no FROM delivery_challan ",
				 nativeQuery =true)
		 List<String> getAllDeliveryChallanNos();
		 
		 @Query("SELECT c.challanNo FROM DeliveryChallan c WHERE c.poNumber.poNumber = :poNumber")
		 List<String> getDeliveryChallanNosByPo(@Param("poNumber") String poNumber);
		 
		 @Query("SELECT DISTINCT c.poNumber.poNumber FROM DeliveryChallan c")
		 List<String> getAllDistinctPos();
		 
		 @Query("SELECT DISTINCT c.poNumber.poNumber FROM DeliveryChallan c where c.recStatus='start'")
		 List<String> getAllDistinctPosNotConfirmed();
		 
		 @Query("SELECT dc.challanNo, dc.challanDate FROM DeliveryChallan dc WHERE dc.poNumber.poNumber = :poNumber")
		 List<Object[]> findChallanNosAndDatesByPoNumber(@Param("poNumber") String poNumber);
		 
		 
		 @Query("SELECT dc.challanNo, dc.challanDate FROM DeliveryChallan dc WHERE dc.poNumber.poNumber = :poNumber AND dc.recStatus='start'")
		 List<Object[]> findChallanNosAndDatesByPoNumberNotConfirmed(@Param("poNumber") String poNumber);
		 
		 @Query("""
				 SELECT new map(
				  d.challanNo as challanNo,
				  v.name as vendorName,
				  d.challanDate as challanDate,
				  d.deliveryType as deliveryType,
				  d.shipTo as shipTo,
				  d.totalQty as totalQty,
				  d.enteredAmount as totalAmount,
				  d.courierName as courierName,
				  d.vehicleNo as vehicleNo,
				  d.status as status
				 )
				 FROM DeliveryChallan d
				 LEFT JOIN d.vendor v
				 WHERE d.poNumber.poNumber = :poNumber
				 """)
				 List<Map<String,Object>> findChallanSummary(@Param("poNumber") String poNumber);
}
