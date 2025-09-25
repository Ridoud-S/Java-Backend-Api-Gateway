package com.hack.on.demo.SmartTraffic.controller;

import com.hack.on.demo.SmartTraffic.dto.PlcRequestDto;
import com.hack.on.demo.SmartTraffic.dto.PlcResponseDto;
import com.hack.on.demo.SmartTraffic.dto.SemaforoTiemposDTO;
import com.hack.on.demo.SmartTraffic.service.PlcService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/plc")
public class PlcController {

    @Autowired
    private PlcService plcService;

    /**
     * Endpoint para que el PLC solicite los datos de las cámaras y el estado de la IA.
     * @return Un DTO con el conteo de coches y el booleano de la IA.
     */
    @GetMapping("/solicitar-datos")
    public ResponseEntity<PlcRequestDto> getDatosParaPlc() {
        PlcRequestDto requestDto = plcService.getDatosParaPlc();
        return ResponseEntity.ok(requestDto);
    }

    /**
     * Endpoint para que el PLC envíe los nuevos tiempos calculados por la IA.
     * @param plcResponseDto DTO con el nuevo estado del semáforo y sus tiempos.
     * @return Una respuesta HTTP indicando que la operación fue exitosa.
     */
    @PostMapping("/actualizar-tiempos")
    public ResponseEntity<String> postActualizarTiempos(@RequestBody PlcResponseDto plcResponseDto) {
        plcService.actualizarTiempos(plcResponseDto);
        return ResponseEntity.ok("Tiempos del semáforo actualizados.");
    }

    @PostMapping("/set-ia-state")
    public ResponseEntity<String> setIAState(@RequestBody boolean activar) {
        System.out.println("Recibido valor: " + activar); // <-- Añade este log
        plcService.setActivarIA(activar);
        return ResponseEntity.ok("Estado de la IA actualizado a: " + activar);
    }


    @GetMapping("/tiempos-actuales")
    public ResponseEntity<SemaforoTiemposDTO> getTiemposActuales() {
        SemaforoTiemposDTO tiempos = plcService.getTiemposSemaforo();
        return ResponseEntity.ok(tiempos);
    }
}