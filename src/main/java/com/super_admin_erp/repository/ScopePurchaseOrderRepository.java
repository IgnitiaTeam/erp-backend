package com.super_admin_erp.repository;

import com.super_admin_erp.model.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ScopePurchaseOrderRepository extends JpaRepository<PurchaseOrder, String> {

    /**
     * Get Project-type POs that are not completed (for dropdown)
     * Returns: [poNumber, poType, poDate, customerId, customerName]
     */
    @Query(value = "SELECT po.po_number, po.po_type, po.po_date, po.customer_id, cm.customer_name " +
                   "FROM purchase_order po " +
                   "LEFT JOIN customer_master cm ON po.customer_id = cm.customer_id " +
                   "WHERE po.po_type = 'project' AND (po.status IS NULL OR po.status != 'completed') " +
                   "ORDER BY po.po_date DESC",
           nativeQuery = true)
    List<Object[]> findProjectTypePOsNotCompletedNative();

    /**
     * Get one PO with customer info
     */
    @Query(value = "SELECT po.po_number, po.po_type, po.po_date, po.customer_id, cm.customer_name " +
                   "FROM purchase_order po " +
                   "LEFT JOIN customer_master cm ON po.customer_id = cm.customer_id " +
                   "WHERE po.po_number = :poNumber",
           nativeQuery = true)
    Object[] findPOWithCustomerNative(@Param("poNumber") String poNumber);

    boolean existsByPoNumber(String poNumber);
}
