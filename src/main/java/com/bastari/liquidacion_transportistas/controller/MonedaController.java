package com.bastari.liquidacion_transportistas.controller;

import com.bastari.liquidacion_transportistas.model.MonedaModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/monedas")
public class MonedaController {

    @GetMapping
    public String listMonedas(Model model) {
        model.addAttribute("monedas", getMonedas());
        return "moneda-list";
    }

    @GetMapping("/nuevo")
    public String newMonedaForm(Model model) {
        model.addAttribute("moneda", new MonedaModel());
        model.addAttribute("isEdit", false);
        return "moneda-form";
    }

    @GetMapping("/editar")
    public String editMonedaForm(@RequestParam("codigo") String codigo, Model model) {
        MonedaModel moneda = getMonedas().stream()
                .filter(m -> m.getCodigoMoneda().equalsIgnoreCase(codigo))
                .findFirst()
                .orElse(new MonedaModel());
        model.addAttribute("moneda", moneda);
        model.addAttribute("isEdit", true);
        return "moneda-form";
    }

    public static List<MonedaModel> getMonedas() {
        return Arrays.asList(
                new MonedaModel("ARS", 1.0),
                new MonedaModel("USD", 1.0)
        );
    }

    @PostMapping
    public String saveMoneda(@ModelAttribute MonedaModel moneda) {
        return "redirect:/monedas";
    }

    @PostMapping("/editar")
    public String updateMoneda(@ModelAttribute MonedaModel moneda) {
        return "redirect:/monedas";
    }
}
