package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.Platillo;
import com.Vista.PlatilloVista;
import com.google.protobuf.TextFormat;
import java.util.ArrayList;

public class PlatilloControlador {
    
    private Platillo modelo;
    private PlatilloVista vista;
    private int idPlatillo = -1;
    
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
        
        System.out.println("-----------" + vista.getCategoriaSeleccionada());
        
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
        Categoria estado = vista.getCategoriaSeleccionada();
        
        if (!nombre.isEmpty() && !preciotx.isEmpty() && !cantidad.isEmpty() && cateId != null) {
            
            Double precio = Double.valueOf(preciotx);
            modelo.setNombre(nombre);
            modelo.setPrecio(precio);
            modelo.setCantidad(Integer.parseInt(cantidad));
            modelo.setCategoria(cateId);
            
            int idGenerado = modelo.insertarPatilloSP(modelo, cateId.getIdCate());
            int sigNum = vista.getModelo().getRowCount() + 1;
            vista.agregarFilaTabla(sigNum, nombre, precio, Integer.parseInt(cantidad), estado.getNombre(), estado.getNombre());
            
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
            vista.agregarFilaTabla(cont++, p[1], Double.parseDouble(p[2]), Integer.parseInt(p[3]), p[4], p[5]);
        }
    }

//    public void modificarPlatillo(){
//        int filaSelecciona = vista.getTblPlatillo().getSelectedRow();
//        if(filaSelecciona == -1 ){
//            System.out.println("seleccione un producto para actualizar");
//            return;
//        }
//        try{
//            int idPlatillo = 
//        }
//    }
    public void modificarPlatillo() {
        int fila = vista.getTblPlatillo().getSelectedRow();
        
        if (fila >= 0) {
            int id = Integer.parseInt(vista.getModelo().getValueAt(fila, 0).toString());
            modelo.setIdPlatillo(id);
            modelo.setNombre(vista.getTxtNombre());
            modelo.setPrecio(Double.parseDouble(vista.getTxtPrecio()));
            modelo.setCantidad(Integer.parseInt(vista.getTxtCantidad()));
            modelo.actualizarPlatillo();
            
            cargarDatosTabla();
        }
    }
    
    public void seleccionarFila() {
        int fila = vista.getTblPlatillo().getSelectedRow();
        if (fila >= 0) {
            idPlatillo = Integer.parseInt(vista.getModelo().getValueAt(fila, 0).toString());
            vista.setTxtNombre(vista.getModelo().getValueAt(fila, 1).toString());
            vista.setTxtPrecio(vista.getModelo().getValueAt(fila, 2).toString());
            vista.setTxtCantidad(vista.getModelo().getValueAt(fila, 3).toString());
        }
    }
    
    public void actualizarPlatillo() {
        int fila = vista.getTblPlatillo().getSelectedRow();
        
        String nombre = vista.getTxtNombre();
        String preciotx = vista.getTxtPrecio();
        String cantidadtx = vista.getTxtCantidad();
        Categoria categoria = vista.getCategoriaSeleccionada();
        
        if (!nombre.isEmpty() && !preciotx.isEmpty() && !cantidadtx.isEmpty() && categoria != null) {
            
            int id = Integer.parseInt(vista.getModelo().getValueAt(fila, 0).toString());
            
            modelo.setIdPlatillo(id);
            modelo.setNombre(nombre);
            modelo.setPrecio(Double.parseDouble(preciotx));
            modelo.setCantidad(Integer.parseInt(cantidadtx));
            modelo.setCategoria(categoria);
            
            boolean actualizado = modelo.actualizarPlatillo();
            
            if (actualizado) {
                cargarDatosTabla();
                
                vista.setTxtNombre("");
                vista.setTxtPrecio("");
                vista.setTxtCantidad("");
                System.out.println("----------- platillo actualizado correctamente");
            }
        }
    }
    
    private void cambiarEstado(String nuevoEstado) {
        if (idPlatillo < 0) {
            System.out.println("Seleccione un producto de la tabla");
            return;
        }
        boolean actualizado = modelo.modificarEstado(idPlatillo, nuevoEstado);
        
        if (actualizado) {
            cargarDatosTabla(); //refresaca la tabla
        }
    }
    
    public void inhabilitarPlatillo() {
        cambiarEstado("Inactivo");
    }
    
    public void habilitarPlatillo() {
        cambiarEstado("Activo");
    }
    
    public void iniciar() {
        Categoria c = new Categoria();
        ArrayList<Categoria> categorias = c.obtenerCategorias();
        vista.cargarCategoria(categorias);
        
        this.cargarDatosTabla();
        vista.getBtnCrear().addActionListener(e -> agregarPlatillo());
        vista.getBtnActualizar().addActionListener(e -> actualizarPlatillo());
        vista.getTblPlatillo().getSelectionModel().addListSelectionListener(e -> seleccionarFila());
        vista.getBtnInactivo().addActionListener(e -> inhabilitarPlatillo());
        vista.getBntActivo().addActionListener(e -> habilitarPlatillo());
        vista.setVisible(true);
    }
}
