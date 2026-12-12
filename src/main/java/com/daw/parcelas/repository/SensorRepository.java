package com.daw.parcelas.repository;

import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SensorRepository extends JpaRepository<Sensor, Long> {

    //Filtros para buscar sensores por nombre, tipo y parcela
    public List<Sensor> findAllByTipoEquals(TipoSensor tipoSensor);
    public List<Sensor> findAllByNameContainingIgnoreCase(String name);
    List<Sensor> findAllByNameContainingIgnoreCaseAndTipoEquals(String name, TipoSensor tipo);

    //Añadimos tambien la parcela ahora
    public List<Sensor> findAllByParcelaId(Long parcelaId);
    List<Sensor> findAllByNameContainingIgnoreCaseAndParcelaId(String name, Long parcelaId);
    public List<Sensor> findAllByNameContainingIgnoreCaseAndTipoEqualsAndParcelaId(String name, TipoSensor tipo, Long parcelaId);

    // Relacion ManyToOne con la clase Parcela metodos para buscar sensores por parcela
    List<Sensor> findByParcelaIdOrderByCodigoAsc(Long parcelaId);
    long countByParcelaId(Long parcelaId);
    Optional<Sensor> findByCodigoIgnoreCase(String codigo);



}
