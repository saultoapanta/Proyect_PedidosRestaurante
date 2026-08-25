package com.Controlador;

import com.Modelo.Mesa;
import com.Modelo.Usuario;
import com.Vista.MaestroDetalleVista;
import java.util.ArrayList;

public class MaestroControlador {

    private Usuario modelou;
    private Mesa modelome;
    private MaestroDetalleVista vistam;

    public MaestroControlador() {
    }

    public MaestroControlador(Usuario modelou, Mesa modelome, MaestroDetalleVista vistam) {
        this.modelou = modelou;
        this.modelome = modelome;
        this.vistam = vistam;
    }

    public void iniciar() {
        Mesa m = new Mesa();
        ArrayList<Mesa> mesa = m.obtenerMesas();
        vistam.cargarMesa(mesa);

//        this.cargarDatosTabla();
        //vista.getBtnCrear().addActionListener(e -> agregarPlatillo());
        vistam.setVisible(true);
    }

}
