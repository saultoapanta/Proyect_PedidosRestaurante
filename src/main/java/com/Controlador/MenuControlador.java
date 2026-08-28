package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.DetalleOrden;
import com.Modelo.Mesa;
import com.Modelo.Platillo;
import com.Vista.DetalleOrdenVista;
import com.Vista.MenuVista;
import com.Vista.PlatilloVista;

public class MenuControlador {

    private MenuVista vistam;

    public MenuControlador() {
    }

    public MenuControlador(MenuVista vistam) {
        this.vistam = vistam;
    }

    public void gestionProducto() {
        Platillo modelo = new Platillo();
        PlatilloVista vista = new PlatilloVista();
        PlatilloControlador control = new PlatilloControlador(modelo, vista);
        control.iniciar();

        vista.setVisible(true);
        this.vistam.dispose();
    }

    public void tomarOrden() {
        Mesa modelom = new Mesa();
        Platillo platilloMod = new Platillo();
        Categoria modeloCate = new Categoria();
        DetalleOrden modelo = new DetalleOrden();

        DetalleOrdenVista vista = new DetalleOrdenVista();

        MesaControlador controlMesa = new MesaControlador(modelom, vista);
        CategoriaControlador controlCate = new CategoriaControlador(modeloCate, vista);
        DescuentoOrdenControlador controlDet = new DescuentoOrdenControlador(vista, platilloMod);

        vista.setControlador(controlDet);
        vista.getBtnMas().addActionListener(e -> controlDet.agregarOrdenDetalleTabla());
        controlMesa.cargarFecha();
        vista.setVisible(true);
        
    }
    
    public void salir(){
        vistam.setVisible(false);
    }

    public void iniciar() {
        vistam.getBntGestionProducto().addActionListener(e -> gestionProducto());
        vistam.getBtnTomarOrden().addActionListener(e->tomarOrden());
        vistam.getBtnSalir().addActionListener(e->salir());
        vistam.setVisible(true);
    }
}
