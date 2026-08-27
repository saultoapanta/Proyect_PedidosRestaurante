package com.Controlador;

import com.Modelo.Mesa;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JComboBox;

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
        vista.getCmbMesa().removeAllItems();
        ArrayList<Mesa> lMesa = modelo.obtenerMesas();

        for (Mesa m : lMesa) {
            vista.setCmbMesa(m);
        }
    }

    public void cargarFecha() {
        LocalDate fecha = LocalDate.now();
        LocalTime hora = LocalTime.now();
        DateTimeFormatter formatoHora = DateTimeFormatter.ofPattern("HH:mm:ss");
        vista.setTxtFecha(fecha.toString());
        vista.setTxtHora(hora.format(formatoHora));
    }
}
