package com.hack.on.demo.SmartTraffic.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "data_camera")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DatosCamera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_carros", nullable = false)
    private Integer numeroCarros;

    @Column(name = "id_camara", nullable = false)
    private Integer idCamara; // Use a single column to identify the camera

    @Column(name = "fech_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    @PrePersist
    protected void prePersist() {
        if (this.fechaRegistro == null) {
            this.fechaRegistro = LocalDateTime.now();
        }
    }
}