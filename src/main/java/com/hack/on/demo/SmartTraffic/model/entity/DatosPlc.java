package com.hack.on.demo.SmartTraffic.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Table(name = "data_plc")
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class DatosPlc {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "tiempo_en_rojo_segundos",nullable = false)
    private int tiempoRojoSegundos;
    @Column(name = "tiempo_en_verde_segundos",nullable = false)
    private int tiempoVerdeSegundos;
    @Column(name = "estado_actual",nullable = false)
    private boolean estadoActual;
    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    @PrePersist
    public void prePersist(){
        if(fechaRegistro == null){
            fechaRegistro = LocalDateTime.now();
        }
    }

}
