package com.hack.on.demo.SmartTraffic.repository;

import com.hack.on.demo.SmartTraffic.model.entity.DatosPlc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DatosPlcRepository extends JpaRepository<DatosPlc, Long> {

    // Consulta para obtener el promedio de tiempo en verde
    @Query(value = "SELECT AVG(dp.tiempo_en_verde_segundos) " +
            "FROM data_plc dp " +
            "WHERE MONTH(dp.fecha_registro) = :month AND YEAR(dp.fecha_registro) = :year", nativeQuery = true)
    Double findAverageGreenTime(int month, int year);

    // Consulta para obtener el promedio de tiempo en rojo
    @Query(value = "SELECT AVG(dp.tiempo_en_rojo_segundos) " +
            "FROM data_plc dp " +
            "WHERE MONTH(dp.fecha_registro) = :month AND YEAR(dp.fecha_registro) = :year", nativeQuery = true)
    Double findAverageRedTime(int month, int year);

    // Consulta para obtener el promedio de un ciclo completo (rojo + verde)
    @Query(value = "SELECT AVG(dp.tiempo_en_rojo_segundos + dp.tiempo_en_verde_segundos) " +
            "FROM data_plc dp " +
            "WHERE MONTH(dp.fecha_registro) = :month AND YEAR(dp.fecha_registro) = :year", nativeQuery = true)
    Double findAverageFullCycleTime(int month, int year);

    // Consulta para encontrar el estado más frecuente (rojo o verde)
    // Se usa JPQL porque es más sencillo para la conversión de booleano
    // In DatosPlcRepository.java

    @Query(value = "SELECT CASE WHEN dp.estado_actual = TRUE THEN 'ROJO' ELSE 'VERDE' END, COUNT(*) " +
            "FROM data_plc dp " +
            "WHERE MONTH(dp.fecha_registro) = :month AND YEAR(dp.fecha_registro) = :year " +
            "GROUP BY dp.estado_actual", nativeQuery = true)
    List<Object[]> findMostFrequentState(int month, int year);
}