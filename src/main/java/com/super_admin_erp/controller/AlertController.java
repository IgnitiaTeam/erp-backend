package com.super_admin_erp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.super_admin_erp.dto.AlertResponseDto;
import com.super_admin_erp.service.AlertService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/alerts")
@RequiredArgsConstructor
public class AlertController extends BaseController {

    private final AlertService alertService;

    @GetMapping
    public ResponseEntity<AlertResponseDto> getAlerts() {

        AlertResponseDto response = alertService.getAlerts();

        return ResponseEntity.ok(response);
    }
}