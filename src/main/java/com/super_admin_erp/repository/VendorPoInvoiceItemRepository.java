package com.super_admin_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.super_admin_erp.model.VendorPoInvoice;
import com.super_admin_erp.model.VendorPoInvoiceItem;

public interface VendorPoInvoiceItemRepository extends JpaRepository<VendorPoInvoiceItem, String> {

	  @Query(value = "SELECT invoice_item_id FROM vendor_po_invoice_item ORDER BY CAST(SUBSTRING(invoice_item_id FROM 3) AS INTEGER) DESC LIMIT 1", nativeQuery = true)
String findLastVendorInvoiceItemId();
}
