package com.hack.on.demo.SmartTraffic.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlcResponseDto {
    private boolean estadoActual; // false = VERDE, true = ROJO
    private int tiempoVerde;      // Tiempo en segundos
    private int tiempoRojo;       // Tiempo en segundos
}