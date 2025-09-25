package com.hack.on.demo.SmartTraffic.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Promedios de tiempos de semáforo
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AverageCycleTimeDTO {
    private double averageGreenTime;
    private double averageRedTime;
    private double averageFullCycleTime;
}
