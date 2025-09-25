package com.hack.on.demo.SmartTraffic.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SemaforoTiemposDTO {
    private int tiempoVerde;
    private int tiempoRojo;
}