package com.hack.on.demo.SmartTraffic.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Estado más frecuente
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MostFrequentStateDTO {
    private String state;
    private long frequency;
}