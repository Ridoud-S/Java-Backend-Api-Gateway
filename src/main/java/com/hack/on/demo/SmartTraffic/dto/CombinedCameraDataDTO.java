package com.hack.on.demo.SmartTraffic.dto;

import com.hack.on.demo.SmartTraffic.dto.CamaraResponseDTO;
import com.hack.on.demo.SmartTraffic.dto.ImageUploadDTO;
import lombok.Data;

@Data
public class CombinedCameraDataDTO {
    // Campos de CamaraResponseDTO
    private int camara;
    private int conteoCoches;

    // Campos de ImageUploadDTO
    private String base64Image;

    private boolean activarIA;
}