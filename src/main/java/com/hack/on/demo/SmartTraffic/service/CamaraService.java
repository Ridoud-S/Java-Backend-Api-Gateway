package com.hack.on.demo.SmartTraffic.service;

import com.hack.on.demo.SmartTraffic.dto.CamaraResponseDTO;
import com.hack.on.demo.SmartTraffic.dto.ImageUploadDTO;
import com.hack.on.demo.SmartTraffic.dto.SemaforoTiemposDTO;
import com.hack.on.demo.SmartTraffic.model.entity.DatosCamera;
import com.hack.on.demo.SmartTraffic.repository.DatosCamaraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CamaraService {

    @Autowired
    private DatosCamaraRepository datosCamaraRepository;

    @Autowired
    private SmartTrafficState smartTrafficState;

    /**
     * Guarda el conteo de coches de una cámara y actualiza el estado global.
     * @param camaraResponseDTO DTO con el número de coches.
     */
    public void guardarConteo(CamaraResponseDTO camaraResponseDTO) {
        // 1. Guarda el registro en la base de datos para analytics
        DatosCamera datosCamera = new DatosCamera();
        datosCamera.setNumeroCarros(camaraResponseDTO.getNumeroCoches());
        datosCamera.setIdCamara(camaraResponseDTO.getCamara());
        datosCamera.setFechaRegistro(LocalDateTime.now());
        datosCamaraRepository.save(datosCamera);

        // 2. Actualiza el estado en el singleton para el conteo actual
        if (camaraResponseDTO.getCamara() == 1) {
            smartTrafficState.setConteoActualC1(camaraResponseDTO.getNumeroCoches());
        } else if (camaraResponseDTO.getCamara() == 2) {
            smartTrafficState.setConteoActualC2(camaraResponseDTO.getNumeroCoches());
        }
    }

    /**
     * Obtiene el estado actual del semáforo para que las cámaras sepan si deben contar.
     * @return El estado del semáforo como un booleano (true = ROJO, false = VERDE).
     */
    public boolean getEstadoSemaforo() {
        return smartTrafficState.isEstadoSemaforo(); // Corregido: isEstadoActual
    }

    /**
     * Obtiene el último conteo de coches registrado para la cámara 1.
     * @return El número de coches o 0 si no hay datos.
     */
    public int getUltimoConteoCamara1() {
        Optional<DatosCamera> ultimoConteo = datosCamaraRepository.findTopByIdCamaraOrderByFechaRegistroDesc(1);
        return ultimoConteo.map(DatosCamera::getNumeroCarros).orElse(0);
    }

    /**
     * Obtiene el último conteo de coches registrado para la cámara 2.
     * @return El número de coches o 0 si no hay datos.
     */
    public int getUltimoConteoCamara2() {
        Optional<DatosCamera> ultimoConteo = datosCamaraRepository.findTopByIdCamaraOrderByFechaRegistroDesc(2);
        return ultimoConteo.map(DatosCamera::getNumeroCarros).orElse(0);
    }

    public void updateLatestImage(ImageUploadDTO imageDTO) {
        if (imageDTO.getCamara() == 1) {
            smartTrafficState.setLatestImageBase64C1(imageDTO.getImagen());
        } else if (imageDTO.getCamara() == 2) {
            smartTrafficState.setLatestImageBase64C2(imageDTO.getImagen());
        }
    }

}