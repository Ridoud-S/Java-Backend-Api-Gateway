package com.hack.on.demo.SmartTraffic.service;

import com.hack.on.demo.SmartTraffic.dto.PlcRequestDto;
import com.hack.on.demo.SmartTraffic.dto.PlcResponseDto;
import com.hack.on.demo.SmartTraffic.dto.SemaforoTiemposDTO;
import com.hack.on.demo.SmartTraffic.model.entity.DatosPlc;
import com.hack.on.demo.SmartTraffic.repository.DatosPlcRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class PlcService {

    @Autowired
    private DatosPlcRepository datosPlcRepository;

    @Autowired
    private CamaraService camaraService;

    @Autowired
    private SmartTrafficState smartTrafficState;



    /**
     * Recibe los nuevos tiempos del PLC, actualiza el estado global y guarda un registro.
     * @param plcResponseDto DTO con el nuevo estado y tiempos del semáforo.
     */
    @Autowired
    private DatosPlcRepository plcRepository;

    public void actualizarTiempos(PlcResponseDto plcResponseDto) {
        // 1. Actualiza el estado global en memoria
        smartTrafficState.setEstadoSemaforo(plcResponseDto.isEstadoActual());
        smartTrafficState.setTiempoVerdeActual(plcResponseDto.getTiempoVerde());
        smartTrafficState.setTiempoRojoActual(plcResponseDto.getTiempoRojo());

        // 2. Guarda un registro de este evento en la base de datos
        DatosPlc datosPlc = new DatosPlc();
        datosPlc.setEstadoActual(plcResponseDto.isEstadoActual());
        datosPlc.setTiempoVerdeSegundos(plcResponseDto.getTiempoVerde());
        datosPlc.setTiempoRojoSegundos(( plcResponseDto.getTiempoRojo()));
        datosPlcRepository.save(datosPlc);
    }

    public void setActivarIA(boolean valor) {
        smartTrafficState.setActivarIA(valor);
    }

    public SemaforoTiemposDTO getTiemposSemaforo() {
        return new SemaforoTiemposDTO(
                smartTrafficState.getTiempoVerdeActual(),
                smartTrafficState.getTiempoRojoActual()
        );
    }
    /**
     * Prepara y devuelve los datos que el PLC necesita para su cálculo.
     * Lee el conteo actual directamente del estado global.
     */
    public PlcRequestDto getDatosParaPlc() {
        PlcRequestDto requestDto = new PlcRequestDto();
        requestDto.setNumeroCochesCamara1(smartTrafficState.getConteoActualC1());
        requestDto.setNumeroCochesCamara2(smartTrafficState.getConteoActualC2());
        requestDto.setActivarIA(smartTrafficState.isActivarIA());
        return requestDto;
    }
}