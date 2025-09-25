package com.hack.on.demo.SmartTraffic.repository;

import com.hack.on.demo.SmartTraffic.model.entity.DatosCamera;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DatosCamaraRepository extends JpaRepository<DatosCamera, Long> {

    // Método para obtener el último conteo de una cámara específica
    Optional<DatosCamera> findTopByIdCamaraOrderByFechaRegistroDesc(Integer idCamara);

    // Consulta para agrupar el tráfico total por día
    @Query(value = "SELECT DAY(dc.fech_registro), SUM(dc.numero_carros) " +
            "FROM data_camera dc " +
            "WHERE MONTH(dc.fech_registro) = :month AND YEAR(dc.fech_registro) = :year " +
            "GROUP BY DAY(dc.fech_registro) ORDER BY DAY(dc.fech_registro) ASC", nativeQuery = true)
    List<Object[]> findGroupedDataByDay(int month, int year);

    // Consulta para agrupar el tráfico total por hora
    @Query(value = "SELECT HOUR(dc.fech_registro), SUM(dc.numero_carros) " +
            "FROM data_camera dc " +
            "WHERE MONTH(dc.fech_registro) = :month AND YEAR(dc.fech_registro) = :year " +
            "GROUP BY HOUR(dc.fech_registro) ORDER BY HOUR(dc.fech_registro) ASC", nativeQuery = true)
    List<Object[]> findGroupedDataByHour(int month, int year);

}