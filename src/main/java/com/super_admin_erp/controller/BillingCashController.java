package com.super_admin_erp.controller;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.config.DatabaseContextHolder;
import com.super_admin_erp.config.FilePathConstants;
import com.super_admin_erp.dto.BillingCashRequestDTO;
import com.super_admin_erp.model.BillingCash;
import com.super_admin_erp.model.BillingCashItem;
import com.super_admin_erp.model.BillingCashLineItem;
import com.super_admin_erp.model.CustomerMaster;
import com.super_admin_erp.model.CustomerOfficeMaster;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.BillingCashItemRepository;
import com.super_admin_erp.repository.BillingCashLineItemRepository;
import com.super_admin_erp.repository.BillingCashRepository;
import com.super_admin_erp.repository.CustomerMasterRepository;
import com.super_admin_erp.repository.CustomerOfficeMasterRepository;
import com.super_admin_erp.service.BillingCashService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/billing-cash-sale")
public class BillingCashController extends BaseController {

    @Autowired
    private DataSourceConfig dataSourceConfig;

    @Autowired
    private BillingCashRepository billingCashRepository;

    @Autowired
    private BillingCashItemRepository billingCashItemRepository;

    @Autowired
    private CustomerMasterRepository customerMasterRepository;

    @Autowired
    private CustomerOfficeMasterRepository customerOfficeMasterRepository;
    
    @Autowired
    private BillingCashLineItemRepository billingCashLineItemRepository;

    @Autowired
    private BillingCashService billingCashService;

    @Autowired
    private AccountsRepository accountsRepository;

    @PostMapping(value = "/save-all", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> saveFullBillingCash(
            @RequestPart("data") BillingCashRequestDTO dto,
            @RequestPart(name = "invoiceFile", required = false) MultipartFile invoiceFile,
            HttpServletRequest requesthttp
    ) throws IOException {

        // ================= TENANT CONTEXT =================
        setDatabaseContextFromHeader(requesthttp);
        String dbName = requesthttp.getHeader("X-DB-Name");
        dataSourceConfig.registerNewDataSource(dbName);
        DatabaseContextHolder.setCurrentDb(dbName);

        // ================= BASIC VALIDATION =================
        if (dto.getVoucherNumber() == null || dto.getVoucherNumber().isBlank()) {
            return ResponseEntity.badRequest().body("voucherNumber is missing");
        }
        if (dto.getCustomerId() == null || dto.getCustomerId().isBlank()) {
            return ResponseEntity.badRequest().body("customerId is missing");
        }
        if (dto.getCustomerOfficeId() == null || dto.getCustomerOfficeId().isBlank()) {
            return ResponseEntity.badRequest().body("customerOfficeId is missing");
        }

        // ================= DUPLICATE VOUCHER CHECK =================
        if (billingCashRepository.existsById(dto.getVoucherNumber())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Voucher Number already exists");
        }

        // ================= BUILD HEADER =================
        BillingCash bill = new BillingCash();
        bill.setVoucherNo(dto.getVoucherNumber());
        bill.setInvoiceDate(dto.getInvoiceDate());
        bill.setParticulars(dto.getParticulars());

        CustomerMaster customer = customerMasterRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found: " + dto.getCustomerId()));
        bill.setCustomerId(customer);

        CustomerOfficeMaster office = customerOfficeMasterRepository.findById(dto.getCustomerOfficeId())
                .orElseThrow(() -> new RuntimeException("Customer Office not found: " + dto.getCustomerOfficeId()));
        bill.setCustomerOfficeId(office);

        bill.setTotalTaxableAmt(dto.getTotalTaxableValue());
        bill.setTotalTax(dto.getTotalTaxes());
        bill.setTotalAmtWithTax(dto.getTotAmtWithTaxes());
        bill.setTotalIgst(dto.getTotalIgstValue());
        bill.setTotalCgst(dto.getTotalCgstValue());
        bill.setTotalSgst(dto.getTotalSgstValue());

        // ================= FILE UPLOAD =================
        if (invoiceFile != null && !invoiceFile.isEmpty()) {
            bill.setBillPath(storeFile(invoiceFile));
        }

        // ================= LINE ITEM ID SEQUENCE (LI1, LI2, ...) =================
        String lastLineId = billingCashLineItemRepository.findLastBillingCashLineItemId();
        int startLineId = (lastLineId != null && lastLineId.startsWith("LI"))
                ? Integer.parseInt(lastLineId.substring(2)) + 1
                : 1;
        AtomicInteger nextLineId = new AtomicInteger(startLineId);

        // ================= ADD LINE ITEMS (CASCADE SAVE) =================
        if (dto.getLineItems() != null && !dto.getLineItems().isEmpty()) {
            for (BillingCashRequestDTO.BillingCashLineItemDTO liDto : dto.getLineItems()) {

                if (liDto.getDescription() == null || liDto.getDescription().isBlank()) continue;
                if (liDto.getQuantity() == null || liDto.getQuantity() <= 0) continue;

                BillingCashLineItem lineItem = new BillingCashLineItem();
                lineItem.setLineItemId("LI" + nextLineId.getAndIncrement());
                lineItem.setDescription(liDto.getDescription().trim());
                lineItem.setQuantity(liDto.getQuantity());

                lineItem.setBillingCash(bill);
                bill.getLineItems().add(lineItem);
            }
        }

        // ================= TAX ITEM ID SEQUENCE (VC1, VC2, ...) =================
        String lastTaxId = billingCashItemRepository.findLastBillingCashItemId();
        int startTaxId = (lastTaxId != null && lastTaxId.startsWith("VC"))
                ? Integer.parseInt(lastTaxId.substring(2)) + 1
                : 1;
        AtomicInteger nextTaxId = new AtomicInteger(startTaxId);

        // ================= ADD TAX ITEMS (CASCADE SAVE) =================
        if (dto.getItems() != null && !dto.getItems().isEmpty()) {
            for (BillingCashRequestDTO.BillingCashItemDTO itemDto : dto.getItems()) {

                if (itemDto.getTaxableValue() == null || itemDto.getTaxableValue() <= 0) continue;

                BillingCashItem item = new BillingCashItem();
                item.setItemId("VC" + nextTaxId.getAndIncrement());

                item.setTaxPer(itemDto.getRate());
                item.setTaxableValue(itemDto.getTaxableValue());
                item.setIgst(itemDto.getIgst());
                item.setCgst(itemDto.getCgst());
                item.setSgst(itemDto.getSgst());
                item.setTotalTax(itemDto.getTotalTax());
                item.setTotalAmtWithTax(itemDto.getTotalTaxAndAmount());
                item.setTaxType(itemDto.getTaxType());
                item.setTaxMode(itemDto.getTaxMode());

                item.setBillingCash(bill);
                bill.getItems().add(item);
            }
        }

        // ================= SAVE ONCE =================
        BillingCash savedBill = billingCashRepository.save(bill);

        return ResponseEntity.ok("Cash Sale Invoice saved successfully: " + savedBill.getVoucherNo());
    }

    private String storeFile(MultipartFile file) throws IOException {
        try {
            File dir = new File(FilePathConstants.BILLING_DIR);
            if (!dir.exists()) dir.mkdirs();

            String filename = System.currentTimeMillis() + "__" + file.getOriginalFilename();
            Path path = Paths.get(FilePathConstants.BILLING_DIR + filename);
            Files.write(path, file.getBytes());

            return FilePathConstants.BILLING_DIR + filename;
        } catch (IOException e) {
            throw new RuntimeException("File upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/get-all")
    public ResponseEntity<?> getAllBillingCash(HttpServletRequest requestHttp) {
        setDatabaseContextFromHeader(requestHttp);
        dataSourceConfig.registerNewDataSource(requestHttp.getHeader("X-DB-Name"));
        DatabaseContextHolder.setCurrentDb(requestHttp.getHeader("X-DB-Name"));

        List<BillingCash> bills = billingCashRepository.findAll();
        return ResponseEntity.ok(bills);
    }

//    @GetMapping("/get-edit-invoice-bill")
//    public ResponseEntity<?> getEditInvoice(
//            @RequestParam String voucherNo,
//            HttpServletRequest request) {
//
//        setDatabaseContextFromHeader(request);
//
//        // optional lock (requires existsByBillingCash_VoucherNo in AccountsRepository)
//        if (accountsRepository.existsByBillingCash_VoucherNo(voucherNo)) {
//            return ResponseEntity
//                    .status(HttpStatus.CONFLICT)
//                    .body("Invoice locked — payment already received");
//        }
//
//        BillingCash bill = billingCashRepository.findById(voucherNo)
//                .orElseThrow(() -> new RuntimeException("Invoice not found"));
//
//        return ResponseEntity.ok(bill);
//    }
//
//    @DeleteMapping("/delete-invoice-bill")
//    public ResponseEntity<?> deleteInvoice(
//            @RequestParam String voucherNo,
//            HttpServletRequest request) {
//
//        setDatabaseContextFromHeader(request);
//
//        // optional lock (requires existsByBillingCash_VoucherNo in AccountsRepository)
//        if (accountsRepository.existsByBillingCash_VoucherNo(voucherNo)) {
//            return ResponseEntity
//                    .status(HttpStatus.CONFLICT)
//                    .body("Cannot delete — payment exists");
//        }
//
//        billingCashRepository.deleteById(voucherNo);
//        return ResponseEntity.ok("Invoice deleted");
//    }
//
//    @PutMapping(value = "/update-invoice-bill", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
//    public ResponseEntity<?> updateInvoiceBill(
//            @RequestPart("data") String data,
//            @RequestPart(value = "invoiceFile", required = false) MultipartFile invoiceFile,
//            HttpServletRequest request) {
//
//        try {
//            // ================= TENANT CONTEXT =================
//            setDatabaseContextFromHeader(request);
//            String dbName = request.getHeader("X-DB-Name");
//
//            dataSourceConfig.registerNewDataSource(dbName);
//            DatabaseContextHolder.setCurrentDb(dbName);
//
//            if (data == null || data.isBlank()) {
//                return ResponseEntity.badRequest().body("Request payload missing");
//            }
//
//            // JSON -> DTO
//            ObjectMapper mapper = new ObjectMapper();
//            mapper.findAndRegisterModules();
//
//            BillingCashRequestDTO dto =
//                    mapper.readValue(data, BillingCashRequestDTO.class);
//
//            // service update
//            billingCashService.updateInvoice(dto, invoiceFile);
//
//            return ResponseEntity.ok("Invoice updated successfully");
//        }
//        catch (IllegalStateException ex) {
//            return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
//        }
//        catch (JsonProcessingException ex) {
//            ex.printStackTrace();
//            return ResponseEntity.badRequest().body("Invalid invoice data format");
//        }
//        catch (IOException ex) {
//            ex.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("File processing failed");
//        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
//                    .body("Update failed");
//        }
//    }
}