package com.hack.on.demo.SmartTraffic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// DTO básico por día
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DayTrafficDTO {
    private int day;
    private long totalVehicles;
}
