package com.super_admin_erp.service;

import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.dto.BillingCashRequestDTO;
import com.super_admin_erp.model.BillingCash;
import com.super_admin_erp.model.BillingCashItem;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.BillingCashRepository;

import jakarta.transaction.Transactional;

@Service
public class BillingCashService {

    @Autowired
    private BillingCashRepository billingCashRepository;

    @Autowired
    private AccountsRepository accountsRepository;

    // list by customer (with items)
    public List<BillingCash> getBillingCashDataByCustomerId(String customerId) {
        return billingCashRepository.findByCustomerId(customerId);
    }

    // list by office (with items)
    public List<BillingCash> getBillingCashDataByOfficeId(String officeId) {
        return billingCashRepository.findByCustomerOfficeId(officeId);
    }

    public BillingCash getBillingDetailsByVoucher(String voucherNo) {
        return billingCashRepository.findByVoucherNo(voucherNo);
    }

    @Transactional
    public void deleteInvoiceBill(String voucherNo) {
        BillingCash existing = billingCashRepository.findById(voucherNo)
                .orElseThrow(() -> new RuntimeException(
                        "Invoice Bill not found with invoice no: " + voucherNo));
        billingCashRepository.delete(existing);
    }

//    @Transactional
//    public void updateInvoice(BillingCashRequestDTO dto,
//                              MultipartFile file) throws Exception {
//
//        // ================= PAYMENT LOCK =================
//        // IMPORTANT: you must create a similar exists-check method in AccountsRepository
//        // e.g. boolean existsByBillingCash_VoucherNo(String voucherNo);
//        boolean paymentExists =
//                accountsRepository.existsByBillingCash_VoucherNo(dto.getVoucherNumber());
//
//        if (paymentExists) {
//            throw new IllegalStateException("Payment already received for this voucher");
//        }
//
//        // ================= FETCH EXISTING =================
//        BillingCash billingCash = billingCashRepository
//                .findById(dto.getVoucherNumber())
//                .orElseThrow(() -> new RuntimeException("Invoice not found"));
//
//        // ================= UPDATE HEADER =================
//        billingCash.setInvoiceDate(dto.getInvoiceDate());
//        billingCash.setParticulars(dto.getParticulars());
//
//        billingCash.setTotalTaxableAmt(dto.getTotalTaxableValue());
//        billingCash.setTotalTax(dto.getTotalTaxes());
//        billingCash.setTotalAmtWithTax(dto.getTotAmtWithTaxes());
//        billingCash.setTotalIgst(dto.getTotalIgstValue());
//        billingCash.setTotalCgst(dto.getTotalCgstValue());
//        billingCash.setTotalSgst(dto.getTotalSgstValue());
//
//        // If your DTO carries customerId + officeId and you want to allow updating them:
//        // billingCash.setCustomerId(dto.getCustomerId());
//        // billingCash.setCustomerOfficeId(dto.getCustomerOfficeId());
//
//        // ================= FILE UPDATE =================
//        if (file != null && !file.isEmpty()) {
//            String uploadDir = "/home/agray/Desktop/tempUploads/BillingCash/";
//            String newPath = uploadDir + System.currentTimeMillis()
//                    + "__" + file.getOriginalFilename();
//
//            file.transferTo(new File(newPath));
//            billingCash.setBillPath(newPath);
//        }
//
//        // ================= REPLACE CHILD ITEMS =================
//        billingCash.getItems().clear(); // orphanRemoval deletes old rows
//
//        AtomicInteger counter = new AtomicInteger(1);
//
//        dto.getItems().forEach(itemDto -> {
//
//            BillingCashItem item = new BillingCashItem();
//
//            item.setItemId("VC" + System.currentTimeMillis()
//                    + counter.getAndIncrement());
//
//            item.setTaxPer(itemDto.getRate());
//            item.setTaxableValue(itemDto.getTaxableValue());
//            item.setIgst(itemDto.getIgst());
//            item.setCgst(itemDto.getCgst());
//            item.setSgst(itemDto.getSgst());
//            item.setTotalTax(itemDto.getTotalTax());
//            item.setTotalAmtWithTax(itemDto.getTotalTaxAndAmount());
//            item.setTaxType(itemDto.getTaxType());
//            item.setTaxMode(itemDto.getTaxMode());
//
//            item.setBillingCash(billingCash);
//            billingCash.getItems().add(item);
//        });
//
//        // ================= SAVE =================
//        billingCashRepository.save(billingCash);
//    }
}