//package com.super_admin_erp.repository;
//
//import java.time.LocalDate;
//import java.util.List;
//
//import org.springframework.data.jpa.repository.Query;
//import org.springframework.data.repository.Repository;
//import org.springframework.data.repository.query.Param;
//
//import com.super_admin_erp.model.ItemLocation;
//import com.super_admin_erp.model.ItemLocationId;
//
//public interface InstallationReportRepository
//        extends Repository<ItemLocation, ItemLocationId> {
//
//    @Query(value = """
//            SELECT
//
//                il.po_number AS poNumber,
//
//                il.serial_number AS serialNumber,
//
//                cm.customer_id AS customerId,
//
//                cm.customer_name AS customerName,
//
//                co.office_address1 AS addressLine1,
//
//                co.office_address2 AS addressLine2,
//
//                co.office_district AS district,
//
//                co.office_state AS state,
//
//                co.office_pincode AS pinCode,
//
//                co.customer_office_id AS customerOfficeId,
//
//                COALESCE(
//                    STRING_AGG(DISTINCT e.name, ', '),
//                    '—'
//                ) AS engineerName,
//
//                /*
//                 * Installation Date
//                 *
//                 * Priority:
//                 * 1. IR signed date
//                 * 2. OEM installation date
//                 * 3. NULL
//                 */
//                COALESCE(
//                    ir.ir_sign_date,
//                    ow.oem_installation_date
//                ) AS installationDate
//
//            FROM item_location il
//
//            JOIN customer_master cm
//                ON il.customer_id = cm.customer_id
//
//            JOIN customer_office_master co
//                ON il.customer_office_id = co.customer_office_id
//
//            LEFT JOIN er_assign a
//                ON il.po_number = a.po_number
//                AND il.customer_office_id = a.office_address_id
//                AND il.customer_id = a.customer_id
//
//            LEFT JOIN engineer e
//                ON e.engineer_id = a.er_id
//
//            /*
//             * Normal installation through IR
//             */
//            LEFT JOIN ir_upload_table ir
//                ON ir.po_number = il.po_number
//                AND ir.customer_id = il.customer_id
//                AND ir.customer_office_id = il.customer_office_id
//
//            /*
//             * OEM installation
//             *
//             * OEM work is associated with the exact
//             * PO + Serial Number + Stock ID.
//             */
//            LEFT JOIN oem_work ow
//                ON ow.po_number = il.po_number
//                AND ow.serial_number = il.serial_number
//                AND ow.stock_id = il.stock_id
//
//            WHERE il.status = 'DONE'
//
//              /*
//               * Serial number filter
//               */
//              AND (
//                    :serialNumber IS NULL
//                    OR :serialNumber = ''
//                    OR LOWER(il.serial_number) LIKE
//                       LOWER(CONCAT('%', :serialNumber, '%'))
//                  )
//
//              /*
//               * From installation date
//               *
//               * COALESCE means the same date source used
//               * in SELECT is used for filtering.
//               */
//              AND (
//                    :fromDate IS NULL
//                    OR COALESCE(
//                        ir.ir_sign_date,
//                        ow.oem_installation_date
//                    ) >= :fromDate
//                  )
//
//              /*
//               * To installation date
//               */
//              AND (
//                    :toDate IS NULL
//                    OR COALESCE(
//                        ir.ir_sign_date,
//                        ow.oem_installation_date
//                    ) <= :toDate
//                  )
//
//            GROUP BY
//
//                il.po_number,
//
//                il.serial_number,
//
//                cm.customer_id,
//
//                cm.customer_name,
//
//                co.customer_office_id,
//
//                co.office_address1,
//
//                co.office_address2,
//
//                co.office_district,
//
//                co.office_state,
//
//                co.office_pincode,
//
//                ir.ir_sign_date,
//
//                ow.oem_installation_date
//
//            ORDER BY
//
//                COALESCE(
//                    ir.ir_sign_date,
//                    ow.oem_installation_date
//                ) DESC,
//
//                il.po_number,
//
//                il.serial_number
//
//            """, nativeQuery = true)
//    List<Object[]> findInstallationReports(
//            @Param("serialNumber") String serialNumber,
//            @Param("fromDate") LocalDate fromDate,
//            @Param("toDate") LocalDate toDate
//    );
//}

package com.super_admin_erp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import com.super_admin_erp.model.ItemLocation;
import com.super_admin_erp.model.ItemLocationId;

public interface InstallationReportRepository
        extends Repository<ItemLocation, ItemLocationId> {

    @Query(value = """
            SELECT

                il.po_number AS poNumber,

                il.serial_number AS serialNumber,

                cm.customer_id AS customerId,

                cm.customer_name AS customerName,

                co.office_address1 AS addressLine1,

                co.office_address2 AS addressLine2,

                co.office_district AS district,

                co.office_state AS state,

                co.office_pincode AS pinCode,

                co.customer_office_id AS customerOfficeId,

                COALESCE(
                    STRING_AGG(DISTINCT e.name, ', '),
                    '—'
                ) AS engineerName,

                COALESCE(
                    ir.ir_sign_date,
                    ow.oem_installation_date
                ) AS installationDate

            FROM item_location il

            JOIN customer_master cm
                ON il.customer_id = cm.customer_id

            JOIN customer_office_master co
                ON il.customer_office_id = co.customer_office_id

            LEFT JOIN er_assign a
                ON il.po_number = a.po_number
                AND il.customer_office_id = a.office_address_id
                AND il.customer_id = a.customer_id

            LEFT JOIN engineer e
                ON e.engineer_id = a.er_id

            LEFT JOIN ir_upload_table ir
                ON ir.po_number = il.po_number
                AND ir.customer_id = il.customer_id
                AND ir.customer_office_id = il.customer_office_id

            LEFT JOIN oem_work ow
                ON ow.po_number = il.po_number
                AND ow.serial_number = il.serial_number
                AND ow.stock_id = il.stock_id

            WHERE il.status = 'DONE'

              /* SERIAL NUMBER */
              AND (
                    :serialNumber IS NULL
                    OR :serialNumber = ''
                    OR LOWER(il.serial_number) LIKE
                       LOWER(CONCAT('%', :serialNumber, '%'))
                  )

              /* PO NUMBER */
              AND (
                    :poNumber IS NULL
                    OR :poNumber = ''
                    OR LOWER(il.po_number) LIKE
                       LOWER(CONCAT('%', :poNumber, '%'))
                  )

              /* CUSTOMER NAME */
              AND (
                    :customerName IS NULL
                    OR :customerName = ''
                    OR LOWER(cm.customer_name) LIKE
                       LOWER(CONCAT('%', :customerName, '%'))
                  )

              /* FROM DATE */
              AND (
                    :fromDate IS NULL
                    OR COALESCE(
                        ir.ir_sign_date,
                        ow.oem_installation_date
                    ) >= :fromDate
                  )

              /* TO DATE */
              AND (
                    :toDate IS NULL
                    OR COALESCE(
                        ir.ir_sign_date,
                        ow.oem_installation_date
                    ) <= :toDate
                  )

            GROUP BY

                il.po_number,
                il.serial_number,

                cm.customer_id,
                cm.customer_name,

                co.customer_office_id,
                co.office_address1,
                co.office_address2,
                co.office_district,
                co.office_state,
                co.office_pincode,

                ir.ir_sign_date,
                ow.oem_installation_date

            ORDER BY

                COALESCE(
                    ir.ir_sign_date,
                    ow.oem_installation_date
                ) DESC,

                il.po_number,
                il.serial_number

            """, nativeQuery = true)
    List<Object[]> findInstallationReports(
            @Param("serialNumber") String serialNumber,
            @Param("poNumber") String poNumber,
            @Param("customerName") String customerName,
            @Param("fromDate") LocalDate fromDate,
            @Param("toDate") LocalDate toDate
    );
}