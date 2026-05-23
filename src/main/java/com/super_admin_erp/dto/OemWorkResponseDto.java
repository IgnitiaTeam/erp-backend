package com.super_admin_erp.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;
import java.util.Arrays;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OemWorkResponseDto {

    private String referenceNo;
    private String poNumber;

    // Serial numbers combined coming from DB (STRING_AGG)
    private String serialNumber;

    // Split list for frontend use
    private List<String> serialNumberList;

    private String oemId;
    private String oemName;
    private String status;

    // ❗ MUST BE STRING because native query returns java.sql.Date → converted to String
    private String referenceDate;
    private String statusDate;
    private String installationDate;

    private String pdfPath;

    // Custom constructor used by the query
    public OemWorkResponseDto(
            String referenceNo,
            String poNumber,
            String serialNumber,
            String oemId,
            String oemName,
            String status,
            String referenceDate,
            String statusDate,
            String installationDate,
            String pdfPath
    ) {
        this.referenceNo = referenceNo;
        this.poNumber = poNumber;
        this.serialNumber = serialNumber;

        // ⭐ Auto-split serials into List
        if (serialNumber != null && serialNumber.contains(",")) {
            this.serialNumberList = Arrays.asList(serialNumber.split(","));
        } else if (serialNumber != null) {
            this.serialNumberList = List.of(serialNumber);
        } else {
            this.serialNumberList = List.of();
        }

        this.oemId = oemId;
        this.oemName = oemName;
        this.status = status;

        this.referenceDate = referenceDate;
        this.statusDate = statusDate;
        this.installationDate = installationDate;

        this.pdfPath = pdfPath;
    }
}
