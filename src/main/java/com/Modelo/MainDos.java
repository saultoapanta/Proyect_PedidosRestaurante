
package com.Modelo;

import com.Controlador.MaestroControlador;
import com.Vista.MaestroDetalleVista;

public class MainDos {
    public static void main(String[] args) {
        Mesa modelo = new Mesa();
        Usuario modelou = new Usuario();
        MaestroDetalleVista vista = new MaestroDetalleVista();
        MaestroControlador control = new MaestroControlador(modelou, modelo, vista);
        control.iniciar();
    }
}
