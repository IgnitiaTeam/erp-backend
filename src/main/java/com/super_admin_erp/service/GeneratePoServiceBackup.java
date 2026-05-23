//package com.super_admin_erp.service;
//
//import java.io.ByteArrayInputStream;
//import java.io.ByteArrayOutputStream;
//import java.io.File;
//import java.io.FileInputStream;
//import java.io.IOException;
//import java.io.InputStream;
//import java.nio.file.Files;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.sql.Date;
//import java.time.ZoneId;
//import java.time.format.DateTimeFormatter;
//import java.util.ArrayList;
//import java.util.Base64;
////import java.util.Date;
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.concurrent.atomic.AtomicInteger;
//import java.util.function.Function;
//import java.util.regex.Matcher;
//import java.util.regex.Pattern;
//import java.util.stream.Collectors;
//
//import org.apache.pdfbox.io.MemoryUsageSetting;
//import org.apache.pdfbox.multipdf.PDFMergerUtility;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.core.io.ClassPathResource;
//import org.springframework.stereotype.Service;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.fasterxml.jackson.core.type.TypeReference;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import com.super_admin_erp.dto.AfterGeneratePoItemViewDTO;
//import com.super_admin_erp.dto.AfterGeneratePoProductViewDTO;
//import com.super_admin_erp.dto.CompanyDetailsWithUserCountDto;
//import com.super_admin_erp.dto.GeneratePoItemViewDTO;
//import com.super_admin_erp.dto.GeneratePoProductViewDTO;
//import com.super_admin_erp.dto.GeneratePoRequestDto;
//import com.super_admin_erp.dto.GeneratePoTermViewDTO;
//import com.super_admin_erp.dto.GeneratePoViewDto;
//import com.super_admin_erp.dto.GeneratePoViewDto.ItemDTO;
//import com.super_admin_erp.helperUtil.NumberToWordsConverter;
//import com.super_admin_erp.model.AnalysisPo;
//import com.super_admin_erp.model.AnalysisPoAmc;
//import com.super_admin_erp.model.AnalysisPoProduct;
//import com.super_admin_erp.model.CompanyMaster;
//import com.super_admin_erp.model.GenerateAmcTerms;
//import com.super_admin_erp.model.Vendor;
//import com.super_admin_erp.model.GeneratePoProduct;
//import com.super_admin_erp.model.GenerateProductTerms;
//import com.super_admin_erp.model.Oem;
//import com.super_admin_erp.model.GeneratePo;
//import com.super_admin_erp.model.GeneratePoAmc;
//
//import com.super_admin_erp.model.PurchaseOrder;
//import com.super_admin_erp.model.UserCompany;
//import com.super_admin_erp.report.PoItemReportRow;
//import com.super_admin_erp.repository.VendorRepository;
//
//import io.jsonwebtoken.lang.Collections;
//import jakarta.transaction.Transactional;
//
//import com.super_admin_erp.repository.AnalysisPoAmcRepository;
//import com.super_admin_erp.repository.AnalysisPoProductRepository;
//import com.super_admin_erp.repository.AnalysisPoRepository;
//import com.super_admin_erp.repository.GenerateAmcTermRepository;
//import com.super_admin_erp.repository.GeneratePoAmcRepository;
//import com.super_admin_erp.repository.GeneratePoProductRepository;
//import com.super_admin_erp.repository.GeneratePoRepository;
//import com.super_admin_erp.repository.GenerateProductTermRepository;
//import com.super_admin_erp.repository.OemRepository;
//import com.super_admin_erp.repository.ProductItemLineBifurcationRepository;
//import com.super_admin_erp.repository.PurchaseOrderRepository;
//import com.super_admin_erp.repository.UserCompanyRepository;
//
//import net.sf.jasperreports.engine.JRDataSource;
//import net.sf.jasperreports.engine.JREmptyDataSource;
//import net.sf.jasperreports.engine.JRField;
//import net.sf.jasperreports.engine.JasperCompileManager;
//import net.sf.jasperreports.engine.JasperExportManager;
//import net.sf.jasperreports.engine.JasperFillManager;
//import net.sf.jasperreports.engine.JasperPrint;
//import net.sf.jasperreports.engine.JasperReport;
//import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
//import net.sf.jasperreports.engine.util.JRLoader;
//
//@Service
//public class GeneratePoServiceBackup {
//
//
//    @Autowired
//    private GeneratePoRepository generatePoRepo;
//    
//    @Autowired
//    private GeneratePoProductRepository generateItemRepo;
//
//    @Autowired
//    private GeneratePoAmcRepository generateItemAmcRepo;
//    
//    @Autowired
//    private GenerateProductTermRepository productTermRepo;
//    
//    @Autowired
//    private GenerateAmcTermRepository amcTermRepo;
//    
//    @Autowired
//    private ProductItemLineBifurcationRepository bifurcationRepo;
//    
//    @Autowired 
//    private VendorRepository vendorRepo;
//    
//    @Autowired
//    private PurchaseOrderRepository poOrderRepo;
//    
//	@Autowired
//	private OemRepository oemRepository;
//	
//	 @Autowired
//   private UserCompanyRepository userCompanyRepository;
//	 
//	 
//	 @Autowired
//	 private AnalysisPoProductRepository analysisPoProductRepository;
//	 @Autowired
//	 private AnalysisPoAmcRepository analysisPoAmcRepository;
//	 
//	 @Autowired
//	 private AnalysisPoRepository analysisPoRepository;
//
////    public GeneratePo saveOrder(GeneratePoRequestDto request) {
//	 @Transactional
//    	public String saveOrder(GeneratePoRequestDto request) {
//    	String poType=request.getPoType();
//    	GeneratePo po = new GeneratePo();
//    	
//        po.setVendorPoNumber(request.getVendorPoNumber());
//        
//        Vendor vendor = vendorRepo.findById(request.getVendorId())
//                .orElseThrow(() -> new RuntimeException("Vendor not found with id: " + request.getVendorId()));
//
//        po.setVendor(vendor);
//        
//        po.setVendorPoDate(request.getVendorPoDate());        
//        PurchaseOrder po_number=poOrderRepo.findByPoNumber(request.getPoNumber())
//        		.orElseThrow(()-> new RuntimeException("Purchase Order not found"+request.getPoNumber()));
//        
//        po.setPoNumber(po_number);
//        
//        po.setPoType(request.getPoType());
//        po.setNote(request.getNote());
//        
//        po.setTotal(request.getTotal());
//        po.setGst(request.getGst());
//        po.setGstAmount(request.getGstAmount());
//        po.setGrandTotal(request.getGrandTotal());
//        
//       System.out.println("Multi path"+(request.getMultiLocationPath()));
//       System.out.println("Specail path"+(request.getSpecialTermsPath()));
//       System.out.println("Cover leter path"+(request.getCoverLetterPath()));
//        po.setMultiLocationDeliveryPath(request.getMultiLocationPath());
//        po.setSpecialTermsPath(request.getSpecialTermsPath());
//        po.setCoverLetterPath(request.getCoverLetterPath());
//        
//       
//        		
//        if(poType.equalsIgnoreCase("Product"))
//        {
//        	String lastId = generateItemRepo.findLastProductItemId();
//		    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//		    AtomicInteger nextId = new AtomicInteger(startId);
//
//        	  List<GeneratePoProduct> items = new ArrayList<>();
//              for (GeneratePoRequestDto.ItemDTO dto : request.getItems()) {
//              	GeneratePoProduct   item = new GeneratePoProduct();
//              	 String newProductItemId = "GP" + nextId.getAndIncrement();
//              	 item.setItemId(newProductItemId);
//              	
//                  item.setPartNo(dto.getPartNo());
//                  item.setModelNo(dto.getModelNo());
//                  item.setDescription(dto.getDescription());
//                  item.setQty(dto.getQty());
//                  item.setUnitPrice(dto.getUnitPrice());
//                  item.setTotalPrice(dto.getTotalPrice());
//                  
//                  AnalysisPoProduct analysisProductItem = null;
//                  
//                  if (dto.getAnalysisItemId() != null) {
//                	  analysisProductItem = analysisPoProductRepository.findById(dto.getAnalysisItemId()).orElse(null);
//                  }
////                  analysisPoProductRepository.findBy
//                  item.setAnalysisProductItemId(analysisProductItem);
//                  Oem oemRegister = oemRepository.findById(dto.getOemId())
//                          .orElseThrow(() -> new RuntimeException("OEM not found with id: " + dto.getOemId()));
//
//                  item.setOem(oemRegister);
//                  
////                  AnalysisPoProduct aPoProduct=analysisPoProductRepository.findById(lastId)
//                 item.setGeneratePoProduct(po);
//                  items.add(item);
//              }
//
//              List<GenerateProductTerms> terms = new ArrayList<>();
//              for (GeneratePoRequestDto.TermDTO dto : request.getTerms()) {
//              	GenerateProductTerms term = new GenerateProductTerms();
//                  term.setTermName(dto.getTermName());
//                  term.setTermValue(dto.getTermValue());
//                  term.setGenerateProductTerms(po); 
//                  terms.add(term);
//              }
//
//              po.setItems(items);
//              po.setTerms(terms);
//        }
//        if(poType.equalsIgnoreCase("Service"))
//        {
//        	 String lastId = generateItemAmcRepo.findLastAmcItemId();
//			    int startId  = (lastId != null) ? Integer.parseInt(lastId.substring(2)) + 1 : 1;
//			    AtomicInteger nextId = new AtomicInteger(startId);
//
//        	List<GeneratePoAmc> items = new ArrayList<>();
//            for (GeneratePoRequestDto.ItemAmcDto dto : request.getItemsAmc()) {
//            	GeneratePoAmc   item = new GeneratePoAmc();
//            	
//            	 String newAmcItemId = "GS" + nextId.getAndIncrement();
//            	 item.setItemId(newAmcItemId);
//                item.setDescription(dto.getDescription());
//                item.setStartDate(dto.getStartDate());
//                item.setEndDate(dto.getEndDate());
//                
//                item.setQty(dto.getQty());
//                item.setUnitPrice(dto.getUnitPrice());
//                item.setTotalPrice(dto.getTotalPrice());
//                
//                AnalysisPoAmc analysisAmcItem = null;
//                
//                if (dto.getAnalysisAmcItemId() != null) {
//                	analysisAmcItem = analysisPoAmcRepository.findById(dto.getAnalysisAmcItemId()).orElse(null);
//                }
////                analysisPoProductRepository.findBy
//                item.setAnalysisAmcItemId(analysisAmcItem);
//                
//                Oem oemRegister = oemRepository.findById(dto.getOemId())
//                        .orElseThrow(() -> new RuntimeException("OEM not found with id: " + dto.getOemId()));
//
//                item.setOem(oemRegister);
//                item.setItemType(dto.getItemType());
//               item.setGeneratePoAmc(po);
//                items.add(item);
//            }
//
//            List<GenerateAmcTerms> terms = new ArrayList<>();
//            for (GeneratePoRequestDto.TermAmcDTO dto : request.getTermsAmc()) {
//            	GenerateAmcTerms term = new GenerateAmcTerms();
//                term.setTermName(dto.getTermName());
//                term.setTermValue(dto.getTermValue());
//                term.setGenerateAmcTerms(po); 
//                terms.add(term);
//            }
//
//            po.setItemsAmc(items);
//            po.setTermsAmc(terms);
//        }
//
//        GeneratePo saved = generatePoRepo.save(po);
//                
//        // ---- Update AnalysisPoProduct statuses ----
//        for (GeneratePoProduct gItem : saved.getItems()) {
////            AnalysisPoProduct analysisItem = gItem.getAnalysisProductItemId();
//            AnalysisPoProduct analysisItem = gItem.getAnalysisProductItemId();
//            System.out.println(" AnalysisPoProduct analysisItem = gItem.getAnalysisProductItemId();"+analysisItem);
//            
//            if (analysisItem != null) {
//                analysisItem.setGenStatus("C");
//                analysisPoProductRepository.save(analysisItem);
//
//                AnalysisPo parentAnalysis = analysisItem.getAnalysisPO();
//                if (parentAnalysis != null) {
//                    boolean allGenerated = parentAnalysis.getProducts()
//                            .stream()
//                            .allMatch(prod -> "C".equalsIgnoreCase(prod.getGenStatus()));
//                    boolean someGenerated = parentAnalysis.getProducts()
//                            .stream()
//                            .anyMatch(prod -> "C".equalsIgnoreCase(prod.getGenStatus()));
//
//                    if (allGenerated) {
//                        parentAnalysis.setGenStatus("C");
//                        po_number.setStatus("VPO C");
//                    } else if (someGenerated) {
//                        parentAnalysis.setGenStatus("S");
//                        po_number.setStatus("VPO S");
//                    } else {
//                        parentAnalysis.setGenStatus(null); // or leave unchanged
//                    }
//
//                    analysisPoRepository.save(parentAnalysis);
//                }
//            }
//        }
//        
//        
//        //        update statues ends here
//        
//        return saved.getVendorPoNumber();
//    }
//    
//    
//    
//    public List<Map<String, Object>> getAllVendorsNamesWithId() {
//        return generatePoRepo.findDistinctVendorsFromGeneratePo();
//    }
//    
////    
//    public Integer getNextSerialNumberOrignal() {
//    	String lastPoNumber = generatePoRepo.findLastSerialSeries();
//
//    	int nextNumber = 1;
//    	if (lastPoNumber != null && lastPoNumber.contains("-")) {
//    	    String[] parts = lastPoNumber.split("-");
//    	    String lastNumberPart = parts[parts.length - 1];
//    	    try {
//    	        nextNumber = Integer.parseInt(lastNumberPart) + 1;
//    	    } catch (NumberFormatException e) {
//    	        // fallback if parsing fails
//    	        nextNumber = 1;
//    	    }
//    	}
//    	// Pad with leading zeros (e.g., 001, 002, 010)
//    	String newNumberStr = String.format("%03d", nextNumber);
//
//    	// Then generate new vendor_po_number
//    	String newVendorPoNumber = "s1/VV1X/ORD-" + newNumberStr;
//    	
//    	return nextNumber;
//    }
//    public Integer getNextSerialNumber() {
//        String lastPoNumber = generatePoRepo.findLastSerialSeries();
//        int nextNumber = 1;
//
//        if (lastPoNumber != null) {
//            // Extract digits between ORD- and /
//            Pattern pattern = Pattern.compile("ORD-(\\d{3})/");
//            Matcher matcher = pattern.matcher(lastPoNumber);
//
//            if (matcher.find()) {
//                String lastNumberPart = matcher.group(1); // e.g., "002"
//                try {
//                    nextNumber = Integer.parseInt(lastNumberPart) + 1;
//                } catch (NumberFormatException e) {
//                    nextNumber = 1;
//                }
//            }
//        }
//
//        return nextNumber;
//    }
////   
////    
////    public List<GeneratePoProductViewDTO> getAllPurchaseOrders() {
////        List<GeneratePo> allOrders = generatePoRepo.findAll();
////
////        return allOrders.stream().map(order -> {
////            GeneratePoProductViewDTO dto = new GeneratePoProductViewDTO();
////            dto.setId(order.getVendorPoNumber());
////            dto.setDistributorName(order.getDistributorName());
////            dto.setGemPoNumber(order.getGemPo());
////            dto.setReferenceNo(order.getReferenceNo());
////            dto.setTotalAmount(order.getTotal());
////            dto.setGst(order.getGst());
////            dto.setGstAmount(order.getGstAmount());
////            dto.setGrandTotal(order.getGrandTotal());
////            dto.setNote(order.getNote());
////
////            // Convert items to DTOs
////            List<GeneratePoItemViewDTO> itemDTOs = itemRepo.findByPoProduct(order).stream().map(item -> {
////                return new GeneratePoItemViewDTO(
////                    item.getPartNo(),
////                    item.getDescription(),
////                    item.getQty(),
////                    item.getUnitPrice(),
////                    item.getTotalPrice()
////                );
////            }).collect(Collectors.toList());
////
////            // Convert terms to DTOs
////            List<GeneratePoTermViewDTO> termDTOs = termRepo.findByPoProduct(order).stream().map(term -> {
////                return new GeneratePoTermViewDTO(
////                    term.getTermName(),
////                    term.getTermValue()
////                );
////            }).collect(Collectors.toList());
////
////            dto.setItems(itemDTOs);
////            dto.setTerms(termDTOs);
////
////            return dto;
////        }).collect(Collectors.toList());
////    }
//    
//    
////    public List<GeneratePoViewDto> getAllPurchaseOrdersNew() {
////        List<GeneratePo> allOrders = generatePoRepo.findAll();
////
////        return allOrders.stream().map(order -> {
////        	GeneratePoViewDto dto = new GeneratePoViewDto();
////            dto.setVendorId(order.getVendor().getVendorId());
////            dto.setVendorName(order.getVendor().getName());
////            dto.setPoNumber(order.getPoNumber().getPoNumber());
////            dto.setVendorPoNumber(order.getVendorPoNumber());
////            dto.setGrandTotal(order.getGrandTotal());
////            dto.setGst(order.getGst());
////            dto.setGstAmount(order.getGstAmount());
////            dto.setGrandTotal(order.getGrandTotal());
////            dto.setNote(order.getNote());
////
////            // Convert items to DTOs
////            List<ItemDTO> itemDTOs = itemRepo.findByPoProduct(order).stream().map(item -> {
////                return new GeneratePoItemViewDTO(
////                    item.getPartNo(),
////                    item.getDescription(),
////                    item.getQty(),
////                    item.getUnitPrice(),
////                    item.getTotalPrice()
////                );
////            }).collect(Collectors.toList());
////
////            // Convert terms to DTOs
////            List<GeneratePoTermViewDTO> termDTOs = termRepo.findByPoProduct(order).stream().map(term -> {
////                return new GeneratePoTermViewDTO(
////                    term.getTermName(),
////                    term.getTermValue()
////                );
////            }).collect(Collectors.toList());
////
////            dto.setItems(itemDTOs);
////            dto.setTerms(termDTOs);
////
////            return dto;
////        }).collect(Collectors.toList());
////    }
//    
////    public List<GeneratePoViewDto> getAllPurchaseOrdersNew() {
////        List<GeneratePo> allOrders = generatePoRepo.findAll();
////
////        return allOrders.stream().map(order -> {
////            GeneratePoViewDto dto = new GeneratePoViewDto();
////
////            // Set top-level fields
////            dto.setVendorId(order.getVendor().getVendorId());
////            dto.setVendorName(order.getVendor().getName());
////            dto.setPoNumber(order.getPoNumber().getPoNumber());
////            dto.setVendorPoNumber(order.getVendorPoNumber());
////            dto.setVendorPoDate(order.getVendorPoDate());
////            dto.setPoType(order.getPoType());
////            dto.setNote(order.getNote());
////            dto.setTotal(order.getTotal());
////            dto.setGst(order.getGst());
////            dto.setGstAmount(order.getGstAmount());
////            dto.setGrandTotal(order.getGrandTotal());
////
////            dto.setMultiLocationPath(order.getMultiLocationDeliveryPath());
////            dto.setSpecialTermsPath(order.getSpecialTermsPath());
////            dto.setCoverLetterPath(order.getCoverLetterPath());
////
////            // Set Items
////            List<GeneratePoViewDto.ItemDTO> itemDTOs = generateItemRepo.findByPoProduct(order).stream().map(item -> {
////                GeneratePoViewDto.ItemDTO itemDto = new GeneratePoViewDto.ItemDTO();
////                itemDto.setPartNo(item.getPartNo());
////                itemDto.setModelNo(item.getModelNo());
////                itemDto.setDescription(item.getDescription());
////                itemDto.setQty(item.getQty());
////                itemDto.setUnitPrice(item.getUnitPrice());
////                itemDto.setTotalPrice(item.getTotalPrice());
////                itemDto.setItmeSno(item.getSno());
////                itemDto.setItemId(item.getItemId());
////                itemDto.setOemId(item.getOem() != null ? item.getOem().getId() : null);
////                itemDto.setItemType(item.getItemType());
////                return itemDto;
////            }).collect(Collectors.toList());
////            dto.setItems(itemDTOs);
////
////            // Set Terms
////            List<GeneratePoViewDto.TermDTO> termDTOs = productTermRepo.findByPoProduct(order).stream().map(term -> {
////                GeneratePoViewDto.TermDTO termDto = new GeneratePoViewDto.TermDTO();
////                termDto.setTermName(term.getTermName());
////                termDto.setTermValue(term.getTermValue());
////                return termDto;
////            }).collect(Collectors.toList());
////            dto.setTerms(termDTOs);
////
////            return dto;
////        }).collect(Collectors.toList());
////    }
//    
//    
//    
//    public List<GeneratePoViewDto> getAllPurchaseOrdersNew() {
//        List<GeneratePo> allOrders = generatePoRepo.findAll();
//
//        return allOrders.stream().map(order -> {
//            GeneratePoViewDto dto = new GeneratePoViewDto();
//
//            // Top-level PO details
//            dto.setVendorId(order.getVendor().getVendorId());
//            dto.setVendorName(order.getVendor().getName());
//            dto.setPoNumber(order.getPoNumber().getPoNumber());
//            dto.setVendorPoNumber(order.getVendorPoNumber());
//            dto.setVendorPoDate(order.getVendorPoDate());
//            dto.setPoType(order.getPoType());
//            dto.setNote(order.getNote());
//            dto.setTotal(order.getTotal());
//            dto.setGst(order.getGst());
//            dto.setGstAmount(order.getGstAmount());
//            dto.setGrandTotal(order.getGrandTotal());
//
//            dto.setMultiLocationPath(order.getMultiLocationDeliveryPath());
//            dto.setSpecialTermsPath(order.getSpecialTermsPath());
//            dto.setCoverLetterPath(order.getCoverLetterPath());
//
//            // 📦 Product Items
//            List<GeneratePoViewDto.ItemDTO> itemDTOs = Optional.ofNullable(order.getItems()).orElse(null).stream()
//                .map(item -> {
//                    GeneratePoViewDto.ItemDTO itemDto = new GeneratePoViewDto.ItemDTO();
//                    itemDto.setPartNo(item.getPartNo());
//                    itemDto.setModelNo(item.getModelNo());
//                    itemDto.setDescription(item.getDescription());
//                    itemDto.setQty(item.getQty());
//                    itemDto.setUnitPrice(item.getUnitPrice());
//                    itemDto.setTotalPrice(item.getTotalPrice());
////                    itemDto.setItmeSno(item.getSno());
////                    itemDto.setItemId(item.getItemId());
//                    itemDto.setOemId(item.getOem() != null ? item.getOem().getOemId() : null);
//                    itemDto.setItemType(item.getItemType());
//                    return itemDto;
//                })
//                .collect(Collectors.toList());
//            dto.setItems(itemDTOs);
//
//            // ⚙️ AMC Items
//            List<GeneratePoViewDto.ItemAmcDto> itemAmcDTOs = Optional.ofNullable(order.getItemsAmc()).orElse(null).stream()
//                .map(amc -> {
//                    GeneratePoViewDto.ItemAmcDto amcDto = new GeneratePoViewDto.ItemAmcDto();
//                    amcDto.setDescription(amc.getDescription());
//                    amcDto.setStartDate(amc.getStartDate());
//                    amcDto.setEndDate(amc.getEndDate());
//                    amcDto.setQty(amc.getQty());
//                    amcDto.setUnitPrice(amc.getUnitPrice());
//                    amcDto.setTotalPrice(amc.getTotalPrice());
//                    amcDto.setItemType(amc.getItemType());
//                    amcDto.setOemId(amc.getOem() != null ? amc.getOem().getOemId() : null);
//                    return amcDto;
//                })
//                .collect(Collectors.toList());
//            dto.setItemsAmc(itemAmcDTOs);
//
//            // 📄 Product Terms
//            List<GeneratePoViewDto.TermDTO> termDTOs = Optional.ofNullable(order.getTerms()).orElse(null).stream()
//                .map(term -> {
//                    GeneratePoViewDto.TermDTO termDto = new GeneratePoViewDto.TermDTO();
//                    termDto.setTermName(term.getTermName());
//                    termDto.setTermValue(term.getTermValue());
//                    return termDto;
//                })
//                .collect(Collectors.toList());
//            dto.setTerms(termDTOs);
//
//            // 📄 AMC Terms
//            List<GeneratePoViewDto.TermAmcDTO> termAmcDTOs = Optional.ofNullable(order.getTermsAmc()).orElse(null).stream()
//                .map(term -> {
//                    GeneratePoViewDto.TermAmcDTO termAmcDto = new GeneratePoViewDto.TermAmcDTO();
//                    termAmcDto.setTermName(term.getTermName());
//                    termAmcDto.setTermValue(term.getTermValue());
//                    return termAmcDto;
//                })
//                .collect(Collectors.toList());
//            dto.setTermsAmc(termAmcDTOs);
//
//            return dto;
//        }).collect(Collectors.toList());
//    }
//
////    
////    public List<AfterGeneratePoProductViewDTO> getAllPurchaseOrdersAfterPoGenerate() {
////        List<GeneratedPoProduct> allOrders = productRepo.findAll();
////
////        return allOrders.stream().map(order -> {
////        	AfterGeneratePoProductViewDTO dto = new AfterGeneratePoProductViewDTO();
////        	dto.setPoId(order.getId());
////            dto.setDistributorName(order.getDistributorName());
////            dto.setGemPoNumber(order.getGemPo());
////            dto.setReferenceNo(order.getReferenceNo());
////            dto.setTotalAmount(order.getTotal());
////            dto.setGst(order.getGst());
////            dto.setGstAmount(order.getGstAmount());
////            dto.setGrandTotal(order.getGrandTotal());
////            dto.setNote(order.getNote());
////            dto.setAddDateStatus(order.getAddDateStatus());
////            dto.setEddDateStatus(order.getEddDateStatus());
////            dto.setInspectionStatus(order.getInspectionStatus());
////            
////
////            // Convert items to DTOs
////            List<AfterGeneratePoItemViewDTO> itemDTOs = itemRepo.findByPoProduct(order).stream().map(item -> {
////                return new AfterGeneratePoItemViewDTO(
////                		item.getId(),
////                    item.getPartNo(),
////                    item.getDescription(),
////                    item.getQty(),
////                    item.getUnitPrice(),
////                    item.getTotalPrice(),
////                    item.getAddDate(),
////                    item.getEddDate(),
////                    item.getInspectionDate() ,
////                    item.getEddQty(),
////                    item.getAddQty()
////                );
////            }).collect(Collectors.toList());
////
////            // Convert terms to DTOs
////            List<GeneratePoTermViewDTO> termDTOs = termRepo.findByPoProduct(order).stream().map(term -> {
////                return new GeneratePoTermViewDTO(
////                    term.getTermName(),
////                    term.getTermValue()
////                );
////            }).collect(Collectors.toList());
////
////            dto.setItems(itemDTOs);
////            dto.setTerms(termDTOs);
////
////            return dto;
////        }).collect(Collectors.toList());
////    }
////    
////    
////    public List<AfterGeneratePoProductViewDTO> getAllPurchaseOrdersAfterPoGenerateIssuePoChallan() {
////        List<GeneratedPoProduct> allOrders = productRepo.findAll();
////
////        return allOrders.stream().map(order -> {
////        	AfterGeneratePoProductViewDTO dto = new AfterGeneratePoProductViewDTO();
////        	dto.setPoId(order.getId());
////            dto.setDistributorName(order.getDistributorName());
////            dto.setGemPoNumber(order.getGemPo());
////            dto.setReferenceNo(order.getReferenceNo());
////            dto.setTotalAmount(order.getTotal());
////            dto.setGst(order.getGst());
////            dto.setGstAmount(order.getGstAmount());
////            dto.setGrandTotal(order.getGrandTotal());
////            dto.setNote(order.getNote());
////            dto.setAddDateStatus(order.getAddDateStatus());
////            dto.setEddDateStatus(order.getEddDateStatus());
////            dto.setInspectionStatus(order.getInspectionStatus());
////            
////
////            // Convert items to DTOs
////            List<AfterGeneratePoItemViewDTO> itemDTOs = itemRepo.findByPoProduct(order).stream().map(item -> {
////                return new AfterGeneratePoItemViewDTO(
////                		item.getId(),
////                    item.getPartNo(),
////                    item.getDescription(),
////                    item.getQty(),
////                    item.getUnitPrice(),
////                    item.getTotalPrice(),
////                    item.getAddDate(),
////                    item.getEddDate(),
////                    item.getInspectionDate(),
////                    item.getEddQty(),
////                    item.getAddQty()
////                );
////            }).collect(Collectors.toList());
////            System.out.println("XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXxx");
////            itemDTOs.forEach(System.out::println);
////
////            // Convert terms to DTOs
////            List<GeneratePoTermViewDTO> termDTOs = termRepo.findByPoProduct(order).stream().map(term -> {
////                return new GeneratePoTermViewDTO(
////                    term.getTermName(),
////                    term.getTermValue()
////                );
////            }).collect(Collectors.toList());
////
////            dto.setItems(itemDTOs);
////            dto.setTerms(termDTOs);
////
////            return dto;
////        }).collect(Collectors.toList());
////    }
////    
////    
//    public GeneratePo saveupdateEdd(Map<String, Object> requestData) {
//        // Extract PO ID
////        Number poIdRaw = (Number) requestData.get("gemPoId");  // Expecting this field to be sent in request
////        Long gemPoId = poIdRaw != null ? poIdRaw.longValue() : null;
//
////        if (gemPoId == null) {
////            throw new RuntimeException("PO ID (gemPoId) is missing in request");
////        }
//
////        GeneratedPoProduct po = productRepo.findById(gemPoId).orElse(null);
//    	String referenceNo=""+requestData.get("referenceNo");
//    	String gemPo=""+requestData.get("gemPoNumber");
////        GeneratePo po = generatePoRepo.findByReferenceNoAndGemPo(referenceNo,gemPo).orElseThrow(() -> new RuntimeException("PO not found with ID: " + gemPo + " RefNo: " + referenceNo));;
//        GeneratePo po = generatePoRepo.findByVendorPoNumber(referenceNo);
//        if (po == null) {
//            throw new RuntimeException("PO not found with ID: " + "RefNO"+referenceNo);
//        }
//
//        // Update status fields
////        po.setAddDateStatus("");
////        po.setEddDateStatus("EDD date updated");
//
//        String eddStatus="Start";
//        Integer balanceEdds = (Integer) requestData.get("balanaceEdds");  
//        
//        if(balanceEdds==0)
//        {
//        	eddStatus="Completed";
//        }
////        po.setEddDateStatus(eddStatus);
//
//
//        // Extract and process item list
//        List<Map<String, Object>> items = (List<Map<String, Object>>) requestData.get("items");
//        if (items != null) {
//            for (Map<String, Object> item : items) {
//            	
////                Number itemIdRaw = (Number) item.get("itemId");
////                if (itemIdRaw == null) continue;
//
////               Number itemIdRaw = (Number) item.get("itemId");
//                
//                String itemId=(String) item.get("itemId");
//                
////                GeneratePoProduct poItem = generateItemRepo.findById(itemId).orElse(null);
//                GeneratePoProduct poItem = generateItemRepo.findById(itemId).orElse(null);
//
//                if (poItem != null) {
//                    // Parse and set date values
//                    String addDateStr = (String) item.get("addDate");
//                    String eddDateStr = (String) item.get("eddDate");
//                    
////                    System.out.println("EDd dates item wise value"+eddDateStr);
////                    if(eddDateStr==null)
////                    {
////                    	eddStatus="Partial";
////                    }
//                    
//                    String inspectionDateStr = (String) item.get("inspectionDate");
//                    Object eqtyObj = item.get("expectedQty");
//                    int eddQty = 0;
//
//                    if (eqtyObj instanceof Number) {
//                        eddQty = ((Number) eqtyObj).intValue();
//                    } else if (eqtyObj instanceof String) {
//                        try {
//                            eddQty = Integer.parseInt((String) eqtyObj);
//                        } catch (NumberFormatException e) {
//                            eddQty = 0; // fallback or log error
//                        }
//                    }
//                    // Optional: Date format parsing if coming as String
//                    poItem.setAddDate(parseDate(addDateStr));
//                    poItem.setEddDate(parseDate(eddDateStr));
////                    poItem.setInspectionDate(parseDate(inspectionDateStr));
//                    poItem.setEddQty(eddQty);
//                    
//                    
//                    int addQtyInDB = 0;
//                    if (poItem.getAddQty() != null) {
//                        addQtyInDB = poItem.getAddQty();
//                    } else {
//                        addQtyInDB = 0; // Or handle default value
//                    }
//                    
//                    poItem.setAddQty(addQtyInDB);
//                    
//                    
//                    
//                    generateItemRepo.save(poItem); // Save each item
//                }
//            }
//        }
//       
//
//        return generatePoRepo.save(po); // Save PO with updated status fields only
//    }
////    
////
////   
////    
////	
////	public GeneratedPoProduct saveupdateAdd(String jsonData, MultipartFile invoiceFile, MultipartFile billFile) {
////	    ObjectMapper mapper = new ObjectMapper();
////	    Map<String, Object> requestData;
////	    try {
////	        requestData = mapper.readValue(jsonData, new TypeReference<>() {});
////	    } catch (IOException e) {
////	        throw new RuntimeException("Invalid JSON data");
////	    }
////
////	    // 1. Extract PO ID
////	    Long gemPoId = ((Number) requestData.get("gemPoId")).longValue();
////	    GeneratedPoProduct po = productRepo.findById(gemPoId)
////	            .orElseThrow(() -> new RuntimeException("PO not found with ID: " + gemPoId));
////
////	    // 2. Update Add Status
////	    po.setAddDateStatus("Add date updated");
////
////	    // 3. Save PDFs and update path fields
////	    String invoicePath = saveFile(invoiceFile, "invoice");
////	    String billPath = saveFile(billFile, "bill");
////
////	    if (invoicePath != null) po.setInvoicePath(invoicePath);
////	    if (billPath != null) po.setBillPath(billPath);
////
////	    
////	    /* ---------- NEW helper ---------- */
////	    Function<String,String> clean = s -> (s == null || s.isBlank()) ? null : s.trim();
////
////	    if (invoicePath != null) {
////	        String existing = clean.apply(po.getInvoicePath());
////	        po.setInvoicePath(existing == null ? invoicePath              // nothing saved before
////	                                           : existing + "," + invoicePath); // append
////	    }
////
////	    if (billPath != null) {
////	        String existing = clean.apply(po.getBillPath());
////	        po.setBillPath(existing == null ? billPath
////	                                        : existing + "," + billPath);
////	    }
////	    /* ---------- helper ends ---------- */
////	    
////	    
////	    
////	    // 4. Update Item Dates
////	    List<Map<String, Object>> items = (List<Map<String, Object>>) requestData.get("items");
////	    for (Map<String, Object> item : items) {
////	        Long itemId = ((Number) item.get("itemId")).longValue();
////	        GeneratePoItem poItem = itemRepo.findById(itemId).orElse(null);
////	        if (poItem != null) {
////	            poItem.setAddDate(parseDate((String) item.get("addDate")));
////
////
////	            Object addqtyObj = item.get("addQty");
////                int addQty = 0;
////
////                if (addqtyObj instanceof Number) {
////                    addQty = ((Number) addqtyObj).intValue();
////                } else if (addqtyObj instanceof String) {
////                    try {
////                        addQty = Integer.parseInt((String) addqtyObj);
////                    } catch (NumberFormatException e) {
////                        addQty = 0; // fallback or log error
////                    }
////                }
////                // Optional: Date format parsing if coming as String
////                
////                poItem.setAddQty(addQty);
////	            
////	            
////	            itemRepo.save(poItem);
////	        }
////	    }
////
////	    return productRepo.save(po);
////	}
////
////	 private final String UPLOAD_DIR = "/home/agray/Desktop/tempUploads/";
//////	 private final String UPLOAD_DIR = "C:/tempUploads/";
////	 
////	private String saveFile(MultipartFile file, String type) {
////	    if (file == null || file.isEmpty()) return null;
////
////	    try {
////	        File dir = new File(UPLOAD_DIR);
////	        if (!dir.exists()) dir.mkdirs();
////
////	        String filename = System.currentTimeMillis() + "_" + type + "_" + file.getOriginalFilename();
////	        Path path = Paths.get(UPLOAD_DIR + filename);
////	        Files.write(path, file.getBytes());
////
////	        // Return relative path to be stored in DB
////	        return UPLOAD_DIR + filename;
////
////	    } catch (IOException e) {
////	        throw new RuntimeException("File upload failed: " + e.getMessage());
////	    }
////	}
////	
////    
////    
// // Utility method to convert string to java.sql.Date
//    private Date parseDate(String dateStr) {
//        try {
//            if (dateStr == null || dateStr.isEmpty()) return null;
//            java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
//            return new java.sql.Date(sdf.parse(dateStr).getTime());
//        } catch (Exception e) {
//            System.out.println("Date parsing failed for: " + dateStr);
//            return null;
//        }
//    }
//// 
////    
//////    public byte[] generatePurchaseOrderPdf1(GeneratedPoProduct savedPo) {
//////        try {
//////            // Load and compile .jrxml file
////////            InputStream reportStream = getClass().getResourceAsStream("/reports/purchase_order.jrxml");
//////            InputStream reportStream = getClass().getResourceAsStream("/reports/Purhchase_order.jasper");
//////            if (reportStream == null) {
//////                throw new RuntimeException("Could not load /reports/purchase_order.jrxml file not getting");
//////            }
//////
//////            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);
//////
//////            // Prepare report parameters
//////            Map<String, Object> parameters = new HashMap<>();
////////            parameters.put("poNumber", savedPo.getGemPo()());
//////            parameters.put("referenceNo", savedPo.getReferenceNo());
//////          parameters.put("parameter1", savedPo.getReferenceNo());
////////          parameters.put("distributorName", po.getDistributorName());
//////          parameters.put("parameter2", savedPo.getDistributorName());
////////          parameters.put("gemPoNumber", po.getGemPo());
//////          parameters.put("parameter3", savedPo.getGemPo());
////////          parameters.put("totalAmount", po.getTotal());
//////          parameters.put("parameter4", savedPo.getTotal());
////////          parameters.put("gst", po.getGst());
//////          parameters.put("parameter5", savedPo.getGst());
////////          parameters.put("gstAmount", po.getGstAmount());
//////          parameters.put("parameter6", savedPo.getGstAmount());
////////          parameters.put("grandTotal", po.getGrandTotal());
//////          parameters.put("parameter7", savedPo.getGrandTotal());
////////          parameters.put("note", po.getNote());
//////          parameters.put("parameter8", savedPo.getNote());
//////            // Add other fields as needed...
//////
//////            // Convert item list into JRDataSource
//////            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(savedPo.getItems());
//////
//////            // Fill report
//////            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
//////
//////            // Export to PDF
//////            return JasperExportManager.exportReportToPdf(jasperPrint);
//////
//////        } catch (Exception e) {
//////            throw new RuntimeException("Error generating PDF: " + e.getMessage(), e);
//////        }
//////    }
////    
////    
////    
////   
////    
////    @Autowired
////    private DistributorRegisterRepository distributorRegisterRepository;
////    
//    public byte[] generatePurchaseOrderPdf(GeneratePo savedPo) {
//        try {
//            // ✅ Correct way to load a compiled .jasper file
//            InputStream reportStream = getClass().getResourceAsStream("/reports/Purchase_Order.jasper");
//            if (reportStream == null) {
//                throw new RuntimeException("Could not load /reports/purchase_order.jasper");
//            }
//
//            JasperReport jasperReport = (JasperReport) JRLoader.loadObject(reportStream);
//
//            // Fill parameters and datasource
//            Map<String, Object> parameters = new HashMap<>();
//          
//            parameters.put("parameter3", ""+savedPo.getVendorPoNumber());
//            parameters.put("parameter4", ""+savedPo.getVendorPoDate());
////            parameters.put("parameter5", ""+savedPo.getPoNumber().getCustomer().getCustomerGstin());
//            parameters.put("parameter6", "");
//          
//            parameters.put("parameter7", savedPo.getVendor().getName());
//            parameters.put("parameter8", savedPo.getVendor().getAddress1()+" , "+savedPo.getVendor().getAddress2());
//            parameters.put("parameter9", savedPo.getVendor().getState()+" , "+savedPo.getVendor().getDistrict());
//            
//            
//            parameters.put("parameter10", savedPo.getTotal());//            parameters.put("totalAmount", po.getTotal());
//            parameters.put("parameter11", savedPo.getGst()+"%");
//            parameters.put("parameter12", savedPo.getGrandTotal());
//            
//            String grandTotalInWords = NumberToWordsConverter.convertAmount(savedPo.getGrandTotal());
//            parameters.put("parameter13", grandTotalInWords);
// 
//            	
//            
////            ======
////            		
////            List<GenerateProductTerms> a1=savedPo.getTerms();
////            
////            for (int i = 0; i < a1.size(); i++) {
////                parameters.put("parameter" + (53 + (i)), a1.get(i).getTermName()); // or getNote() or getValue()
////                parameters.put("parameter" + (53 + (i+4)), a1.get(i).getTermValue());
////                // or getNote() or getValue()
////                System.out.println("paramter right side "+(53 + (i+1)));
////                System.out.println("paramter left side "+(53 + (i+5)));
////                
////                
////            }
//            List<GenerateProductTerms> terms = savedPo.getTerms();
//
//            for (int i = 0; i < terms.size() && i < 4; i++) {  // 4 rows = 8 params
//                GenerateProductTerms term = terms.get(i);
//
//                int baseParam = 14 + (i * 2);  // 14-15, 16-17, 18-19, 20-21
//
//                String name = (term.getTermName() != null) ? term.getTermName() : "";
//                String value = (term.getTermValue() != null) ? term.getTermValue() : "";
//
//                parameters.put("parameter" + baseParam, name);
//                parameters.put("parameter" + (baseParam + 1), value);
//            }
//            
//         // 🔹 In case there are fewer than 4 terms, make sure to fill remaining slots with ""
//            for (int i = terms.size(); i < 4; i++) {
//                int baseParam = 14 + (i * 2);
//                parameters.put("parameter" + baseParam, "");
//                parameters.put("parameter" + (baseParam + 1), "");
//            }
//
//            
//            List<UserCompany> companies = userCompanyRepository.findAll();
//    	    for (UserCompany company : companies) {
//    	        String companyIdAsString = String.valueOf(company.getId());
//
//    	      
//    	        String logoBase64 = null;
//    	        if (company.getLogo() != null) {
//    	            logoBase64 = Base64.getEncoder().encodeToString(company.getLogo());
//    	        }
//    	    
//
//            
//            parameters.put("parameter1", company.getCompanyName());
//            parameters.put("parameter22", company.getCompanyName());
////            parameters.put("parameter2", company.getCorporateOfficeAdd1()+","+company.getCorporateOfficeAdd2()
////            +","+company.getCorporateOfficeDistrict()+"-"+company.getCorporateOfficePincode());
////            parameters.put("parameter3", company.getCorporateOfficeAdd2());
////            parameters.put("parameter4", company.getCorporateOfficeDistrict()+"-"+company.getCorporateOfficePincode());
////            parameters.put("parameter5", company.getEmail());
//            parameters.put("parameter5", company.getGstin());
//            
//            
//
//            
//       
//            
//            byte[] logoBytes = company.getLogo();           // BYTEA -> byte[]
//            if (logoBytes != null && logoBytes.length > 0) {
//                parameters.put("logo", new ByteArrayInputStream(logoBytes));
//            }                             
//            
//            
//            
//           
//            
//    	    }
//
//    	    for (JRField field : jasperReport.getFields()) {
//    	        System.out.println("Expected field: " + field.getName());
//    	    }
//    	    
//    	    // ── 3. TABLE LINES (bean collection datasource) ─────────────────────
//            List<PoItemReportRow> rows = toReportRows(savedPo.getItems());
//            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(rows);
//            
//            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
//            return JasperExportManager.exportReportToPdf(jasperPrint);
//            
////            JRBeanCollectionDataSource dataSource = new JRBeanCollectionDataSource(savedPo.getItems());
////
////            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, dataSource);
////
////            return JasperExportManager.exportReportToPdf(jasperPrint);
//
//        } catch (Exception e) {
//            throw new RuntimeException("Error generating PDF: " + e.getMessage(), e);
//        }
//    }
////     
////    
//    /** Convert entity list → DTO list Jasper expects. */
//    private static List<PoItemReportRow> toReportRows(List<GeneratePoProduct> items) {
//
//        AtomicInteger sn = new AtomicInteger(1);
//
//        return items.stream().map(item -> {
//            PoItemReportRow row = new PoItemReportRow();
//            row.setField1(String.valueOf(sn.getAndIncrement()));     // serial
//            row.setField6(item.getPartNo());
//            row.setField2(item.getDescription());
//            row.setField3(""+item.getQty());
//            row.setField4(""+item.getUnitPrice());
//            row.setField5(""+item.getTotalPrice());
////            row.setField7(fmt(item.getAddDate()));
////            row.setField8(fmt(item.getEddDate()));
////            row.setField9(fmt(item.getInspectionDate()));
//            return row;
//        }).collect(Collectors.toList());
//    }
////    
////    private static final DateTimeFormatter DATE_FMT =
////            DateTimeFormatter.ofPattern("dd-MM-yyyy");
////
////    /** Formats java.util.Date → "" or "dd-MM-yyyy". */
////    private static String fmt(java.util.Date d) {
////        if (d == null) return "";
////        return d.toInstant()
////                .atZone(ZoneId.systemDefault())
////                .toLocalDate()
////                .format(DATE_FMT);
////    }
////    
////    
////    
////    
////    
////    
//    public byte[] buildMergedPoPdf(GeneratePo po) {
//
//        try {
//            /* --- 1. generate the main PO document in‑memory --- */
//            byte[] mainPdfBytes = generatePurchaseOrderPdf(po);   // you already have this
//
////            /* --- 2. collect all other existing PDFs --- */
////            List<String> extraPaths = List.of(
////                po.getMultiLocationDeliveryPath(),
////                po.getSpecialTermsPath(),
////                po.getCoverLetterPath()
////            );
//            
//
//            // 2. Collect all valid extra paths (skip nulls)
//            List<String> extraPaths = new ArrayList<>();
//            if (po.getMultiLocationDeliveryPath() != null) {
//                extraPaths.add(po.getMultiLocationDeliveryPath());
//            }
//            if (po.getSpecialTermsPath() != null) {
//                extraPaths.add(po.getSpecialTermsPath());
//            }
//            if (po.getCoverLetterPath() != null) {
//                extraPaths.add(po.getCoverLetterPath());
//            }
//
//            /* --- 3. merge --- */
//            ByteArrayOutputStream mergedOut = new ByteArrayOutputStream();
//
//            PDFMergerUtility merger = new PDFMergerUtility();
//            merger.setDestinationStream(mergedOut);
//
//            // main PO comes from memory
//            merger.addSource(new ByteArrayInputStream(mainPdfBytes));
//
//            // each upload comes from disk (skip null / missing files)
//            for (String p : extraPaths) {
//                if (p != null && Files.exists(Path.of(p))) {
//                    merger.addSource(Path.of(p).toFile());
//                }
//            }
//
//            merger.mergeDocuments(MemoryUsageSetting.setupMainMemoryOnly());
//            return mergedOut.toByteArray();
//
//        } catch (IOException e) {
//            throw new RuntimeException("Error merging PDFs: " + e.getMessage(), e);
//        }
//    }
////    
//} 
//     
//    
//    
//
