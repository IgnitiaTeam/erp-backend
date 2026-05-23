package com.super_admin_erp.dto;
import lombok.Data;

@Data
public class UploadPdfResponse {

	private boolean isGemFile;
    private String message;
    private PurchaseOrderDto data;
}
