package com.hack.on.demo.SmartTraffic.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CamaraResponseDTO {
    private int numeroCoches;
    private int camara; // 1 para la cámara 1, 2 para la cámara 2
}