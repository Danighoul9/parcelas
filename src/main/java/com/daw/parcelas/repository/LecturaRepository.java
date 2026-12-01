package com.daw.parcelas.repository;

import com.daw.parcelas.model.Lectura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface LecturaRepository extends JpaRepository<Lectura, Long> {

    Optional<Lectura> findFirstBySensorIdOrderByFechaHoraDesc(Long sensorId);

    long countBySensorId(Long sensorId);

    //consulta para borrar las lecturas de sensor
    @Modifying
    @Query("DELETE FROM Lectura l WHERE l.sensor.id = :sensorId")
    int borrarPorSensor(@Param("sensorId") Long sensorId);
}
