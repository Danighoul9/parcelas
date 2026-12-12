package com.daw.parcelas.services;

import com.daw.parcelas.exceptions.RecursoNoEncontradoException;
import com.daw.parcelas.model.Lectura;
import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.repository.LecturaRepository;
import com.daw.parcelas.repository.SensorRepository;
import jakarta.transaction.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SensorServiceImpl implements SensorService {

    private static final Logger logger = LoggerFactory.getLogger(SensorServiceImpl.class);

    private final SensorRepository sensorRepository;
    private final LecturaRepository lecturaRepository;

    public SensorServiceImpl(SensorRepository sensorRepository,LecturaRepository lecturaRepository1) {
        this.sensorRepository = sensorRepository;
        this.lecturaRepository = lecturaRepository1;
    }


    @Override
    public List<Sensor> getAllSensors() {
        return sensorRepository.findAll();
    }


    @Override
    public List<Sensor> getAllSensorsByNameTipoAndParcelaId(String name, String tipo, Long parcelaId) {

        if (parcelaId == null) {
            if ("TODOS".equals(tipo)) {
                return sensorRepository.findAllByNameContainingIgnoreCase(name);
            } else {
                return sensorRepository.findAllByNameContainingIgnoreCaseAndTipoEquals(name, TipoSensor.valueOf(tipo));
            }
        } else {
            if ("TODOS".equals(tipo)) {
                return sensorRepository.findAllByNameContainingIgnoreCaseAndParcelaId(name, parcelaId);
            } else {
                return sensorRepository.findAllByNameContainingIgnoreCaseAndTipoEqualsAndParcelaId(name, TipoSensor.valueOf(tipo), parcelaId);
            }
        }
    }

    @Override
    public Sensor getSensorById(Long id) {
        return sensorRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException("Sensor con id " +
                                id + " no encontrado"));
    }

    @Override
    @Transactional
    public void saveSensor(Sensor sensor) {
        sensorRepository.save(sensor);
    }

    @Override
    @Transactional
    public int deleteSensorById(Long id) {
        Sensor sensor = getSensorById(id);
        int borradas = lecturaRepository.borrarPorSensor(id);
        sensorRepository.delete(sensor);
        return borradas;
    }


    @Override
    public List<Sensor> getSensorsByParcelaId(Long parcelaId) {
        return sensorRepository.findByParcelaIdOrderByCodigoAsc(parcelaId);
    }
    // Implementación del método para obtener todas las lecturas independientemente del sensor
    @Override
    public Page<Lectura> getAllLecturas(Pageable pageable) {
        return lecturaRepository.findAllByOrderByFechaHoraDesc(pageable);
    }

    // Implementación del método para obtener las lecturas de un sensor entre dos fechas
    @Override
    public Page<Lectura> findAllLecturasBySensorIdBetweenFechaHora(Long sensorId, LocalDateTime start,
                                                                   LocalDateTime end, Pageable pageable) {
        if (start != null && end != null) {
            return lecturaRepository.findAllBySensorIdAndFechaHoraBetween(sensorId, start, end, pageable);
        }
        return lecturaRepository.findAllBySensorId(sensorId, pageable);
    }

    @Override
    public long contarLecturas(Long sensorId) {
        return lecturaRepository.countBySensorId(sensorId);
    }

    @Override
    public Optional<Lectura> obtenerUltimaLectura(Long sensorId) {
        return lecturaRepository.findFirstBySensorIdOrderByFechaHoraDesc(sensorId);
    }

    // Implementación del método para comprobar si un código de sensor ya está en uso
    @Override
    public boolean codigoEnUso(String codigo, Long id) {
        return sensorRepository.findByCodigoIgnoreCase(codigo)
                .map(sensorExistente -> !sensorExistente.getId().equals(id))
                .orElse(false);
    }


}
