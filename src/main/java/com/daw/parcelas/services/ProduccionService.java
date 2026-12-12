package com.daw.parcelas.services;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;

import java.util.List;

public interface ProduccionService {
    List<Produccion> listarTodas();
    Produccion buscarPorId(Long id);
    Produccion guardar(Produccion produccion);
    void eliminar(Long id);
    List<Produccion> getByParcelaId(Long parcelaId);

    // Métodos para contar producciones por calidad y obtener las últimas
    long contarPorCalidad(Calidad calidad);
    List<Produccion> ultimas();

    //Metodo para calcular el total de kilos de una lista de producciones
    double calcularTotalKilos(List<Produccion> producciones);
    // Filtrar producciones por producto y calidad
    List<Produccion> filtrarPorProductoCalidadYParcela(String producto, String calidad, Long parcelaId);
}