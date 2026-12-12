package com.daw.parcelas.controller;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.services.ParcelaService;
import com.daw.parcelas.services.ParcelaServiceImpl;
import com.daw.parcelas.services.ProduccionService;
import com.daw.parcelas.services.SensorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/parcelas")
public class ParcelaController {


    private final ParcelaServiceImpl parcelaService;
    private final SensorService sensorService;
    private final ProduccionService produccionService;

    public ParcelaController(ParcelaServiceImpl parcelaService, SensorService sensorService, ProduccionService produccionService
    ) {
        this.parcelaService = parcelaService;
        this.sensorService = sensorService;
        this.produccionService = produccionService;
    }

    /**
     * Antiguo método listar, ahora se filtra por nombre y tipo de cultivo
     *
     * @GetMapping public String listar(Model model) {
     * //Obtenemos todas las parcelas con ayuda del metodo .listarTodas() del servicio
     * // model.addAttribute("parcelas", parcelaService.listarTodas());
     * <p>
     * //ACTUALIZACIÓN: Ahora se listan las parcelas ordenadas por nombre, esto es el EXTRA 3
     * model.addAttribute("parcelas", parcelaService.listarOrdenadas());
     * //Añadimos lo de superficie total al metodo para pasarselo a la vista, esto es el EXTRA 1
     * model.addAttribute("superficieTotal", parcelaService.calcularSuperficieTotal());
     * return "parcelas/lista"; // → templates/parcelas/lista.html
     * }
     */

    // Metodo listar actualizado para filtrar por nombre y tipo de cultivo
    // Este es el que deberia de haber sido el extra 2 de filtrado en la anterior practica
    // pero en su momento no supimos hacerlo
    @GetMapping
    public String listar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) String tipo, Model model) {
        if (q == null) q = "";
        if (tipo == null) tipo = "TODOS";

        var parcelas = parcelaService.filtrarParcelasPorNombreYTipo(q, tipo);

        //Pasárselos a la vista
        model.addAttribute("parcelas", parcelas);
        var tipos = TipoCultivo.values();
        model.addAttribute("tipos", tipos);
        model.addAttribute("q", q);
        model.addAttribute("tipo", tipo);
        model.addAttribute("superficieTotal", parcelaService.calcularSuperficieTotal(parcelas));
        return "parcelas/lista"; // → templates/parcelas/lista.html
    }


    //PARTE DE MIRIAN GONZÁLEZ RODRÍGUEZ

    @GetMapping("/nueva")
    public String nueva(Model model) {
        //Creamos un nuevo objeto Parcela y lo añadimos al modelo para que el formulario pueda rellenarlo
        model.addAttribute("parcela", new Parcela());
        return "parcelas/formulario"; // → templates/parcelas/formulario.html
    }

    //Metodo para guardar una nueva parcela, con validaciones y redirección a la lista de parcelas
    @PostMapping
    public String guardar(@Valid @ModelAttribute("parcela") Parcela parcela, BindingResult errores, Model model) {
        if (errores.hasErrors()) {
            model.addAttribute("tipos", TipoCultivo.values());
            return "parcelas/formulario";// Si hay errores, volvemos al formulario con los errores y los tipos de cultivo
        }
        parcelaService.guardar(parcela);
        return "redirect:/parcelas";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            parcelaService.eliminar(id);
        } catch (IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", ex.getMessage());
        }
        return "redirect:/parcelas";
    }

    //Nuevo método para mostrar el detalle de una parcela, incluyendo sus sensores y producciones asociadas
    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        Parcela parcela = parcelaService.buscarPorId(id);
        model.addAttribute("parcela", parcela);
        model.addAttribute("sensores", sensorService.getSensorsByParcelaId(id));
        model.addAttribute("producciones", produccionService.getByParcelaId(id));
        return "parcelas/detalle";
    }

    //EXTRA 4: Editar parcela
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        Parcela parcela = parcelaService.buscarPorId(id);
        model.addAttribute("parcela", parcela);
        return "parcelas/formulario";
    }
}



