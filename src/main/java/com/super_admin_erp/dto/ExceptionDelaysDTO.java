package com.super_admin_erp.dto;

/**
 * DTO for Exception Delays
 * Used to display delay counts in the Admin Dashboard
 */
public class ExceptionDelaysDTO {
    
    // Delay in Vendor PO Generation
    private Long vendorPoDelayMoreThan5Days;
    private Long vendorPoDelayMoreThan10Days;
    private Long vendorPoDelayMoreThan15Days;
    
    // Delay in Supply
    private Long supplyDelayMoreThan5Days;
    private Long supplyDelayMoreThan10Days;
    private Long supplyDelayMoreThan15Days;
    
    // Delay in Payments
    private Long paymentDelayMoreThan5Days;
    private Long paymentDelayMoreThan10Days;
    private Long paymentDelayMoreThan15Days;
    
    // Delay in Receipt of Material
    private Long receiptDelayMoreThan5Days;
    private Long receiptDelayMoreThan10Days;
    private Long receiptDelayMoreThan15Days;

    // Default constructor
    public ExceptionDelaysDTO() {}

    // All args constructor
    public ExceptionDelaysDTO(
            Long vendorPoDelayMoreThan5Days, Long vendorPoDelayMoreThan10Days, Long vendorPoDelayMoreThan15Days,
            Long supplyDelayMoreThan5Days, Long supplyDelayMoreThan10Days, Long supplyDelayMoreThan15Days,
            Long paymentDelayMoreThan5Days, Long paymentDelayMoreThan10Days, Long paymentDelayMoreThan15Days,
            Long receiptDelayMoreThan5Days, Long receiptDelayMoreThan10Days, Long receiptDelayMoreThan15Days) {
        
        this.vendorPoDelayMoreThan5Days = vendorPoDelayMoreThan5Days;
        this.vendorPoDelayMoreThan10Days = vendorPoDelayMoreThan10Days;
        this.vendorPoDelayMoreThan15Days = vendorPoDelayMoreThan15Days;
        
        this.supplyDelayMoreThan5Days = supplyDelayMoreThan5Days;
        this.supplyDelayMoreThan10Days = supplyDelayMoreThan10Days;
        this.supplyDelayMoreThan15Days = supplyDelayMoreThan15Days;
        
        this.paymentDelayMoreThan5Days = paymentDelayMoreThan5Days;
        this.paymentDelayMoreThan10Days = paymentDelayMoreThan10Days;
        this.paymentDelayMoreThan15Days = paymentDelayMoreThan15Days;
        
        this.receiptDelayMoreThan5Days = receiptDelayMoreThan5Days;
        this.receiptDelayMoreThan10Days = receiptDelayMoreThan10Days;
        this.receiptDelayMoreThan15Days = receiptDelayMoreThan15Days;
    }

    // Getters and Setters
    public Long getVendorPoDelayMoreThan5Days() {
        return vendorPoDelayMoreThan5Days;
    }

    public void setVendorPoDelayMoreThan5Days(Long vendorPoDelayMoreThan5Days) {
        this.vendorPoDelayMoreThan5Days = vendorPoDelayMoreThan5Days;
    }

    public Long getVendorPoDelayMoreThan10Days() {
        return vendorPoDelayMoreThan10Days;
    }

    public void setVendorPoDelayMoreThan10Days(Long vendorPoDelayMoreThan10Days) {
        this.vendorPoDelayMoreThan10Days = vendorPoDelayMoreThan10Days;
    }

    public Long getVendorPoDelayMoreThan15Days() {
        return vendorPoDelayMoreThan15Days;
    }

    public void setVendorPoDelayMoreThan15Days(Long vendorPoDelayMoreThan15Days) {
        this.vendorPoDelayMoreThan15Days = vendorPoDelayMoreThan15Days;
    }

    public Long getSupplyDelayMoreThan5Days() {
        return supplyDelayMoreThan5Days;
    }

    public void setSupplyDelayMoreThan5Days(Long supplyDelayMoreThan5Days) {
        this.supplyDelayMoreThan5Days = supplyDelayMoreThan5Days;
    }

    public Long getSupplyDelayMoreThan10Days() {
        return supplyDelayMoreThan10Days;
    }

    public void setSupplyDelayMoreThan10Days(Long supplyDelayMoreThan10Days) {
        this.supplyDelayMoreThan10Days = supplyDelayMoreThan10Days;
    }

    public Long getSupplyDelayMoreThan15Days() {
        return supplyDelayMoreThan15Days;
    }

    public void setSupplyDelayMoreThan15Days(Long supplyDelayMoreThan15Days) {
        this.supplyDelayMoreThan15Days = supplyDelayMoreThan15Days;
    }

    public Long getPaymentDelayMoreThan5Days() {
        return paymentDelayMoreThan5Days;
    }

    public void setPaymentDelayMoreThan5Days(Long paymentDelayMoreThan5Days) {
        this.paymentDelayMoreThan5Days = paymentDelayMoreThan5Days;
    }

    public Long getPaymentDelayMoreThan10Days() {
        return paymentDelayMoreThan10Days;
    }

    public void setPaymentDelayMoreThan10Days(Long paymentDelayMoreThan10Days) {
        this.paymentDelayMoreThan10Days = paymentDelayMoreThan10Days;
    }

    public Long getPaymentDelayMoreThan15Days() {
        return paymentDelayMoreThan15Days;
    }

    public void setPaymentDelayMoreThan15Days(Long paymentDelayMoreThan15Days) {
        this.paymentDelayMoreThan15Days = paymentDelayMoreThan15Days;
    }

    public Long getReceiptDelayMoreThan5Days() {
        return receiptDelayMoreThan5Days;
    }

    public void setReceiptDelayMoreThan5Days(Long receiptDelayMoreThan5Days) {
        this.receiptDelayMoreThan5Days = receiptDelayMoreThan5Days;
    }

    public Long getReceiptDelayMoreThan10Days() {
        return receiptDelayMoreThan10Days;
    }

    public void setReceiptDelayMoreThan10Days(Long receiptDelayMoreThan10Days) {
        this.receiptDelayMoreThan10Days = receiptDelayMoreThan10Days;
    }

    public Long getReceiptDelayMoreThan15Days() {
        return receiptDelayMoreThan15Days;
    }

    public void setReceiptDelayMoreThan15Days(Long receiptDelayMoreThan15Days) {
        this.receiptDelayMoreThan15Days = receiptDelayMoreThan15Days;
    }

    @Override
    public String toString() {
        return "ExceptionDelaysDTO{" +
                "vendorPoDelayMoreThan5Days=" + vendorPoDelayMoreThan5Days +
                ", vendorPoDelayMoreThan10Days=" + vendorPoDelayMoreThan10Days +
                ", vendorPoDelayMoreThan15Days=" + vendorPoDelayMoreThan15Days +
                ", supplyDelayMoreThan5Days=" + supplyDelayMoreThan5Days +
                ", supplyDelayMoreThan10Days=" + supplyDelayMoreThan10Days +
                ", supplyDelayMoreThan15Days=" + supplyDelayMoreThan15Days +
                ", paymentDelayMoreThan5Days=" + paymentDelayMoreThan5Days +
                ", paymentDelayMoreThan10Days=" + paymentDelayMoreThan10Days +
                ", paymentDelayMoreThan15Days=" + paymentDelayMoreThan15Days +
                ", receiptDelayMoreThan5Days=" + receiptDelayMoreThan5Days +
                ", receiptDelayMoreThan10Days=" + receiptDelayMoreThan10Days +
                ", receiptDelayMoreThan15Days=" + receiptDelayMoreThan15Days +
                '}';
    }
}