package com.daw.parcelas.services;


import com.daw.parcelas.model.Sensor;

import java.util.List;

public interface SensorService {

    List<Sensor> getAllSensors();
    List<Sensor> getAllSensorsByNameAndTipo(String name, String tipo);
    Sensor getSensorById(Long id);
    void saveSensor(Sensor sensor);
    void deleteSensorById(Long id);
    List<Sensor> getSensorsByParcelaId(Long parcelaId);

}