package com.hack.on.demo.SmartTraffic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO básico por hora
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HourTrafficDTO {
    private int hour;
    private long totalVehicles;
}
