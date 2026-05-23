package com.super_admin_erp.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "challan_receiving_details")
public class ChallanReceivingDetails {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @Column(name = "customer_id", nullable = false)
    private String customerId;
    
    @Column(name = "customer_name", nullable = false)
    private String customerName;
    
    @Column(name = "challan_no", nullable = false)
    private String challanNo;
    
    @Column(name = "receiving_name", nullable = false)
    private String receivingName;
    
    @Column(name = "designation", nullable = false)
    private String designation;
    
    @Column(name = "receiving_date", nullable = false)
    private LocalDate receivingDate;
    
    @Column(name = "document_file_name")
    private String documentFileName;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Default constructor
    public ChallanReceivingDetails() {
    }
    
    // Constructor with required fields
    public ChallanReceivingDetails(String customerId, String customerName, String challanNo, 
                                 String receivingName, String designation, LocalDate receivingDate) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.challanNo = challanNo;
        this.receivingName = receivingName;
        this.designation = designation;
        this.receivingDate = receivingDate;
    }
    
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getCustomerId() {
        return customerId;
    }
    
    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
    
    public String getCustomerName() {
        return customerName;
    }
    
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    public String getChallanNo() {
        return challanNo;
    }
    
    public void setChallanNo(String challanNo) {
        this.challanNo = challanNo;
    }
    
    public String getReceivingName() {
        return receivingName;
    }
    
    public void setReceivingName(String receivingName) {
        this.receivingName = receivingName;
    }
    
    public String getDesignation() {
        return designation;
    }
    
    public void setDesignation(String designation) {
        this.designation = designation;
    }
    
    public LocalDate getReceivingDate() {
        return receivingDate;
    }
    
    public void setReceivingDate(LocalDate receivingDate) {
        this.receivingDate = receivingDate;
    }
    
    public String getDocumentFileName() {
        return documentFileName;
    }
    
    public void setDocumentFileName(String documentFileName) {
        this.documentFileName = documentFileName;
    }
    
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "ChallanReceivingDetails{" +
                "id=" + id +
                ", customerId='" + customerId + '\'' +
                ", customerName='" + customerName + '\'' +
                ", challanNo='" + challanNo + '\'' +
                ", receivingName='" + receivingName + '\'' +
                ", designation='" + designation + '\'' +
                ", receivingDate=" + receivingDate +
                ", documentFileName='" + documentFileName + '\'' +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}