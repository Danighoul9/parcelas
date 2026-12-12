package com.daw.parcelas;

import com.daw.parcelas.model.Lectura;
import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.repository.LecturaRepository;
import com.daw.parcelas.repository.SensorRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

// Spring ejecuta esta clase al iniciar la aplicación.
@Component
public class GeneradorLecturas implements CommandLineRunner {

    // Repositorio para guardar y consultar lecturas.
    private final LecturaRepository lecturaRepository;
    private final SensorRepository sensorRepository;

    public GeneradorLecturas(LecturaRepository lecturaRepository, SensorRepository sensorRepository) {
        this.lecturaRepository = lecturaRepository;
        this.sensorRepository = sensorRepository;
    }

    // Este método se ejecuta al arrancar la aplicación.
    // String... args lo requiere CommandLineRunner; no hace falta usarlo.
    @Override
    public void run(String... args) {
        // Si ya hay lecturas, no genera más para evitar duplicarlas.
        if (lecturaRepository.count() > 0) {
            return;
        }

        // Busca los sensores que hay guardados en la base de datos.
        List<Sensor> sensores = sensorRepository.findAll();

        // Sin sensores no se pueden asignar las lecturas.
        if (sensores.isEmpty()) {
            throw new IllegalStateException("No hay sensores para generar lecturas.");
        }

        // Aquí guardaremos las lecturas antes de insertarlas en la base de datos.
        List<Lectura> lecturas = new ArrayList<>();

        // Fecha y hora de la primera lectura.
        LocalDateTime inicio = LocalDateTime.of(2026, 10, 1, 0, 0);

        // Divide 1.000 entre el número de sensores.
        // Con 5 sensores: 200 lecturas para cada uno.
        int porSensor = 1000 / sensores.size();

        // Calcula cuántas lecturas quedan sin repartir exactamente.
        // Con 6 sensores: sobran 4.
        int sobrantes = 1000 % sensores.size();

        // Recorre los sensores para asignar lecturas a cada uno.
        for (int numeroSensor = 0; numeroSensor < sensores.size(); numeroSensor++) {
            Sensor sensor = sensores.get(numeroSensor);

            // Todos reciben la cantidad base de lecturas.
            int cantidad = porSensor;

            // Las sobrantes se asignan de una en una a los primeros sensores.
            // Con 6 sensores: los primeros 4 reciben una lectura extra.
            if (numeroSensor < sobrantes) {
                cantidad++;
            }

            // Crea la cantidad de lecturas que le corresponde a este sensor.
            for (int i = 0; i < cantidad; i++) {
                // Valor normal para temperatura.
                double valor = 18;

                // Si el sensor mide humedad, el valor normal será 30.
                if (sensor.getTipo() == TipoSensor.HUMEDAD) {
                    valor = 30;
                }

                // En la lectura del medio pone un valor anómalo.
                if (i == cantidad / 2) {
                    valor = 40;

                    // Para humedad, la anomalía será 70.
                    if (sensor.getTipo() == TipoSensor.HUMEDAD) {
                        valor = 70;
                    }
                }

                // Crea una lectura: ID automático, fecha, valor y sensor asociado.
                // Cada lectura ocurre una hora después de la anterior.
                lecturas.add(new Lectura(
                        null,
                        inicio.plusHours(i),
                        valor,
                        sensor
                ));
            }
        }

        // Guarda todas las lecturas juntas en la base de datos.
        lecturaRepository.saveAll(lecturas);
    }
}