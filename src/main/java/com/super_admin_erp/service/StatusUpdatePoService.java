package com.super_admin_erp.service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Date;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
//import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.super_admin_erp.dto.AfterGeneratePoItemViewDTO;
import com.super_admin_erp.dto.AfterGeneratePoProductViewDTO;
import com.super_admin_erp.dto.GeneratePoItemViewDTO;
import com.super_admin_erp.dto.GeneratePoProductViewDTO;
import com.super_admin_erp.dto.GeneratePoRequestDto;
import com.super_admin_erp.dto.GeneratePoTermViewDTO;
import com.super_admin_erp.dto.InspectionRequestDto;
import com.super_admin_erp.dto.InspectionRequestDto.InspectionItemDTO;
import com.super_admin_erp.model.GeneratePoProduct;
import com.super_admin_erp.model.GenerateProductTerms;
import com.super_admin_erp.model.DeliveryChallan;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.Inspection;
import com.super_admin_erp.model.InspectionItems;
import com.super_admin_erp.model.Oem;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.model.StockItems;
import com.super_admin_erp.model.Vendor;
import com.super_admin_erp.model.VendorPoInvoiceItem;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.GeneratePoProductRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.GenerateProductTermRepository;
import com.super_admin_erp.repository.InspectionItemsRepository;
import com.super_admin_erp.repository.InspectionRepository;
import com.super_admin_erp.repository.OemRepository;
import com.super_admin_erp.repository.VendorPoInvoiceRepository;
import com.super_admin_erp.repository.VendorRepository;

import jakarta.transaction.Transactional;

import com.super_admin_erp.repository.ProductItemLineBifurcationRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.StockItemsRepository;
import com.super_admin_erp.repository.StockRepository;

import net.sf.jasperreports.engine.JRDataSource;
import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import net.sf.jasperreports.engine.util.JRLoader;

@Service
public class StatusUpdatePoService {

	 @Autowired
	 private PurchaseOrderRepository purhcaseOrderRepository;
	    
    
    @Autowired
    private GeneratePoRepository generatePoRepository;
    
    @Autowired
    private VendorPoInvoiceRepository vendorPoInvoiceRepository;
    
    @Autowired
    private InspectionRepository inspectionRepository;
    
    @Autowired
    private StockRepository stockRepository;
    
    @Autowired
   	public DeliveryChallanRepository deliveryChallanRepository;
    
    
    private static final List<String> VENDOR_STATUS_PRIORITY = Arrays.asList(
    		// highest
    	    "ES",
    	    "EC",
    	    "ESAS",
    	    "ECAS",
    	    "ECAC",
    	    "ESASIS",
    	    "ECASIS",
    	    "ECACIS",
    	    "ECACIC"  
    	    // lowest
    	);
    
    private String getMaxVendorStatus(List<GeneratePo> vendorPos) {
        return vendorPos.stream()
                .map(GeneratePo::getStatus)
                .filter(Objects::nonNull)
                .max(Comparator.comparingInt(VENDOR_STATUS_PRIORITY::indexOf))
                .orElse("ES"); // default lowest if none
    }
   
    
    private String getDeliveryChallanStatus(List<DeliveryChallan> challans) {
        if (challans.isEmpty()) {
            return "";
        }
//        boolean allDC = challans.stream()
//                .allMatch(c -> "DC".equalsIgnoreCase(c.getStatus()));
//        return allDC ? "DC" : "DS";
        
        boolean anyDC = challans.stream()
                .anyMatch(c -> "DC".equalsIgnoreCase(c.getStatus()));
        return anyDC ? "DC" : "DS";
    }
    
    
    @Transactional
//    public void updatePurchaseOrderStatus(String poNumber) {
    	public void updatePurchaseOrderStatus(PurchaseOrder poNumber) {


        // 1. Get vendor POs and challans
        List<GeneratePo> vendorPos = generatePoRepository.findByPoNumber(poNumber);
        List<DeliveryChallan> challans = deliveryChallanRepository.findByPoNumber(poNumber);

        // 2. Find highest vendor status
        String maxVendorStatus = getMaxVendorStatus(vendorPos);

        // 3. Find challan status
        String deliveryChallanStatus = getDeliveryChallanStatus(challans);

        // 4. Combine logic → PO status
//        String finalStatus = maxVendorStatus;
//        if (!deliveryChallanStatus.isEmpty()) {
//            finalStatus = maxVendorStatus + deliveryChallanStatus;
//        }
        String finalStatus = maxVendorStatus+deliveryChallanStatus;
        // 5. Save back
        poNumber.setStatus(finalStatus);
        purhcaseOrderRepository.save(poNumber);
    }
    
    
}
