package com.hack.on.demo.SmartTraffic.controller;

import com.hack.on.demo.SmartTraffic.dto.CamaraResponseDTO;
import com.hack.on.demo.SmartTraffic.dto.CombinedCameraDataDTO;
import com.hack.on.demo.SmartTraffic.dto.ImageUploadDTO;
import com.hack.on.demo.SmartTraffic.service.CamaraService;
import com.hack.on.demo.SmartTraffic.service.SmartTrafficState;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/camaras")
public class CamaraController {

    @Autowired private SmartTrafficState smartTrafficState ;

    @Autowired
    private CamaraService camaraService;

    /**
     * Endpoint para que las cámaras consulten el estado actual del semáforo.
     * Si es true, el semáforo está en rojo y deben contar.
     * @return Un booleano con el estado del semáforo (true = rojo).
     */
    @GetMapping("/estado-semaforo")
    public ResponseEntity<Boolean> getEstadoSemaforo() {
        System.out.println("getEstadoSemaforo");
        boolean estado = camaraService.getEstadoSemaforo();
        return ResponseEntity.ok(estado);
    }

    /**
     * Endpoint para que las cámaras envíen el conteo de coches.
     * @param camaraResponseDTO DTO con el conteo de coches y la ID de la cámara.
     * @return Una respuesta HTTP indicando que la operación fue exitosa.
     */
    @PostMapping("/conteo")
    public ResponseEntity<String> postConteo(@RequestBody CamaraResponseDTO camaraResponseDTO) {
        System.out.println("postConteo");
        camaraService.guardarConteo(camaraResponseDTO);
        return ResponseEntity.ok("Conteo de coches recibido y guardado.");
    }
    @PostMapping("/upload-image")
    public ResponseEntity<String> uploadImage(@RequestBody ImageUploadDTO imageDTO) {
        camaraService.updateLatestImage(imageDTO);
        return ResponseEntity.ok("Imagen recibida y actualizada para la cámara " + imageDTO.getCamara() + ".");
    }

    @PostMapping("/receive-data")
    public ResponseEntity<String> receiveCameraData(@RequestBody CombinedCameraDataDTO combinedDataDTO) {
        System.out.println("Recibiendo datos combinados de la cámara...");

        // 1. Manejar el conteo de coches
        CamaraResponseDTO conteoDTO = new CamaraResponseDTO();
        conteoDTO.setCamara(combinedDataDTO.getCamara());
        conteoDTO.setNumeroCoches(combinedDataDTO.getConteoCoches());
        camaraService.guardarConteo(conteoDTO);

        // 2. Manejar la imagen
        ImageUploadDTO imageDTO = new ImageUploadDTO();
        imageDTO.setCamara(combinedDataDTO.getCamara());
        imageDTO.setImagen(combinedDataDTO.getBase64Image());
        camaraService.updateLatestImage(imageDTO);

        return ResponseEntity.ok("Datos de conteo e imagen recibidos y procesados para la cámara " + combinedDataDTO.getCamara() + ".");
    }
    @GetMapping("/latest-data/{cameraId}")
    public ResponseEntity<CombinedCameraDataDTO> getLatestCameraData(@PathVariable int cameraId) {
        // Here you would get all the data from your SmartTrafficState
        String imageBase64 = null;
        int conteoCoches = 0;
        boolean activarIA = false;

        if (cameraId == 1) {
            imageBase64 = smartTrafficState.getLatestImageBase64C1();
            conteoCoches = smartTrafficState.getConteoActualC1();
            activarIA = smartTrafficState.isActivarIA();
        } else if (cameraId == 2) {
            imageBase64 = smartTrafficState.getLatestImageBase64C2();
            conteoCoches = smartTrafficState.getConteoActualC2();
            activarIA = smartTrafficState.isActivarIA();
        } else {
            return ResponseEntity.notFound().build();
        }

        // Check if image data is missing before building the DTO
        if (imageBase64 == null) {
            return ResponseEntity.notFound().build();
        }

        // Build and return the new combined DTO
        CombinedCameraDataDTO responseDTO = new CombinedCameraDataDTO();
        responseDTO.setCamara(cameraId);
        responseDTO.setBase64Image(imageBase64);
        responseDTO.setConteoCoches(conteoCoches);
        responseDTO.setActivarIA(activarIA);

        return ResponseEntity.ok(responseDTO);
    }
}