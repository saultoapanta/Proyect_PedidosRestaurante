package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.Platillo;
import com.Vista.DetalleOrdenVista;
import java.util.ArrayList;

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
            vista.getCmbCategoria().addItem(c.getNombre());
        }
    }
    
//    public void cargarProductosCate() {
//        vista.getCmbProducto().removeAllItems();
//        int pos = vista.getCmbCategoria().getSelectedIndex();
//
//        if (pos >= 0 && lcateg != null && pos < lcateg.size()) {
//            int idCategoria = lcateg.get(pos).getIdCate();
//
//            Platillo mplatillo = new Platillo();
//            lProducto = mplatillo.PlatillosCategorias(idCategoria);
//
//            if (lProducto != null) {
//                for (Platillo p : lProducto) {
//                    vista.getCmbProducto().addItem(p.getNombre());
//
//                }
//            }
//        }
//    }
    
//    public void cargarCategoria() {
//        lcateg = modelo.obtenerCategorias();
//        vista.cargarCategoria(lcateg);
//    }
    
    public void cargarProductosCate() {
        int categoriaSeleccionada = vista.getCategoriaSeleccionada();

            if (categoriaSeleccionada > -1 && lcateg != null && categoriaSeleccionada < lcateg.size()) {
                Categoria categoria = lcateg.get(categoriaSeleccionada);
                Platillo mplatillo = new Platillo();
                lProducto = mplatillo.PlatillosCategorias(categoria.getIdCate());
                vista.cargarPlatillo(lProducto); 
            }
    }

    public void cargarCantidadPrecio() {
        int pos = vista.getCmbProducto().getSelectedIndex();
        if (pos >= 0 && lProducto != null && pos < lProducto.size()) {
            Platillo p = lProducto.get(pos);
            vista.setTxtPrecio(String.valueOf(p.getPrecio()));
            vista.setTxtCantidad(String.valueOf(p.getCantidad()));
        }
    }
}
