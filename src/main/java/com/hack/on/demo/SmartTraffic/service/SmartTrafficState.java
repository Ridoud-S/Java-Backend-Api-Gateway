package com.hack.on.demo.SmartTraffic.service;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class SmartTrafficState
{
    private boolean estadoSemaforo;
    private int tiempoVerdeActual;
    private int tiempoRojoActual;
    private boolean activarIA = true;
    private int conteoActualC1;
    private int conteoActualC2;
    private String latestImageBase64C1;
    private String latestImageBase64C2;
}



