package com.bastari.liquidacion_transportistas.controller;

import com.bastari.liquidacion_transportistas.model.LiquidacionModel;
import com.bastari.liquidacion_transportistas.model.MonedaModel;
import com.bastari.liquidacion_transportistas.model.PrestamoModel;
import com.bastari.liquidacion_transportistas.model.TransportistaModel;
import com.bastari.liquidacion_transportistas.model.VehiculoModel;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/liquidaciones")
public class LiquidacionController {

    @GetMapping
    public String listLiquidaciones(Model model) {
        model.addAttribute("liquidaciones", new ArrayList<LiquidacionModel>());
        return "liquidacion-list";
    }

    @GetMapping("/nueva")
    public String newLiquidacionForm(Model model) {
        model.addAttribute("liquidacion", new LiquidacionModel());
        model.addAttribute("vehiculos", obtenerVehiculos());
        return "liquidacion-form";
    }

    @PostMapping("/buscar-transportista")
    public String buscarTransportista(
            @RequestParam String cuit,
            Model model) {

        TransportistaModel transportista = obtenerTransportistaDemo(cuit);

        model.addAttribute("liquidacion", new LiquidacionModel());
        model.addAttribute("transportistaEncontrado", transportista);
        model.addAttribute("cuitBusqueda", cuit);
        model.addAttribute("vehiculos", obtenerVehiculos());

        return "liquidacion-form";
    }

    @PostMapping("/buscar-prestamos")
    public String buscarPrestamos(
            @RequestParam String cuit,
            Model model) {

        TransportistaModel transportista = obtenerTransportistaDemo(cuit);

        ArrayList<PrestamoModel> prestamosPendientes = new ArrayList<>();
        ArrayList<PrestamoModel> prestamos = transportista.getPrestamos();

        if (prestamos != null && !prestamos.isEmpty()) {
            for (PrestamoModel prestamo : prestamos) {
                if (prestamo.getSaldoPendiente() > 0) {
                    prestamosPendientes.add(prestamo);
                }
            }
        }

        model.addAttribute("liquidacion", new LiquidacionModel());
        model.addAttribute("transportistaEncontrado", transportista);
        model.addAttribute("cuitBusqueda", cuit);
        model.addAttribute("prestamosPendientes", prestamosPendientes);
        model.addAttribute("vehiculos", obtenerVehiculos());

        return "liquidacion-form";
    }

    @PostMapping
    public String saveLiquidacion(
            @ModelAttribute LiquidacionModel liquidacion,
            @RequestParam(value = "cuitBusqueda", required = false) String cuitBusqueda,
            @RequestParam(value = "prestamosSeleccionados", required = false) List<String> prestamosSeleccionados) {

        TransportistaModel transportista = liquidacion.getTransportista();
        if (transportista == null || transportista.getCuit() == null) {
            transportista = obtenerTransportistaDemo(cuitBusqueda);
            liquidacion.setTransportista(transportista);
        }

        if (prestamosSeleccionados != null && !prestamosSeleccionados.isEmpty()) {
            ArrayList<PrestamoModel> prestamosAplicados = new ArrayList<>();
            for (String seleccion : prestamosSeleccionados) {
                try {
                    int indice = Integer.parseInt(seleccion);
                    if (indice >= 0 && indice < transportista.getPrestamos().size()) {
                        prestamosAplicados.add(transportista.getPrestamos().get(indice));
                    }
                } catch (NumberFormatException ignored) {
                    // Ignorar valores no numéricos
                }
            }
            liquidacion.aplicarPrestamosSeleccionados(prestamosAplicados);
        } else {
            liquidacion.aplicarPrestamosSeleccionados(new ArrayList<>());
        }

        return "redirect:/liquidaciones";
    }

    private TransportistaModel obtenerTransportistaDemo(String cuit) {
        TransportistaModel transportista = new TransportistaModel();
        transportista.setCuit(cuit);
        transportista.setApellidoNombre("Transportista Test");
        transportista.setCelular("11 1234 5678");
        transportista.setMail("transporte@example.com");

        MonedaModel moneda = new MonedaModel("ARS", 1.0);

        PrestamoModel prestamoGasolina = new PrestamoModel();
        prestamoGasolina.setConcepto("Anticipo de gasolina");
        prestamoGasolina.setMoneda(moneda);
        prestamoGasolina.setMonto(1200.0);
        prestamoGasolina.setCantidadCuotas(6);
        prestamoGasolina.setCuotaActual(2);
        prestamoGasolina.setSaldoPendiente(800.0);
        prestamoGasolina.setTransportista(transportista);
        transportista.getPrestamos().add(prestamoGasolina);

        PrestamoModel prestamoMantenimiento = new PrestamoModel();
        prestamoMantenimiento.setConcepto("Mantenimiento de camión");
        prestamoMantenimiento.setMoneda(moneda);
        prestamoMantenimiento.setMonto(900.0);
        prestamoMantenimiento.setCantidadCuotas(3);
        prestamoMantenimiento.setCuotaActual(1);
        prestamoMantenimiento.setSaldoPendiente(600.0);
        prestamoMantenimiento.setTransportista(transportista);
        transportista.getPrestamos().add(prestamoMantenimiento);

        return transportista;
    }

    private List<VehiculoModel> obtenerVehiculos() {
        List<VehiculoModel> vehiculos = new ArrayList<>();
        
        VehiculoModel auto = new VehiculoModel();
        auto.setTipo("Auto");
        auto.setComision(5.0);
        vehiculos.add(auto);
        
        VehiculoModel camion = new VehiculoModel();
        camion.setTipo("Camión");
        camion.setComision(7.5);
        vehiculos.add(camion);
        
        VehiculoModel camioneta = new VehiculoModel();
        camioneta.setTipo("Camioneta");
        camioneta.setComision(6.5);
        vehiculos.add(camioneta);
        
        return vehiculos;
    }
}
