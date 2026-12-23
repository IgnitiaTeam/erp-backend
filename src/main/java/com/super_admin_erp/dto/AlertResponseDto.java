package com.super_admin_erp.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlertResponseDto {

    private List<AlertDto> upcoming;

    private List<AlertDto> expired;
}