package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.Platillo;
import com.Vista.PlatilloVista;
import java.util.ArrayList;

public class PlatilloControlador {

    private Platillo modelo;
    private PlatilloVista vista;

    public PlatilloControlador() {
    }

    public PlatilloControlador(Platillo modelo, PlatilloVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void recuperarPlatillo() {
        String nombre = vista.getTxtNombre();
        String precioSt = vista.getTxtPrecio();
        String cantidadSt = vista.getTxtCantidad();
        
        Categoria categoria = new Categoria();
        categoria.setIdCate(vista.getCategoriaSeleccionada());
        System.out.println("-----------"+vista.getCategoriaSeleccionada());
        
        if (!nombre.isEmpty() && !precioSt.isEmpty() && !cantidadSt.isEmpty() && categoria != null) {

            double precio = Double.parseDouble(precioSt);
            int cantidad = Integer.parseInt(cantidadSt);
            
            modelo.setNombre(nombre);
            modelo.setPrecio(precio);
            modelo.setCantidad(cantidad);
            modelo.setCategoria(categoria);

            int idGenerado = modelo.insertarPatilloSP(modelo, categoria.getIdCate());
        }
    }

    public void iniciar() {
        Categoria c = new Categoria();
        ArrayList<Categoria> categorias = c.obtenerCategorias();
        vista.cargarCategoria(categorias);

        vista.getBtnCrear().addActionListener(e -> recuperarPlatillo());
        vista.setVisible(true);
    }
}
