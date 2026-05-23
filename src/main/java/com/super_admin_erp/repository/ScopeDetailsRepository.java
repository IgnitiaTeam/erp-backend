package com.super_admin_erp.repository;

import com.super_admin_erp.model.ScopeDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ScopeDetailsRepository extends JpaRepository<ScopeDetails, Long> {

    // Find all details for a specific PO, ordered by date
    List<ScopeDetails> findByPoNumberOrderByDateDesc(String poNumber);

    // Count details for a specific PO
    Long countByPoNumber(String poNumber);
    

    // Get all available POs for dropdown (without project type filter)
    @Query(value = "SELECT po.po_number, po.po_date, " +
            "COALESCE(cm.customer_name, 'Unknown Customer') as customer_name " +
            "FROM public.purchase_order po " +
            "LEFT JOIN public.customer_master cm ON po.customer_id = cm.customer_id " +
            "WHERE (po.status IS NULL OR po.status NOT IN ('completed', 'Completed', 'COMPLETED')) " +
            "AND (po.po_type = 'project' OR po.po_type = 'Project' OR po.po_type = 'PROJECT') " +
            "ORDER BY po.po_date DESC",
    nativeQuery = true)
    List<Object[]> findAvailablePOs();

    // Get PO details with customer name (for creating ScopeMain)
    @Query(value = "SELECT po.po_number, po.po_type, po.po_date, po.customer_id, " +
                   "COALESCE(cm.customer_name, 'Unknown Customer') as customer_name " +
                   "FROM public.purchase_order po " +
                   "LEFT JOIN public.customer_master cm ON po.customer_id = cm.customer_id " +
                   "WHERE TRIM(po.po_number) = TRIM(:poNumber)",
           nativeQuery = true)
    List<Object[]> findPODetailsWithCustomer(@Param("poNumber") String poNumber);

    // Backup query - without customer join
    @Query(value = "SELECT po.po_number, po.po_type, po.po_date, po.customer_id, " +
                   "'Unknown Customer' as customer_name " +
                   "FROM public.purchase_order po " +
                   "WHERE TRIM(po.po_number) = TRIM(:poNumber)",
           nativeQuery = true)
    List<Object[]> findPODetailsWithoutCustomer(@Param("poNumber") String poNumber);
    
}