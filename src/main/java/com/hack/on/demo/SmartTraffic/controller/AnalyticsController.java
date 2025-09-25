package com.hack.on.demo.SmartTraffic.controller;

import com.hack.on.demo.SmartTraffic.dto.AverageCycleTimeDTO;
import com.hack.on.demo.SmartTraffic.dto.DayTrafficDTO;
import com.hack.on.demo.SmartTraffic.dto.HourTrafficDTO;
import com.hack.on.demo.SmartTraffic.dto.MostFrequentStateDTO;
import com.hack.on.demo.SmartTraffic.service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@RequiredArgsConstructor
public class AnalyticsController {

    private final AnalyticsService analyticsService;
    /**
     * Endpoint para obtener el tráfico total agrupado por día para un mes y año dados.
     * Ejemplo de uso: GET /api/analytics/traffic-by-day?month=9&year=2025
     */
    @GetMapping("/traffic-by-day")
    public ResponseEntity<List<DayTrafficDTO>> getTrafficGroupedByDay(
            @RequestParam int month,
            @RequestParam int year) {

        List<DayTrafficDTO> data = analyticsService.getTrafficGroupedByDay(month, year);
        return ResponseEntity.ok(data);
    }

    /**
     * Endpoint para obtener el tráfico total agrupado por hora para un mes y año dados.
     * Ejemplo de uso: GET /api/analytics/traffic-by-hour?month=9&year=2025
     */
    @GetMapping("/traffic-by-hour")
    public ResponseEntity<List<HourTrafficDTO>> getTrafficGroupedByHour(
            @RequestParam int month,
            @RequestParam int year) {
        List<HourTrafficDTO> data = analyticsService.getTrafficGroupedByHour(month, year);
        return ResponseEntity.ok(data);
    }

    /**
     * Endpoint para obtener los tiempos de ciclo promedio de los semáforos.
     * Ejemplo de uso: GET /api/analytics/cycle-times?month=9&year=2025
     */
    @GetMapping("/cycle-times")
    public ResponseEntity<AverageCycleTimeDTO> getPlcCycleTimes(
            @RequestParam int month,
            @RequestParam int year) {
        AverageCycleTimeDTO data = analyticsService.getPlcCycleTimes(month, year);
        return ResponseEntity.ok(data);
    }

    /**
     * Endpoint para obtener los estados de semáforo más frecuentes.
     * Ejemplo de uso: GET /api/analytics/most-frequent-state?month=9&year=2025
     */
    @GetMapping("/most-frequent-state")
    public ResponseEntity<List<MostFrequentStateDTO>> getMostFrequentPlcState(
            @RequestParam int month,
            @RequestParam int year) {
        List<MostFrequentStateDTO> data = analyticsService.getMostFrequentPlcState(month, year);
        return ResponseEntity.ok(data);
    }
}