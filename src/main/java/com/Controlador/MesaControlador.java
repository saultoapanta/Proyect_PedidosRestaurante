package com.Controlador;

import com.Modelo.Mesa;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MesaControlador {

    private Mesa modelo;
    private DetalleOrdenVista vista;

    public MesaControlador() {
    }

    public MesaControlador(Mesa modelo, DetalleOrdenVista vista) {
        this.modelo = modelo;
        this.vista = vista;

        cargarMesa();
        this.vista.setVisible(true);
    }

    public void cargarMesa() {
        Mesa m = new Mesa();
        ArrayList<Mesa> mesa = m.obtenerMesas();
        vista.cargarMesa(mesa);
    }

    public void cargarFecha() {
        LocalDate fecha = LocalDate.now();
        LocalTime hora = LocalTime.now();
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        vista.setTxtFecha(fecha.toString());
        vista.setTxtHora(hora.format(formatoHora));
    }
}
