package com.bastari.liquidacion_transportistas.controller;

import com.bastari.liquidacion_transportistas.model.TransportistaModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/transportistas")
public class TransportistaController {

    @GetMapping
    public String listTransportistas(Model model) {
        model.addAttribute("transportistas", new ArrayList<TransportistaModel>());
        return "transportista-list";
    }

    @GetMapping("/nuevo")
    public String newTransportistaForm(Model model) {
        model.addAttribute("transportista", new TransportistaModel());
        return "transportista-form";
    }

    @PostMapping
    public String saveTransportista(@ModelAttribute TransportistaModel transportista) {
        return "redirect:/transportistas";
    }

    // Expose transportistas for other controllers (simple in-memory sharing)
    public static List<TransportistaModel> getTransportistas() {
        return new ArrayList<>();
    }
}
