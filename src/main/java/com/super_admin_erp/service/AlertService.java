package com.super_admin_erp.service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.super_admin_erp.dto.AlertDto;
import com.super_admin_erp.dto.AlertResponseDto;
import com.super_admin_erp.model.ItemLocation;
import com.super_admin_erp.model.PurchaseOrder;
import com.super_admin_erp.model.Stock;
import com.super_admin_erp.repository.ItemLocationRepository;
import com.super_admin_erp.repository.PurchaseOrderRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AlertService {

    private final PurchaseOrderRepository purchaseOrderRepository;
    private final ItemLocationRepository itemLocationRepository;


    // =========================================================
    // GET ALL ALERTS
    // =========================================================

    public AlertResponseDto getAlerts() {

        LocalDate today = LocalDate.now();
        LocalDate sixtyDaysLater = today.plusDays(60);

        List<AlertDto> upcoming = new ArrayList<>();
        List<AlertDto> expired = new ArrayList<>();


        // =========================================================
        // UPCOMING AMC
        // =========================================================

        List<PurchaseOrder> upcomingAmc =
                purchaseOrderRepository.findUpcomingAmcOrders(
                        today,
                        sixtyDaysLater
                );

        for (PurchaseOrder po : upcomingAmc) {

            upcoming.add(
                createPurchaseOrderAlert(
                    "AMC",
                    po.getPoNumber(),
                    po.getServiceEndDate(),
                    null
                )
            );
        }


        // =========================================================
        // EXPIRED AMC
        // =========================================================

        List<PurchaseOrder> expiredAmc =
                purchaseOrderRepository.findExpiredAmcOrders(today);

        for (PurchaseOrder po : expiredAmc) {

            expired.add(
                createPurchaseOrderAlert(
                    "AMC",
                    po.getPoNumber(),
                    po.getServiceEndDate(),
                    null
                )
            );
        }


        // =========================================================
        // UPCOMING PROJECT
        // =========================================================

        List<PurchaseOrder> upcomingProjects =
                purchaseOrderRepository.findUpcomingProjectOrders(
                        today,
                        sixtyDaysLater
                );

        for (PurchaseOrder po : upcomingProjects) {

            upcoming.add(
                createPurchaseOrderAlert(
                    "PROJECT",
                    po.getPoNumber(),
                    po.getEndDate(),
                    null
                )
            );
        }


        // =========================================================
        // EXPIRED PROJECT
        // =========================================================

        List<PurchaseOrder> expiredProjects =
                purchaseOrderRepository.findExpiredProjectOrders(today);

        for (PurchaseOrder po : expiredProjects) {

            expired.add(
                createPurchaseOrderAlert(
                    "PROJECT",
                    po.getPoNumber(),
                    po.getEndDate(),
                    null
                )
            );
        }


     // =========================================================
     // UPCOMING WARRANTY
     // GROUP BY ITEM DESCRIPTION
     // =========================================================

     List<Object[]> upcomingWarranty =
             itemLocationRepository.findUpcomingWarrantyItemsWithStock(
                     today,
                     sixtyDaysLater
             );

     Map<String, AlertDto> upcomingWarrantyMap = new LinkedHashMap<>();

     for (Object[] row : upcomingWarranty) {

         ItemLocation item = (ItemLocation) row[0];
         Stock stock = (Stock) row[1];

         String description =
                 stock != null
                         ? stock.getItemDescription()
                         : null;

         String key = description != null
                 ? description.trim()
                 : "UNKNOWN";

         if (!upcomingWarrantyMap.containsKey(key)) {

             upcomingWarrantyMap.put(
                     key,
                     createWarrantyAlert(item, stock)
             );
         }
     }

     upcoming.addAll(upcomingWarrantyMap.values());


  // =========================================================
  // EXPIRED WARRANTY
  // GROUP BY ITEM DESCRIPTION
  // =========================================================

  List<Object[]> expiredWarranty =
          itemLocationRepository.findExpiredWarrantyItemsWithStock(
                  today
          );

  Map<String, AlertDto> expiredWarrantyMap = new LinkedHashMap<>();

  for (Object[] row : expiredWarranty) {

      ItemLocation item = (ItemLocation) row[0];
      Stock stock = (Stock) row[1];

      String description =
              stock != null
                      ? stock.getItemDescription()
                      : null;

      String key = description != null
              ? description.trim()
              : "UNKNOWN";

      if (!expiredWarrantyMap.containsKey(key)) {

          expiredWarrantyMap.put(
                  key,
                  createWarrantyAlert(item, stock)
          );
      }
  }

  expired.addAll(expiredWarrantyMap.values());


        // =========================================================
        // RETURN RESPONSE
        // =========================================================

        return new AlertResponseDto(
                upcoming,
                expired
        );
    }


    // =========================================================
    // PURCHASE ORDER ALERT
    // =========================================================

    private AlertDto createPurchaseOrderAlert(
            String type,
            String poNumber,
            LocalDate expiryDate,
            String description) {

        long daysRemaining =
                ChronoUnit.DAYS.between(
                        LocalDate.now(),
                        expiryDate
                );

        return new AlertDto(
                type,
                poNumber,
                null,
                null,
                description,
                expiryDate,
                daysRemaining
        );
    }


    // =========================================================
    // WARRANTY ALERT
    // =========================================================

    private AlertDto createWarrantyAlert(
            ItemLocation item,
            Stock stock) {

        LocalDate expiryDate =
                item.getWarrentyDate();

        long daysRemaining =
                ChronoUnit.DAYS.between(
                        LocalDate.now(),
                        expiryDate
                );

        String description = null;

        if (stock != null) {

            description =
                    stock.getItemDescription();
        }

        return new AlertDto(
                "WARRANTY",
                item.getId().getPoNumber(),
                item.getId().getStockId(),
                item.getId().getSerialNumber(),
                description,
                expiryDate,
                daysRemaining
        );
    }
}