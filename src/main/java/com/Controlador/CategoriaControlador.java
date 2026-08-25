
package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.Platillo;
import com.Vista.DetalleOrdenVista;
import java.util.ArrayList;

public class CategoriaControlador {
    
    private Categoria modelo;
    private DetalleOrdenVista vista;
    private ArrayList<Categoria> lcateg;

    public CategoriaControlador() {
    }

    public CategoriaControlador(Categoria modelo, DetalleOrdenVista vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.cargarCategoria();
    }
    
    
  // Cargar datos en combobox
    public void cargarCategoria() {
        vista.getCmbCategoria().removeAllItems();
        lcateg = modelo.obtenerCategorias();
     
        for (Categoria c : lcateg) {
            vista.getCmbCategoria().addItem(c.getNombre()); 
        }
    }
    
    public void inicializarEventos() {
    vista.getCmbCategoria().addActionListener(e -> {
        int index = vista.getCmbCategoria().getSelectedIndex();
        
        if (index >= 0) {
           
            Categoria seleccionada = (Categoria) vista.getCmbCategoria().getSelectedItem();
            int idCategoria = seleccionada.getIdCate();
            
            Platillo modeloPlatillo = new Platillo();
            ArrayList<Platillo> platillos = modeloPlatillo.PlatillosCategoria(idCategoria);
            
       
            vista.cargarPlatillo(platillos);
        }
    });
}
}
