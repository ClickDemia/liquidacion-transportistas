package com.bastari.liquidacion_transportistas.controller;

import com.bastari.liquidacion_transportistas.model.MonedaModel;
import com.bastari.liquidacion_transportistas.model.PrestamoModel;
import com.bastari.liquidacion_transportistas.model.TransportistaModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.ArrayList;

@Controller
@RequestMapping("/prestamos")
public class PrestamoController {

    @GetMapping
    public String listPrestamos(Model model) {
        model.addAttribute("prestamos", new ArrayList<PrestamoModel>());
        return "prestamo-list";
    }

    @GetMapping("/nuevo")
    public String newPrestamoForm(Model model) {
        prepararModeloFormulario(model, new PrestamoModel(), null, null);
        return "prestamo-form";
    }

    @PostMapping("/buscar-cuit")
    public String buscarTransportistaPorCuit(@RequestParam("cuit") String cuit, Model model) {
        String cuitBuscado = cuit == null ? "" : cuit.trim();
        TransportistaModel transportistaEncontrado = null;

        if (!cuitBuscado.isEmpty()) {
            String cuitNormalizado = normalizarCuit(cuitBuscado);
            for (TransportistaModel transportista : TransportistaController.getTransportistas()) {
                if (cuitNormalizado.equals(normalizarCuit(transportista.getCuit()))) {
                    transportistaEncontrado = transportista;
                    break;
                }
            }
        }

        if (transportistaEncontrado != null) {
            model.addAttribute("transportistaEncontrado", transportistaEncontrado);
            model.addAttribute("transportistaSeleccionadoId", transportistaEncontrado.getId());
            model.addAttribute("mensajeBusqueda", null);
        } else {
            model.addAttribute("transportistaEncontrado", null);
            model.addAttribute("transportistaSeleccionadoId", null);
            model.addAttribute("mensajeBusqueda", "No se encontró un transportista con ese CUIT.");
        }

        model.addAttribute("cuitBusqueda", cuitBuscado);
        prepararModeloFormulario(model, new PrestamoModel(), null, cuitBuscado);
        return "prestamo-form";
    }

    @PostMapping
    public String savePrestamo(@ModelAttribute PrestamoModel prestamo, @RequestParam(value = "transportistaId", required = false) Long transportistaId,
                               @RequestParam(name = "monedaCodigo", required = false) String monedaCodigo) {
        TransportistaModel found = null;
        if (transportistaId != null) {
            for (TransportistaModel t : TransportistaController.getTransportistas()) {
                if (t.getId() != null && t.getId().equals(transportistaId)) {
                    found = t;
                    break;
                }
            }
        }
        prestamo.setTransportista(found);
        if (prestamo.getFechaOtorgamiento() == null) {
            prestamo.setFechaOtorgamiento(LocalDate.now());
        }
        if (monedaCodigo != null) {
            MonedaModel monedaSeleccionada = MonedaController.getMonedas().stream()
                    .filter(mon -> monedaCodigo.equalsIgnoreCase(mon.getCodigoMoneda()))
                    .findFirst()
                    .orElse(new MonedaModel(monedaCodigo, 1.0));
            prestamo.setMoneda(monedaSeleccionada);
        }
        return "redirect:/prestamos";
    }

    private void prepararModeloFormulario(Model model, PrestamoModel prestamo, Long transportistaSeleccionadoId, String cuitBusqueda) {
        model.addAttribute("prestamo", prestamo);
        model.addAttribute("transportistas", TransportistaController.getTransportistas());
        model.addAttribute("transportistaSeleccionadoId", transportistaSeleccionadoId);
        model.addAttribute("cuitBusqueda", cuitBusqueda);
        if (!model.containsAttribute("transportistaEncontrado")) {
            model.addAttribute("transportistaEncontrado", null);
        }
        if (!model.containsAttribute("mensajeBusqueda")) {
            model.addAttribute("mensajeBusqueda", null);
        }

        model.addAttribute("monedas", MonedaController.getMonedas());
    }

    private String normalizarCuit(String cuit) {
        if (cuit == null) {
            return "";
        }
        return cuit.replace("-", "").replace(" ", "").trim();
    }
}
