package com.hack.on.demo.SmartTraffic.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data // Genera getters, setters, toString, equals y hashCode
@NoArgsConstructor // Genera un constructor sin argumentos
@AllArgsConstructor // Genera un constructor con todos los argumentos
public class PlcRequestDto {
    private int numeroCochesCamara1;
    private int numeroCochesCamara2;
    private boolean activarIA;
}