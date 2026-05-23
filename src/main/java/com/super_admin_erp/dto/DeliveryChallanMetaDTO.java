package com.super_admin_erp.dto;

import org.springframework.web.multipart.MultipartFile;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeliveryChallanMetaDTO {
    private Long receivedPoId;
    private Long challanId;
    private String deliveryType;

    private String podNumber;
    private MultipartFile podPdf;

    private String vehicleNumber;
    private String vehicleType;
    private MultipartFile ewayBill;
}