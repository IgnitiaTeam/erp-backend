package com.super_admin_erp.service;

import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.dto.BillingPoRequestDTO;
import com.super_admin_erp.model.BillingPo;
import com.super_admin_erp.model.BillingPoItem;
import com.super_admin_erp.repository.AccountsRepository;
import com.super_admin_erp.repository.BillingPoRepository;

import jakarta.transaction.Transactional;

@Service
public class BillingPoService {

	@Autowired
    private BillingPoRepository billingPoRepository;

    public List<BillingPo> getBillingPoDataByPoNumber(String poNumber) {
        return billingPoRepository.findByPoNumber(poNumber);
    }
    
    
    @Transactional
	public void deleteInvoiceBill(String voucherNo) {
	    BillingPo existing = billingPoRepository.findById(voucherNo)
	            .orElseThrow(() -> new RuntimeException("Invoice Bill  not found with invoice no: " + voucherNo));
	    billingPoRepository.delete(existing);
	}
    
    public BillingPo getBillingDetailsByVoucher(String voucherNo) {
        return billingPoRepository.findByVoucherNo(voucherNo);
    }
    
    
    @Autowired
    private AccountsRepository accountsRepository;
    
    @Transactional
    public void updateInvoice(BillingPoRequestDTO dto,
                              MultipartFile file) throws Exception {

        // ================= PAYMENT LOCK =================
        boolean paymentExists =
                accountsRepository.existsByBillingPo_VoucherNo(dto.getVoucherNumber());

        if (paymentExists) {
            throw new IllegalStateException(
                    "Payment already received for this voucher");
        }

        // ================= FETCH EXISTING =================
        BillingPo billingPo = billingPoRepository
                .findById(dto.getVoucherNumber())
                .orElseThrow(() ->
                        new RuntimeException("Invoice not found"));

        // ================= UPDATE HEADER =================
        billingPo.setInvoiceDate(dto.getInvoiceDate());
        billingPo.setParticulars(dto.getParticulars());
        billingPo.setTotalTaxableAmt(dto.getTotalTaxableValue());
        billingPo.setTotalTax(dto.getTotalTaxes());
        billingPo.setTotalAmtWithTax(dto.getTotAmtWithTaxes());
        billingPo.setTotalIgst(dto.getTotalIgstValue());
        billingPo.setTotalCgst(dto.getTotalCgstValue());
        billingPo.setTotalSgst(dto.getTotalSgstValue());

        // ================= FILE UPDATE =================
        if (file != null && !file.isEmpty()) {

            String uploadDir = "/home/agray/Desktop/tempUploads/Billing/";
            String newPath = uploadDir + System.currentTimeMillis()
                    + "__" + file.getOriginalFilename();

            file.transferTo(new File(newPath));
            billingPo.setBillPath(newPath);
        }

        // ================= REPLACE CHILD ITEMS =================
        billingPo.getItems().clear();  // orphanRemoval deletes old rows

        AtomicInteger counter = new AtomicInteger(1);

        dto.getItems().forEach(itemDto -> {

            BillingPoItem item = new BillingPoItem();

            item.setItemId("VI" + System.currentTimeMillis()
                    + counter.getAndIncrement());

            item.setTaxPer(itemDto.getRate());
            item.setTaxableValue(itemDto.getTaxableValue());
            item.setIgst(itemDto.getIgst());
            item.setCgst(itemDto.getCgst());
            item.setSgst(itemDto.getSgst());
            item.setTotalTax(itemDto.getTotalTax());
            item.setTotalAmtWithTax(itemDto.getTotalTaxAndAmount());
            item.setTaxType(itemDto.getTaxType());
            item.setTaxMode(itemDto.getTaxMode());

            item.setBillingPo(billingPo);

            billingPo.getItems().add(item);
        });

        // ================= SAVE =================
        billingPoRepository.save(billingPo);
    }

}
