package com.bastari.liquidacion_transportistas.model;

import java.util.ArrayList;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransportistaModel {

    private Long id;
    private String cuit;
    private String apellidoNombre;
    private String celular;
    private String mail;
    private ArrayList <LiquidacionModel> liquidaciones;
    private ArrayList <PrestamoModel> prestamos;

    public TransportistaModel (){
        liquidaciones = new ArrayList<LiquidacionModel>();
        prestamos = new ArrayList<PrestamoModel>();
    }

}
