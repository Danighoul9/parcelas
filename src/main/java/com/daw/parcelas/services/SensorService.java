package com.daw.parcelas.services;


import com.daw.parcelas.model.Lectura;
import com.daw.parcelas.model.Sensor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

import java.time.LocalDateTime;
import java.util.List;

public interface SensorService {

    List<Sensor> getAllSensors();
    List<Sensor> getAllSensorsByNameTipoAndParcelaId(String name, String tipo, Long parcelaId);
    Sensor getSensorById(Long id);
    void saveSensor(Sensor sensor);
    int deleteSensorById(Long id);
    List<Sensor> getSensorsByParcelaId(Long parcelaId);

    //Metodo para obtener todas las lecturas independientemente del sensor
    Page<Lectura> getAllLecturas(Pageable pageable);

    //Metodo para obtener las lecturas de un sensor entre dos fechas
    Page<Lectura> findAllLecturasBySensorIdBetweenFechaHora(
            Long sensorId, LocalDateTime start, LocalDateTime end, Pageable pageable);


    long contarLecturas(Long sensorId);
    Optional<Lectura> obtenerUltimaLectura(Long sensorId);

    // Método para comprobar si un código de sensor ya está en uso, excluyendo un sensor específico por su ID
    boolean codigoEnUso(String codigo, Long id);
}