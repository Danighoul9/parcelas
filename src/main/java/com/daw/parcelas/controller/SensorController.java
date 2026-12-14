package com.daw.parcelas.controller;



import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.services.ParcelaService;
import com.daw.parcelas.services.SensorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/sensors")
public class SensorController {

    private final SensorService sensorService;
    private final ParcelaService parcelaService;

    public SensorController(SensorService sensorService, ParcelaService parcelaService) {
        this.sensorService = sensorService;
        this.parcelaService = parcelaService;
    }

    @GetMapping
    public String getAllSensors(@RequestParam(required = false) String q,
                                @RequestParam(required = false) String tipo,
                                @RequestParam(required = false) Long parcelaId,
                                Model model) {
        //Obtener los sensores
        if (q == null) q = "";
        if (tipo == null) tipo = "TODOS";

        var sensors = sensorService.getAllSensorsByNameTipoAndParcelaId(q, tipo, parcelaId);
        //Pasárselos a la vista
        model.addAttribute("sensors", sensors);
        var tipos = TipoSensor.values();
        model.addAttribute("tipos", tipos);
        model.addAttribute("q", q);
        model.addAttribute("tipo", tipo);
        model.addAttribute("parcelas", parcelaService.listarTodas());
        model.addAttribute("parcelaId", parcelaId);
        return "sensores/lista";
    }

    @GetMapping("/{id}")
    public String getSensorById(@PathVariable Long id, Model model) {
        var sensor = sensorService.getSensorById(id);
        model.addAttribute("sensor", sensor);
        model.addAttribute("numeroLecturas", sensorService.contarLecturas(id));//Añadimos el numero de lecturas a la vista
        model.addAttribute("ultimaLectura",
                sensorService.obtenerUltimaLectura(id).orElse(null));//Añadimos la ultima lectura a la vista, si no hay ninguna se pasa null
        return "sensores/detalle";
    }

    @GetMapping("/new")
    public String newSensor(@RequestParam(required = false) Long parcela, Model model) {
        Sensor sensor = new Sensor();

        sensor.setFechaInstalacion(LocalDate.now());

        if (parcela != null) {
            sensor.setParcela(parcelaService.buscarPorId(parcela));
        }

        model.addAttribute("sensor", sensor);
        model.addAttribute("tipos", TipoSensor.values());
        // Cargar las parcelas para el formulario
        model.addAttribute("parcelas", parcelaService.listarTodas());
        model.addAttribute("parcelaFijada", parcela);
        return "sensores/formulario";
    }

    @GetMapping("/update/{id}")
    public String updateSensor(@PathVariable Long id, Model model) {
        var sensor = sensorService.getSensorById(id);
        var tipos = TipoSensor.values();
        model.addAttribute("tipos", tipos);
        model.addAttribute("sensor", sensor);
        model.addAttribute("parcelas", parcelaService.listarTodas());
        return "sensores/formulario";
    }

    @PostMapping
    public String saveSensor(@Valid Sensor sensor, BindingResult errors,
                             @RequestParam("parcelaId") Long parcelaId,
                             Model model) {

        //Transformar el código a mayúsculas
        if (sensor.getCodigo() != null) {
            sensor.setCodigo(sensor.getCodigo().toUpperCase());
        }

        // Validar si el código del sensor ya está en uso, excluyendo el sensor actual si se está editando
        if (sensorService.codigoEnUso(sensor.getCodigo(), sensor.getId())) {
            errors.rejectValue("codigo", "sensor.codigo.duplicado",
                    "Ya existe un sensor con ese código");
        }

        if (errors.hasErrors() || parcelaId == null) {
            model.addAttribute("tipos", TipoSensor.values());
            model.addAttribute("parcelas", parcelaService.listarTodas());
            return "sensores/formulario";
        }

        sensor.setParcela(parcelaService.buscarPorId(parcelaId));
        sensorService.saveSensor(sensor);
        return "redirect:/sensors";
    }

    @PostMapping("/delete/{id}")
    public String deleteSensor(@PathVariable Long id) {
        sensorService.deleteSensorById(id);
        return "redirect:/sensors";
    }



    // --- LECTURAS ---
    @GetMapping("/lecturas")
    public String getLecturas(
            @RequestParam(required = false) Long id,
            @RequestParam(required = false) LocalDateTime start,
            @RequestParam(required = false) LocalDateTime end,
            @PageableDefault(size = 20, sort = "fechaHora",
                    direction = Sort.Direction.DESC) Pageable pageable,
            Model model) {

        model.addAttribute("sensors", sensorService.getAllSensors());
        model.addAttribute("id", id);
        model.addAttribute("start", start);
        model.addAttribute("end", end);

        if (id == null) {
            model.addAttribute("lecturas", sensorService.getAllLecturas(pageable));
        } else {
            model.addAttribute("sensor", sensorService.getSensorById(id));
            model.addAttribute("lecturas", sensorService.findAllLecturasBySensorIdBetweenFechaHora(
                    id, start, end, pageable));
        }

        return "lecturas/lista";
    }

}