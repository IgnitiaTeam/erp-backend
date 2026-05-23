package com.super_admin_erp.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.dto.VendorPoInvoiceDTO;
import com.super_admin_erp.model.VendorPoInvoice;

public interface VendorPoInvoiceService {
    VendorPoInvoice saveIssuedPoChallan(String jsonData,
                                        MultipartFile invoiceFile,
                                        MultipartFile billFile) throws IOException;
    
    List<VendorPoInvoiceDTO> getAllInvoices();
}