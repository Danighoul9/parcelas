package com.daw.parcelas.repository;

import com.daw.parcelas.model.Lectura;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.Optional;

public interface LecturaRepository extends JpaRepository<Lectura, Long> {

    Optional<Lectura> findFirstBySensorIdOrderByFechaHoraDesc(Long sensorId);

    long countBySensorId(Long sensorId);

    //consulta para borrar las lecturas de sensor
    @Modifying
    @Query("DELETE FROM Lectura l WHERE l.sensor.id = :sensorId")
    int borrarPorSensor(@Param("sensorId") Long sensorId);


    //CONSOLUTAS PARA FILTRADO
    //Consulta para obtener las lecturas de un sensor entre dos fechas
    Page<Lectura> findAllBySensorIdAndFechaHoraBetween(
            Long sensorId, LocalDateTime desde, LocalDateTime hasta, Pageable pageable);

    //Consulta para obtener todas las lecturas de un sensor
    Page<Lectura> findAllBySensorId(Long sensorId, Pageable pageable);

    //Consulta para obtener todas las lecturas ordenadas por fecha y hora descendente sin sensor procedente
    Page<Lectura> findAllByOrderByFechaHoraDesc(Pageable pageable);
}
