package com.daw.parcelas.repository;

import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorRepository extends JpaRepository<Sensor, Long> {

    public List<Sensor> findAllByTipoEquals(TipoSensor tipoSensor);
    public List<Sensor> findAllByNameContainingIgnoreCase(String name);
    public List<Sensor> findAllByNameContainingIgnoreCaseAndTipoEquals(String name, TipoSensor tipo);

    // Relacion ManyToOne con la clase Parcela metodos para buscar sensores por parcela
    List<Sensor> findByParcelaIdOrderByCodigoAsc(Long parcelaId);
    long countByParcelaId(Long parcelaId);
    Optional<Sensor> findByCodigoIgnoreCase(String codigo);



}