package com.hack.on.demo.SmartTraffic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Resumen mensual de tráfico
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyTrafficDTO {
    private int month;
    private int year;
    private long totalVehicles;
}
