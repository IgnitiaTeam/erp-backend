package com.super_admin_erp.service;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.super_admin_erp.dto.InstallationReportDto;
import com.super_admin_erp.repository.InstallationReportRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InstallationReportService {

    private final InstallationReportRepository installationReportRepository;


    // =========================================================
    // GET INSTALLATION REPORT
    // =========================================================

    @Transactional(readOnly = true)
    public List<InstallationReportDto> getInstallationReports(
            String serialNumber,
            String poNumber,
            String customerName,
            LocalDate fromDate,
            LocalDate toDate) {

        List<Object[]> rows =
                installationReportRepository.findInstallationReports(
                	    serialNumber,
                	    poNumber,
                	    customerName,
                	    fromDate,
                	    toDate
                	);

        List<InstallationReportDto> result =
                new ArrayList<>();


        for (Object[] r : rows) {

            InstallationReportDto dto =
                    new InstallationReportDto();


            // -------------------------------------------------
            // PO NUMBER
            // -------------------------------------------------

            dto.setPoNumber(
                    r[0] != null
                            ? r[0].toString()
                            : null
            );


            // -------------------------------------------------
            // SERIAL NUMBER
            // -------------------------------------------------

            dto.setSerialNumber(
                    r[1] != null
                            ? r[1].toString()
                            : null
            );


            // -------------------------------------------------
            // CUSTOMER ID
            // -------------------------------------------------

            dto.setCustomerId(
                    r[2] != null
                            ? r[2].toString()
                            : null
            );


            // -------------------------------------------------
            // CUSTOMER NAME
            // -------------------------------------------------

            dto.setCustomerName(
                    r[3] != null
                            ? r[3].toString()
                            : null
            );


            // -------------------------------------------------
            // ADDRESS LINE 1
            // -------------------------------------------------

            dto.setAddressLine1(
                    r[4] != null
                            ? r[4].toString()
                            : null
            );


            // -------------------------------------------------
            // ADDRESS LINE 2
            // -------------------------------------------------

            dto.setAddressLine2(
                    r[5] != null
                            ? r[5].toString()
                            : null
            );


            // -------------------------------------------------
            // DISTRICT
            // -------------------------------------------------

            dto.setDistrict(
                    r[6] != null
                            ? r[6].toString()
                            : null
            );


            // -------------------------------------------------
            // STATE
            // -------------------------------------------------

            dto.setState(
                    r[7] != null
                            ? r[7].toString()
                            : null
            );


            // -------------------------------------------------
            // PIN CODE
            // -------------------------------------------------

            if (r[8] != null) {

                if (r[8] instanceof Number number) {
                    dto.setPinCode(number.intValue());
                } else {
                    try {
                        dto.setPinCode(
                                Integer.parseInt(
                                        r[8].toString()
                                )
                        );
                    } catch (Exception e) {
                        dto.setPinCode(null);
                    }
                }

            } else {

                dto.setPinCode(null);

            }


            // -------------------------------------------------
            // CUSTOMER OFFICE ID
            // -------------------------------------------------

            dto.setCustomerOfficeId(
                    r[9] != null
                            ? r[9].toString()
                            : null
            );


            // -------------------------------------------------
            // ENGINEER NAME
            // -------------------------------------------------

            dto.setEngineerName(
                    r[10] != null
                            ? r[10].toString()
                            : "—"
            );


            // -------------------------------------------------
            // INSTALLATION DATE
            // ir.ir_sign_date
            // -------------------------------------------------

            Object installationDateObj = r[11];

            try {

                if (installationDateObj == null) {

                    dto.setInstallationDate(null);

                }
                else if (installationDateObj instanceof Date sqlDate) {

                    dto.setInstallationDate(
                            sqlDate.toLocalDate()
                    );

                }
                else if (installationDateObj instanceof Timestamp timestamp) {

                    dto.setInstallationDate(
                            timestamp
                                    .toLocalDateTime()
                                    .toLocalDate()
                    );

                }
                else if (installationDateObj instanceof LocalDate localDate) {

                    dto.setInstallationDate(localDate);

                }
                else if (
                        installationDateObj instanceof String value
                        && !value.isBlank()
                ) {

                    dto.setInstallationDate(
                            LocalDate.parse(value)
                    );

                }
                else {

                    dto.setInstallationDate(null);

                }

            } catch (Exception e) {

                System.err.println(
                        "Failed to convert installation date: "
                        + installationDateObj
                );

                dto.setInstallationDate(null);
            }


            result.add(dto);
        }


        return result;
    }
}