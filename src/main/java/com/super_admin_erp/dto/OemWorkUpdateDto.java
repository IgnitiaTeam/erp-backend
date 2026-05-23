package com.super_admin_erp.dto;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for updating an OEM reference (PUT).
 * Used for both:
 *  - REFERRED → DONE transition
 *  - Editing a DONE case (PDF / dates)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OemWorkUpdateDto {

    private String referenceNo;   // OEM reference number (group key)

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate statusDate; // status_change_date

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate installationDate; // oem_installation_date

    private List<String> serialNumbers;   // Inferred from DB if null
    private Boolean updateItemLocation;   // true only if current status = REFERRED_TO_OEM
}
