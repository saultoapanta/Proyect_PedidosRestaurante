package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.Platillo;
import com.Vista.DetalleOrdenVista;
import java.util.ArrayList;
import java.util.List;

public class CategoriaControlador {

    private Categoria modelo;
    private DetalleOrdenVista vista;
    private ArrayList<Categoria> lcateg;
    private ArrayList<Platillo> lProducto;

    public CategoriaControlador() {
    }

    public CategoriaControlador(Categoria modelo, DetalleOrdenVista vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.cargarCategoria();

        vista.getCmbCategoria().addActionListener(e -> cargarProductosCate());
        vista.getCmbProducto().addActionListener(e -> cargarCantidadPrecio());
    }

    // Cargar datos en combobox
    public void cargarCategoria() {
        vista.getCmbCategoria().removeAllItems();
        lcateg = modelo.obtenerCategorias();

        for (Categoria c : lcateg) {
            vista.setCmbCategoria(c);
        }
    }

    public void cargarProductosCate() {
        Categoria categoria = vista.getCategoriaSeleccionada();
        vista.getCmbProducto().removeAllItems();

        if (categoria != null) {
            Platillo pla = new Platillo();
            lProducto = pla.PlatillosCategorias(categoria.getIdCate());
            for(Platillo p : lProducto){
                vista.getCmbProducto().addItem(p);
                
            }
        }
    }
    
    public void cargarCantidadPrecio() {
        Platillo pos = vista.getPlatilloSeleccionado();
        if (pos != null) {
            vista.setTxtPrecio(String.valueOf(pos.getPrecio()));
            vista.setTxtCantidad(String.valueOf((int) pos.getCantidad()));
        }
    }
}
