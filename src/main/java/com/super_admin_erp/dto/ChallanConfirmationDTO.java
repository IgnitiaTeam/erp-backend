package com.super_admin_erp.dto;

public class ChallanConfirmationDTO {
    private String challanNo;
    private String receivingName;
    private String designation;
    private String receivingDate; // Will be converted to LocalDate in service
    private String documentFileName;
    
    // Default constructor
    public ChallanConfirmationDTO() {}
    
    // Constructor with all fields
    public ChallanConfirmationDTO(String challanNo, String receivingName, String designation, 
                                String receivingDate, String documentFileName) {
        this.challanNo = challanNo;
        this.receivingName = receivingName;
        this.designation = designation;
        this.receivingDate = receivingDate;
        this.documentFileName = documentFileName;
    }
    
    // Getters and Setters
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
    
    public String getReceivingDate() {
        return receivingDate;
    }
    
    public void setReceivingDate(String receivingDate) {
        this.receivingDate = receivingDate;
    }
    
    public String getDocumentFileName() {
        return documentFileName;
    }
    
    public void setDocumentFileName(String documentFileName) {
        this.documentFileName = documentFileName;
    }
    
    @Override
    public String toString() {
        return "ChallanConfirmationDTO{" +
                "challanNo='" + challanNo + '\'' +
                ", receivingName='" + receivingName + '\'' +
                ", designation='" + designation + '\'' +
                ", receivingDate='" + receivingDate + '\'' +
                ", documentFileName='" + documentFileName + '\'' +
                '}';
    }
}