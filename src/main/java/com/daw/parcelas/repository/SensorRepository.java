package com.daw.parcelas.repository;

import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorRepository extends JpaRepository<Sensor, Long> {
     //Filtros para buscar sensores por nombre, tipo y parcela

    List<Sensor> findAllByTipoEquals(TipoSensor tipoSensor);
    //EntityGraph para evitar el problema de N+1 al cargar la relación ManyToOne con Parcela

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByNameContainingIgnoreCase(String name);

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByNameContainingIgnoreCaseAndTipoEquals( String name, TipoSensor tipo);

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByNameContainingIgnoreCaseAndParcelaId(String name, Long parcelaId);

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByNameContainingIgnoreCaseAndTipoEqualsAndParcelaId(String name, TipoSensor tipo, Long parcelaId);

    List<Sensor> findAllByParcelaId(Long parcelaId);

    // Relacion ManyToOne con la clase Parcela metodos para buscar sensores por parcela

    List<Sensor> findByParcelaIdOrderByCodigoAsc(Long parcelaId);

    long countByParcelaId(Long parcelaId);

    Optional<Sensor> findByCodigoIgnoreCase(String codigo);
}
