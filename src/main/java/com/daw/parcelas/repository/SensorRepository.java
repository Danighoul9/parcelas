package com.daw.parcelas.repository;

import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorRepository extends JpaRepository<Sensor, Long> {

    List<Sensor> findAllByTipoEquals(TipoSensor tipoSensor);

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByNameContainingIgnoreCase(String name);

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByNameContainingIgnoreCaseAndTipoEquals( String name, TipoSensor tipo);

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByNameContainingIgnoreCaseAndParcelaId(String name, Long parcelaId);

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByNameContainingIgnoreCaseAndTipoEqualsAndParcelaId(String name, TipoSensor tipo, Long parcelaId);

    List<Sensor> findAllByParcelaId(Long parcelaId);

    List<Sensor> findByParcelaIdOrderByCodigoAsc(Long parcelaId);

    long countByParcelaId(Long parcelaId);

    Optional<Sensor> findByCodigoIgnoreCase(String codigo);
}
