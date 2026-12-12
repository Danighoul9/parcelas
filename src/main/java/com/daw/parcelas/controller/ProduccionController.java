package com.daw.parcelas.controller;

import com.daw.parcelas.model.*;
import com.daw.parcelas.services.ParcelaServiceImpl;
import com.daw.parcelas.services.ProduccionServiceImpl;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/producciones")
public class ProduccionController {

    private final ProduccionServiceImpl produccionService;
    private final ParcelaServiceImpl parcelaService;

    public ProduccionController(ProduccionServiceImpl produccionService, ParcelaServiceImpl parcelaService) {
        this.produccionService = produccionService;
        this.parcelaService = parcelaService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String producto,
                         @RequestParam(required = false) String calidad,
                         @RequestParam(required = false) Long parcelaId,
                         Model model) {

        if (producto == null) producto = "TODOS";
        if (calidad == null) calidad = "TODOS";

        List<Produccion> producciones = produccionService.filtrarPorProductoCalidadYParcela(producto, calidad, parcelaId);

        model.addAttribute("producciones", producciones);
        model.addAttribute("producto", producto);
        model.addAttribute("calidad", calidad);
        model.addAttribute("produccionesTotal", producciones.size());
        model.addAttribute("totalKilos", produccionService.calcularTotalKilos(producciones));
        model.addAttribute("productos", Producto.values());
        model.addAttribute("calidades", Calidad.values());
        model.addAttribute("parcelas", parcelaService.listarTodas());
        model.addAttribute("parcelaId", parcelaId);

        return "producciones/lista";
    }

    @GetMapping("/nueva")
    public String nueva(@RequestParam(required = false) Long parcela, Model model) {
        Produccion produccion = new Produccion();
        produccion.setFechaRecoleccion(LocalDate.now());

        if (parcela != null) {
            produccion.setParcela(parcelaService.buscarPorId(parcela));
        }

        model.addAttribute("produccion", produccion);
        model.addAttribute("productos", Producto.values());
        model.addAttribute("calidades", Calidad.values());
        // Cargar las parcelas para el formulario
        model.addAttribute("parcelas", parcelaService.listarTodas());
        model.addAttribute("parcelaFijada", parcela);

        return "producciones/formulario";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute("produccion") Produccion produccion, BindingResult errores,
                          @RequestParam("parcelaId") Long parcelaId,
                          Model model) {
        if (errores.hasErrors()) {
            model.addAttribute("productos", Producto.values());
            model.addAttribute("calidades", Calidad.values());
            model.addAttribute("parcelas", parcelaService.listarTodas());
            return "producciones/formulario";
        }

        produccion.setParcela(parcelaService.buscarPorId(parcelaId));
        produccionService.guardar(produccion);
        return "redirect:/producciones";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("produccion", produccionService.buscarPorId(id));
        return "producciones/detalle";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        produccionService.eliminar(id);
        return "redirect:/producciones";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("produccion",produccionService.buscarPorId(id));
        model.addAttribute("productos", Producto.values());
        model.addAttribute("calidades", Calidad.values());
        model.addAttribute("parcelas", parcelaService.listarTodas());
        return "producciones/formulario";
    }
}