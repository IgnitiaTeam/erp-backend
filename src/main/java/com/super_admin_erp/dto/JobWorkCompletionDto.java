package com.super_admin_erp.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class JobWorkCompletionDto {

    private String poNumber;
    private String customerOfficeId;
    private String engineerId;
    private String jobWorkId;

    private LocalDate completionDate;
}
