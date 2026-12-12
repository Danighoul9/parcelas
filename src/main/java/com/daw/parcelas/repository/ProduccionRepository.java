package com.daw.parcelas.repository;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.EntityGraph;

import java.util.List;

public interface ProduccionRepository extends JpaRepository<Produccion, Long> {
    //EntityGraph para evitar el problema de N+1 al cargar la relación ManyToOne con Parcela
    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findAllByOrderByFechaRecoleccionDesc();

    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findByProductoOrderByFechaRecoleccionDesc(Producto producto);

    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findByCalidadOrderByFechaRecoleccionDesc(Calidad calidad);

    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findByProductoAndCalidadOrderByFechaRecoleccionDesc(
            Producto producto, Calidad calidad);

    long countByCalidad(Calidad calidad);
    List<Produccion> findTop5ByOrderByFechaRecoleccionDesc();
    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findByParcelaIdOrderByFechaRecoleccionDesc(Long parcelaId);

    // Relacion ManyToOne con la clase Parcela metodos para buscar producciones por parcela
    long countByParcelaId(Long parcelaId);
    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findByProductoAndParcelaIdOrderByFechaRecoleccionDesc(Producto producto, Long parcelaId);
    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findByCalidadAndParcelaIdOrderByFechaRecoleccionDesc(Calidad calidad, Long parcelaId);
    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findByProductoAndCalidadAndParcelaIdOrderByFechaRecoleccionDesc(Producto producto, Calidad calidad, Long parcelaId);
}
