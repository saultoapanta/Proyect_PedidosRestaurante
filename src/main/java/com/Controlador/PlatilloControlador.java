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
        categoria.setIdCate(vista.getCmbCategoriaSeleccionada());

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
    
        public void agregarPlatillo() {
        String nombre = vista.getTxtNombre();
        String preciotx = vista.getTxtPrecio();
        String cantidad = vista.getTxtCantidad();
        Categoria cateId = vista.getCategoriaSeleccionada();

        if (!nombre.isEmpty() && !preciotx.isEmpty() && !cantidad.isEmpty() && cateId != null) {

            Double precio = Double.valueOf(preciotx);
            modelo.setNombre(nombre);
            modelo.setPrecio(precio);
            modelo.setCantidad(Integer.parseInt(cantidad));
            modelo.setCategoria(cateId);

            int idGenerado = modelo.insertarPatilloSP(modelo, cateId.getIdCate());                
            int sigNum = vista.getModelo().getRowCount() + 1;
                vista.agregarFilaTabla(sigNum, nombre, precio, Integer.parseInt(cantidad), cateId.getIdCate());
 
                vista.setTxtNombre("");
                vista.setTxtPrecio("");
            }
        }
    
        public void cargarDatosTabla() {
        vista.getTblPlatillo().getRowCount();
        vista.getModelo().setRowCount(0);
        int cont = 1;

        ArrayList<String[]> lregistro = modelo.obtenerPlatillo();
        for (String[] p : lregistro) {
            vista.agregarFilaTabla(cont++, p[1], Double.parseDouble(p[2]),  Integer.parseInt(p[3]), Integer.parseInt(p[4]));
        }
    }

        public void seleccionarFila(){
            int fila = vista.getTblPlatillo().getSelectedRow();
            if (fila >= 0){
                vista.setTxtNombre(vista.getModelo().getValueAt(fila, 1).toString());
                vista.setTxtPrecio(vista.getModelo().getValueAt(fila, 2).toString());
                vista.setTxtCantidad(vista.getModelo().getValueAt(fila, 3).toString());
            }
        }
        
    public void iniciar() {
        Categoria c = new Categoria();
        ArrayList<Categoria> categorias = c.obtenerCategorias();
        vista.cargarCategoria(categorias);

        this.cargarDatosTabla();
        vista.getBtnCrear().addActionListener(e -> agregarPlatillo());
        vista.setVisible(true);
    }
}
