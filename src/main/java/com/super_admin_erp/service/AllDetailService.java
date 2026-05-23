package com.super_admin_erp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.AmcBifurcationDetailDTO;
import com.super_admin_erp.dto.AvailableTaskDto;
import com.super_admin_erp.dto.CustomerMasterDto;
import com.super_admin_erp.dto.CustomerOfficeMasterDto;
import com.super_admin_erp.dto.GeneratePoViewDto;
import com.super_admin_erp.dto.ItemDetailAmcDto;
import com.super_admin_erp.dto.ItemDetailDto;
import com.super_admin_erp.dto.JobWorkAnalysisDTO;
import com.super_admin_erp.dto.PoAnalysisUpdatingDTO;
import com.super_admin_erp.dto.PoJobWorkDto;
import com.super_admin_erp.dto.ProductLineItemBifurcationDTO;
import com.super_admin_erp.dto.PurchaseOrderAllDto;
import com.super_admin_erp.model.AnalysisPo;
import com.super_admin_erp.model.GeneratePo;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.AnalysisJobWorkRepository;
import com.super_admin_erp.repository.AnalysisPoAmcRepository;
import com.super_admin_erp.repository.AnalysisPoProductRepository;
import com.super_admin_erp.repository.AnalysisPoRepository;
import com.super_admin_erp.repository.BillingPoRepository;
import com.super_admin_erp.repository.DeliveryChallanRepository;
import com.super_admin_erp.repository.GeneratePoRepository;
import com.super_admin_erp.repository.InspectionRepository;
import com.super_admin_erp.repository.ItemLocationRepository;
import com.super_admin_erp.repository.PoJobWorkRepository;
import com.super_admin_erp.repository.PurchaseOrderAmcRepository;
import com.super_admin_erp.repository.PurchaseOrderItemRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;
import com.super_admin_erp.repository.VendorPoInvoiceRepository;

@Service
public class AllDetailService {

    @Autowired
    private PurchaseOrderRepository poRepository;
    
    @Autowired
    private PurchaseOrderAmcRepository poItemAmcRepository;
    
    @Autowired
    private PurchaseOrderItemRepository poItemRepository;
    
    @Autowired
    private PoJobWorkRepository poJobWorkRepository;


    // =========================================
    // 1️⃣ FETCH PO NUMBERS
    // =========================================
    public List<String> getPoNumbers() {

        return poRepository.getAllPoNumbers();

    }


    // =========================================
    // 2️⃣ FETCH PO DETAILS (MOVE TO + RESPONSE)
    // =========================================
    public Map<String, Object> getPoDetails(String poNumber) {

    Map<String, Object> response = new HashMap<>();

    String poType = poRepository.getTypeByPoNumber(poNumber);
    String poMoveTo = poRepository.getMoveToByPoNumber(poNumber);

    // 🔥 FIX HERE
    if (poMoveTo != null) {
        poMoveTo = poMoveTo.trim();
    }

    response.put("poType", poType);
    response.put("poMoveTo", poMoveTo);

    return response;
}
    
    
    public PurchaseOrderAllDto getFullPoDetails(String poNumber) {

    PurchaseOrder po = poRepository.findByPoNumber(poNumber)
            .orElseThrow(() -> new RuntimeException("PO not found: " + poNumber));

    PurchaseOrderAllDto dto = new PurchaseOrderAllDto();

    // ================= HEADER =================
    dto.setPoNumber(po.getPoNumber());
    dto.setPoDate(po.getPoDate());
    dto.setPoType(po.getPoType());

    dto.setStartDate(po.getStartDate());
    dto.setEndDate(po.getEndDate());

    dto.setServiceStartDate(po.getServiceStartDate());
    dto.setServiceEndDate(po.getServiceEndDate());

    dto.setTaxType(po.getTaxType());
    dto.setTaxPer(po.getTaxPer());
    dto.setTaxValue(po.getTaxValue());
    dto.setTotAmtWithTax(po.getTotAmtWithTax());

    dto.setSingleMultiple(po.getSingleMultiple());

    // ================= CUSTOMER =================
 // ================= CUSTOMER =================
    if (po.getCustomer() != null) {

        CustomerMasterDto customerDto = new CustomerMasterDto();

        customerDto.setCustomerID(po.getCustomer().getCustomerID());
        customerDto.setCustomerName(po.getCustomer().getCustomerName());

        customerDto.setCustomerAddress1(po.getCustomer().getCustomerAddress1());
        customerDto.setCustomerAddress2(po.getCustomer().getCustomerAddress2());

        customerDto.setCustomerState(po.getCustomer().getCustomerState());
        customerDto.setCustomerDistrict(po.getCustomer().getCustomerDistrict());
        customerDto.setCustomerPincode(po.getCustomer().getCustomerPincode());

        customerDto.setCustomerEmail(po.getCustomer().getCustomerEmail());
        customerDto.setCustomerContact(po.getCustomer().getCustomerContact());

        customerDto.setCustomerType(po.getCustomer().getCustomerType());
        customerDto.setCustomerGstin(po.getCustomer().getCustomerGstin());

        customerDto.setCustomerDepartment(po.getCustomer().getCustomerDepartment());
        customerDto.setCustomerMinistry(po.getCustomer().getCustomerMinistry());

        dto.setCustomerDetails(customerDto);
    }

    // ================= OFFICE =================
    if (po.getCustomerOfficeId() != null) {
        CustomerOfficeMasterDto officeDto = new CustomerOfficeMasterDto();

        officeDto.setOfficeName(po.getCustomerOfficeId().getOfficeName());

        dto.setCustomerOfficeDetails(officeDto);
    }

    // ================= PRODUCT ITEMS =================
    List<ItemDetailDto> itemDtos = poItemRepository
            .findByPurchaseOrder_PoNumber(poNumber)
            .stream()
            .map(item -> new ItemDetailDto(
                    item.getPoItemId(),
                    String.valueOf(item.getSno()),   // serialNo
                    item.getDescription(),
                    item.getQuantity(),
                    item.getUnit(),
                    item.getUnitPrice(),
                    item.getTotalPrice()
            ))
            .toList();

    dto.setProductDetails(itemDtos);

    // ================= AMC ITEMS =================
    List<ItemDetailAmcDto> amcDtos = poItemAmcRepository
            .findByPurchaseOrder_PoNumber(poNumber)
            .stream()
            .map(amc -> new ItemDetailAmcDto(
                    amc.getPoItemId(),
                    amc.getSno(),
                    String.valueOf(amc.getSno()),
                    amc.getDescription(),
                    amc.getQuantity(),
                    amc.getUnitPrice()
            ))
            .toList();

    dto.setAmcDetails(amcDtos);

    // ================= JOB WORK =================
    List<PoJobWorkDto> jobDtos = poJobWorkRepository
            .findByPurchaseOrder_PoNumber(poNumber)
            .stream()
            .map(job -> new PoJobWorkDto(
                    job.getPoJobWorkId(),
                    job.getSno(),
                    job.getDescription(),
                    job.getTentativeDate(),
                    job.getUnitPrice()
            ))
            .toList();

    dto.setJobWorkDetails(jobDtos);

    return dto;
}
//    [[[[[[[[[[[[[[[[[[[[[[[[analysis Details]]]]]]]]]]]]]]]]]]]]]]]]
    
    @Autowired
    private AnalysisPoRepository analysisPoRepository;
    
    @Autowired
    private AnalysisPoProductRepository analysisPoProductRepository;
    
    @Autowired
    private AnalysisPoAmcRepository analysisPoAmcRepository;
    
    @Autowired
    private AnalysisJobWorkRepository analysisJobWorkRepository;
    
    public PoAnalysisUpdatingDTO getAnalysisDetails(String poNumber) {

    Optional<AnalysisPo> optional =
            analysisPoRepository.findByPoNumber_PoNumber(poNumber);

    if (optional.isEmpty()) {
        return new PoAnalysisUpdatingDTO();  // ✅ return empty
    }

    AnalysisPo analysis = optional.get();

    PoAnalysisUpdatingDTO dto = new PoAnalysisUpdatingDTO();

    dto.setPoNumber(poNumber);
    dto.setAnalysisId(analysis.getAnalysisId());
    dto.setAllowChanges(analysis.getAllowChanges());

    // ================= PRODUCTS =================
    List<ProductLineItemBifurcationDTO> productDtos =
            analysisPoProductRepository
                    .findByAnalysisPO_AnalysisId(analysis.getAnalysisId())
                    .stream()
                    .map(p -> new ProductLineItemBifurcationDTO(
                            p.getItemId(),
                            false,
                            poNumber,
                            p.getPoItem().getPoItemId(),
                            p.getSno(),
                            p.getDescription(),
                            p.getPartNo(),
                            p.getModelNo(),

                            // ✅ FIX HERE (vendor name)
                            p.getVendor() != null ? p.getVendor().getName() : null,

                            // ✅ FIX HERE (oem name)
                            p.getOem() != null ? p.getOem().getName() : null,

                            p.getItemType(),
                            p.getQty(),
                            p.getUnitPrice(),
                            p.getTotalPrice(),
                            String.valueOf(p.getTaxPer()),
                            String.valueOf(p.getTaxValue()),
                            String.valueOf(p.getGrandTotal())
                    ))
                    .toList();

    dto.setProducts(productDtos);

    // ================= AMC =================
    List<AmcBifurcationDetailDTO> amcDtos =
            analysisPoAmcRepository
                    .findByAnalysisPO_AnalysisId(analysis.getAnalysisId())
                    .stream()
                    .map(a -> new AmcBifurcationDetailDTO(
                            a.getItemId(),
                            a.getPoItemAmc().getPoItemId(),
                            false,
                            a.getSno(),
                            a.getDescription(),
                            a.isOwn(),

                            // ✅ FIX (oem name)
                            a.getOem() != null ? a.getOem().getName() : null,
                            a.getOem(),

                            // ✅ FIX (vendor name)
                            a.getDistributor() != null ? a.getDistributor().getName() : null,
                            a.getDistributor(),

                            a.getItemType(),
                            a.getQty(),
                            a.getUnitPrice(),
                            a.getTotalPrice(),
                            String.valueOf(a.getTaxPer()),
                            String.valueOf(a.getTaxValue()),
                            String.valueOf(a.getGrandTotal()),
                            a.getStartDate(),
                            a.getEndDate()
                    ))
                    .toList();

    dto.setServices(amcDtos);

    // ================= JOB WORK =================
    List<JobWorkAnalysisDTO> jobDtos =
            analysisJobWorkRepository
                    .findByAnalysisPO_AnalysisId(analysis.getAnalysisId())
                    .stream()
                    .map(j -> {
                        JobWorkAnalysisDTO jd = new JobWorkAnalysisDTO();
                        jd.setJobWorkId(j.getJobWorkId());
                        jd.setPoJobWorkId(j.getPoJobWork().getPoJobWorkId());
                        jd.setSno(j.getSno());
                        jd.setDescription(j.getDescription());
                        jd.setStartDate(j.getTentativeStartDate());
                        jd.setEndDate(j.getTentativeDate());
                        jd.setEstimatedCost(j.getEstimatedPrice());
                        return jd;
                    })
                    .toList();

    dto.setJobWorks(jobDtos);

    return dto;
}
    
//    [[[[[[[[[[[[[[[[[[[[[[[[[[Generate PO Details]]]]]]]]]]]]]]]]]]]]]]]]]]
    
    @Autowired
    private GeneratePoRepository generatePoRepository;
    
    public List<GeneratePoViewDto> getGeneratedPoSummary(String poNumber) {

    List<GeneratePo> list =
            generatePoRepository.findByPoNumber_PoNumber(poNumber);

    if (list.isEmpty()) return List.of();

    return list.stream().map(gp -> {

        GeneratePoViewDto dto = new GeneratePoViewDto();

        dto.setVendorPoNumber(gp.getVendorPoNumber());
        dto.setVendorName(gp.getVendor().getName());
        dto.setVendorPoDate(gp.getVendorPoDate());

        dto.setPoNumber(poNumber);
        dto.setPoType(gp.getPoType());

        dto.setTotal(gp.getTotal());
        dto.setGstAmount(gp.getGstAmount());
        dto.setGrandTotal(gp.getGrandTotal());

        dto.setStatus(gp.getStatus());

        return dto;

    }).toList();
}
    
    public GeneratePoViewDto getGeneratedPoDetails(String vendorPoNumber) {

    Optional<GeneratePo> optional =
            generatePoRepository.findById(vendorPoNumber);

    if (optional.isEmpty()) {
        return new GeneratePoViewDto();
    }

    GeneratePo gp = optional.get();

    GeneratePoViewDto dto = new GeneratePoViewDto();

    // ================= PRODUCTS =================

    List<GeneratePoViewDto.ItemDTO> items =
            gp.getItems().stream().map(p -> {

                GeneratePoViewDto.ItemDTO item =
                        new GeneratePoViewDto.ItemDTO();

                item.setPartNo(p.getPartNo());
                item.setModelNo(p.getModelNo());
                item.setDescription(p.getDescription());
                item.setQty(p.getQty());
                item.setUnitPrice(p.getUnitPrice());
                item.setTotalPrice(p.getTotalPrice());
                item.setEddDate(p.getEddDate());

                // ✅ OEM NAME (NOT ID)
                item.setOemId(
                        p.getOem() != null ? p.getOem().getName() : null
                );

                item.setItemType(p.getItemType());

                return item;

            }).toList();

    dto.setItems(items);


    // ================= AMC =================

    List<GeneratePoViewDto.ItemAmcDto> amcItems =
            gp.getItemsAmc().stream().map(a -> {

                GeneratePoViewDto.ItemAmcDto amc =
                        new GeneratePoViewDto.ItemAmcDto();

                amc.setDescription(a.getDescription());
                amc.setStartDate(a.getStartDate());
                amc.setEndDate(a.getEndDate());
                amc.setQty(a.getQty());
                amc.setUnitPrice(a.getUnitPrice());
                amc.setTotalPrice(a.getTotalPrice());

                // ✅ OEM NAME (NOT ID)
                amc.setOemId(
                        a.getOem() != null ? a.getOem().getName() : null
                );

                amc.setItemType(a.getItemType());

                return amc;

            }).toList();

    dto.setItemsAmc(amcItems);

    return dto;
}
    
//    [[[[[[[[[[[[[[[[[[[[Invoice receiving]]]]]]]]]]]]]]]]]]]]
    
    @Autowired
    private VendorPoInvoiceRepository vendorPoInvoiceRepository;
    
    public List<Map<String,Object>> getVendorInvoices(String poNumber) {

        return vendorPoInvoiceRepository.findInvoiceSummary(poNumber);

    }
    
//    [[[[[[[[[[[[[[[[[Inspection Details]]]]]]]]]]]]]]]]]
    
    @Autowired
    private InspectionRepository inspectionRepository;
    
    public List<Map<String,Object>> getInspectionDetails(String poNumber) {

        return inspectionRepository.findInspectionSummary(poNumber);

    }
    
//    [[[[[[[[[[[[[[[[[[Delivery challan Details]]]]]]]]]]]]]]]]]]
    
    @Autowired
    private DeliveryChallanRepository deliveryChallanRepository;
    
    public List<Map<String,Object>> getDeliveryChallans(String poNumber) {

        return deliveryChallanRepository.findChallanSummary(poNumber);

    }
    
//    [[[[[[[[[[[[[[[[[[[[[[Installation Detail]]]]]]]]]]]]]]]]]]]]]]
    
    @Autowired
    private ItemLocationRepository itemLocationRepository;
    
    public Map<String,Object> getInstallationDetails(String poNumber) {

        Map<String,Object> result = new HashMap<>();

        // 🔹 summary DTO
        List<AvailableTaskDto> summary =
                itemLocationRepository.findInstallationSummary(poNumber);

        result.put("summary", summary);

        // 🔹 status counts (SAFE FIX)
        Object[] row = itemLocationRepository.countInstallationStatus(poNumber);

     // 🔥 unwrap safely
     if (row != null && row.length == 1 && row[0] instanceof Object[]) {

         Object[] counts = (Object[]) row[0];

         result.put("done", ((Number)counts[0]).longValue());
         result.put("notDone", ((Number)counts[1]).longValue());
         result.put("help", ((Number)counts[2]).longValue());
         result.put("referredToOem", ((Number)counts[3]).longValue());

     } else if (row != null && row.length == 4) {

         // fallback if direct array returned
         result.put("done", ((Number)row[0]).longValue());
         result.put("notDone", ((Number)row[1]).longValue());
         result.put("help", ((Number)row[2]).longValue());
         result.put("referredToOem", ((Number)row[3]).longValue());

     } else {

         result.put("done", 0);
         result.put("notDone", 0);
         result.put("help", 0);
         result.put("referredToOem", 0);
     }

        return result;
    }
//    [[[[[[[[[[[[[[[[[[billing Details]]]]]]]]]]]]]]]]]]
    
    @Autowired
    private BillingPoRepository billingPoRepository;
    
    public List<Map<String,Object>> getBillingDetails(String poNumber) {

        return billingPoRepository.findBillingSummary(poNumber);

    }
    
//    [[[[[[[[[[[[[[[[[[[[[[[[Payment Details]]]]]]]]]]]]]]]]]]]]]]]]
    
    @Autowired
    private AccountsRepository accountsRepository;
    
    public List<Map<String,Object>> getPaymentDetails(String poNumber) {

        return accountsRepository.findPayments(poNumber);

    }
}