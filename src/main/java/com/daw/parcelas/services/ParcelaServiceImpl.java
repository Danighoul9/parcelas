package com.daw.parcelas.services;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.repository.ParcelaRepository;
import com.daw.parcelas.exceptions.RecursoNoEncontradoException;
import com.daw.parcelas.repository.ProduccionRepository;
import com.daw.parcelas.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
@Service
@Transactional(readOnly = true)
public class ParcelaServiceImpl implements ParcelaService {
    private final ParcelaRepository ParcelaRepository;
    private final SensorRepository sensorRepository;
    private final ProduccionRepository produccionRepository;

    public ParcelaServiceImpl(ParcelaRepository parcelaRepository, SensorRepository sensorRepository, ProduccionRepository produccionRepository) {
        this.ParcelaRepository = parcelaRepository;
        this.sensorRepository = sensorRepository;
        this.produccionRepository = produccionRepository;
    }


    //Lista todas las parcelas
    @Override
    public List<Parcela> listarTodas() {
        return ParcelaRepository.findAll();
    }

    //Busca una parcela por su ID
    @Override
    public Parcela buscarPorId(Long id) {
        return ParcelaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe la parcela con id " + id));
    }

    //Guarda una parcela en la base de datos
    @Override
    @Transactional
    public Parcela guardar(Parcela parcela) {
        return ParcelaRepository.save(parcela);
    }


    //Elimina una parcela por su ID con metodo transaccional
    @Override
    @Transactional
    public void eliminar(Long id) {
        Parcela parcela = buscarPorId(id);
        long sensores = sensorRepository.countByParcelaId(id);
        long producciones = produccionRepository.countByParcelaId(id);
        if (sensores > 0 || producciones > 0) {
            throw new IllegalStateException("No se puede eliminar «%s»: tiene %d sensor(es) y %d producción(es) asociados"
                    .formatted(parcela.getNombre(), sensores, producciones));
        }
        ParcelaRepository.delete(parcela);
    }

    // EXTRA 1: Calcula la superficie total de todas las parcelas
    @Override
    public double calcularSuperficieTotal(List<Parcela> parcelas) {
        return parcelas.stream()
                .mapToDouble(Parcela::getSuperficie)
                .sum();
    }

    //EXTRA 3: Listar parcelas ordenadas por nombre
    @Override
    public List<Parcela> listarOrdenadas() {
        return ParcelaRepository.findAllByOrderByNombreAsc();
    }

    // Para el filtrado de parcelas por nombre y tipo de cultivo
    @Override
    public List<Parcela> filtrarParcelasPorNombreYTipo(String nombre, String tipo) {
        // Si el tipo es "TODOS", devolvemos todas las parcelas que contengan el nombre, ignorando mayúsculas y minúsculas
        if ("TODOS".equals(tipo)) {
            return ParcelaRepository.findAllByNombreContainingIgnoreCase(nombre);
            // Si el tipo no es "TODOS", devolvemos las parcelas que contengan el nombre y coincidan con el tipo de cultivo
        }else {
            return ParcelaRepository.findAllByNombreContainingIgnoreCaseAndTipoCultivoEquals(nombre, TipoCultivo.valueOf(tipo));
        }
    }

    // Método para contar el número total de parcelas
    @Override
    public long contar() {
        return ParcelaRepository.count();
    }
}