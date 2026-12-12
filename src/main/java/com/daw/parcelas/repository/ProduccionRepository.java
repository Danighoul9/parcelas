package com.daw.parcelas.repository;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduccionRepository extends JpaRepository<Produccion, Long> {
    List<Produccion> findAllByOrderByFechaRecoleccionDesc();
    List<Produccion> findByProductoOrderByFechaRecoleccionDesc(Producto producto);
    List<Produccion> findByCalidadOrderByFechaRecoleccionDesc(Calidad calidad);
    List<Produccion> findByProductoAndCalidadOrderByFechaRecoleccionDesc(Producto producto, Calidad calidad);
    long countByCalidad(Calidad calidad);
    List<Produccion> findTop5ByOrderByFechaRecoleccionDesc();

    List<Produccion> findByParcelaIdOrderByFechaRecoleccionDesc(Long parcelaId);

    // Relacion ManyToOne con la clase Parcela metodos para buscar producciones por parcela
    long countByParcelaId(Long parcelaId);


    List<Produccion> findByProductoAndParcelaIdOrderByFechaRecoleccionDesc(Producto producto, Long parcelaId);
    List<Produccion> findByCalidadAndParcelaIdOrderByFechaRecoleccionDesc(Calidad calidad, Long parcelaId);
    List<Produccion> findByProductoAndCalidadAndParcelaIdOrderByFechaRecoleccionDesc(Producto producto, Calidad calidad, Long parcelaId);
}
