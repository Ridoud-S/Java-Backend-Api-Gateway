package com.hack.on.demo.SmartTraffic.service;

import com.hack.on.demo.SmartTraffic.dto.AverageCycleTimeDTO;
import com.hack.on.demo.SmartTraffic.dto.DayTrafficDTO;
import com.hack.on.demo.SmartTraffic.dto.HourTrafficDTO;
import com.hack.on.demo.SmartTraffic.dto.MostFrequentStateDTO;
import com.hack.on.demo.SmartTraffic.repository.DatosCamaraRepository;
import com.hack.on.demo.SmartTraffic.repository.DatosPlcRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final DatosCamaraRepository datosCamaraRepository;
    private final DatosPlcRepository datosPlcRepository;

    public List<DayTrafficDTO> getTrafficGroupedByDay(int month, int year) {
        List<Object[]> rawResults = datosCamaraRepository.findGroupedDataByDay(month, year);
        return rawResults.stream()
                .map(obj -> new DayTrafficDTO(
                        ((Number) obj[0]).intValue(),
                        ((Number) obj[1]).longValue()
                ))
                .toList();
    }

    public List<HourTrafficDTO> getTrafficGroupedByHour(int month, int year) {
        List<Object[]> rawResults = datosCamaraRepository.findGroupedDataByHour(month, year);
        return rawResults.stream()
                .map(obj -> new HourTrafficDTO(
                        ((Number) obj[0]).intValue(),
                        ((Number) obj[1]).longValue()
                ))
                .toList();
    }

    public AverageCycleTimeDTO getPlcCycleTimes(int month, int year) {
        Double avgGreen = datosPlcRepository.findAverageGreenTime(month, year);
        Double avgRed = datosPlcRepository.findAverageRedTime(month, year);
        Double avgFull = datosPlcRepository.findAverageFullCycleTime(month, year);

        return new AverageCycleTimeDTO(
                avgGreen != null ? avgGreen : 0.0,
                avgRed != null ? avgRed : 0.0,
                avgFull != null ? avgFull : 0.0
        );
    }


    public List<MostFrequentStateDTO> getMostFrequentPlcState(int month, int year) {
        List<Object[]> rawResults = datosPlcRepository.findMostFrequentState(month, year);
        return rawResults.stream()
                .map(obj -> {
                    boolean estado = (boolean) obj[0]; // Change here
                    return new MostFrequentStateDTO(
                            estado ? "ROJO" : "VERDE",
                            ((Number) obj[1]).longValue()
                    );
                })
                .toList();
    }
}