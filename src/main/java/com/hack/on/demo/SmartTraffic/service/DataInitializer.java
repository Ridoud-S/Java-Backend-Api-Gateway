package com.hack.on.demo.SmartTraffic.service;

import com.hack.on.demo.SmartTraffic.model.entity.DatosCamera;
import com.hack.on.demo.SmartTraffic.model.entity.DatosPlc;
import com.hack.on.demo.SmartTraffic.repository.DatosCamaraRepository;
import com.hack.on.demo.SmartTraffic.repository.DatosPlcRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private DatosCamaraRepository datosCamaraRepository;

    @Autowired
    private DatosPlcRepository datosPlcRepository;

    @Override
    public void run(String... args) throws Exception {
        // Inicialización de datos para DatosCamera
        System.out.println("Cargando datos de prueba para la cámara...");

        // Simular 25 registros de conteo de coches
        // Tráfico bajo en la mañana
        datosCamaraRepository.save(new DatosCamera(null, 5, 1, LocalDateTime.of(2025, 9, 25, 8, 0)));
        datosCamaraRepository.save(new DatosCamera(null, 3, 2, LocalDateTime.of(2025, 9, 25, 8, 1)));
        datosCamaraRepository.save(new DatosCamera(null, 8, 1, LocalDateTime.of(2025, 9, 25, 8, 2)));
        datosCamaraRepository.save(new DatosCamera(null, 6, 2, LocalDateTime.of(2025, 9, 25, 8, 3)));

        // Pico de tráfico al mediodía
        datosCamaraRepository.save(new DatosCamera(null, 25, 1, LocalDateTime.of(2025, 9, 25, 12, 0)));
        datosCamaraRepository.save(new DatosCamera(null, 15, 2, LocalDateTime.of(2025, 9, 25, 12, 1)));
        datosCamaraRepository.save(new DatosCamera(null, 30, 1, LocalDateTime.of(2025, 9, 25, 12, 2)));
        datosCamaraRepository.save(new DatosCamera(null, 20, 2, LocalDateTime.of(2025, 9, 25, 12, 3)));
        datosCamaraRepository.save(new DatosCamera(null, 28, 1, LocalDateTime.of(2025, 9, 25, 12, 4)));
        datosCamaraRepository.save(new DatosCamera(null, 18, 2, LocalDateTime.of(2025, 9, 25, 12, 5)));
        datosCamaraRepository.save(new DatosCamera(null, 32, 1, LocalDateTime.of(2025, 9, 25, 12, 6)));
        datosCamaraRepository.save(new DatosCamera(null, 22, 2, LocalDateTime.of(2025, 9, 25, 12, 7)));

        // Tráfico bajando en la tarde
        datosCamaraRepository.save(new DatosCamera(null, 15, 1, LocalDateTime.of(2025, 9, 25, 16, 0)));
        datosCamaraRepository.save(new DatosCamera(null, 10, 2, LocalDateTime.of(2025, 9, 25, 16, 1)));
        datosCamaraRepository.save(new DatosCamera(null, 10, 1, LocalDateTime.of(2025, 9, 25, 16, 2)));
        datosCamaraRepository.save(new DatosCamera(null, 8, 2, LocalDateTime.of(2025, 9, 25, 16, 3)));
        datosCamaraRepository.save(new DatosCamera(null, 7, 1, LocalDateTime.of(2025, 9, 25, 16, 4)));
        datosCamaraRepository.save(new DatosCamera(null, 5, 2, LocalDateTime.of(2025, 9, 25, 16, 5)));
        datosCamaraRepository.save(new DatosCamera(null, 5, 1, LocalDateTime.of(2025, 9, 25, 16, 6)));
        datosCamaraRepository.save(new DatosCamera(null, 4, 2, LocalDateTime.of(2025, 9, 25, 16, 7)));
        datosCamaraRepository.save(new DatosCamera(null, 3, 1, LocalDateTime.of(2025, 9, 25, 16, 8)));

        // Inicialización de datos para DatosPlc
        System.out.println("Cargando datos de prueba para el PLC...");

        // Simular 4 ciclos de semáforo
        datosPlcRepository.save(new DatosPlc(null, 30, 25, false, LocalDateTime.of(2025, 9, 25, 8, 10)));
        datosPlcRepository.save(new DatosPlc(null, 25, 35, true, LocalDateTime.of(2025, 9, 25, 10, 30)));
        datosPlcRepository.save(new DatosPlc(null, 45, 50, false, LocalDateTime.of(2025, 9, 25, 13, 0)));
        datosPlcRepository.save(new DatosPlc(null, 20, 25, true, LocalDateTime.of(2025, 9, 25, 17, 15)));
    }
}