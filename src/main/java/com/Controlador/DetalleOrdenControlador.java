package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.Platillo;
import com.Vista.DetalleOrdenVista;

public class DetalleOrdenControlador {

    private DetalleOrdenVista vista;
    private Platillo modelo;

    public DetalleOrdenControlador() {
    }

    public DetalleOrdenControlador(DetalleOrdenVista vista, Platillo modelo) {
        this.vista = vista;
        this.modelo = modelo;

    }

    public void agregarOrdenDetalleTabla() {
        String cantidadTxt = vista.getTxtCantidadPro();
        Categoria categoria = vista.getCategoriaSeleccionada();
        Platillo platillo = vista.getPlatilloSeleccionado();

        if (!cantidadTxt.isEmpty() && categoria != null && platillo != null) {

            String nombre = platillo.getNombre();
            double precio = platillo.getPrecio();
            int cantidad = Integer.parseInt(cantidadTxt);
            double subtotal = cantidad * precio;

            int sigNum = vista.getModelo().getRowCount() + 1;
            vista.agregarFilaTabla(sigNum, nombre, precio, cantidad, subtotal, categoria.getNombre());

            double subtotalAc = calcularSubtotal();
            vista.setTxtSubtotal(subtotalAc);
            
            vista.setTxtCantidadPro("");
        }
    }


    private double calcularSubtotal(){
        double sumaTotal = 0.0;
        int columnaSubtotal = 4;

        for (int i = 0; i < vista.getModelo().getRowCount(); i++) {
            Object valor = vista.getModelo().getValueAt(i, columnaSubtotal);
            if (valor != null) {
                sumaTotal += Double.parseDouble(valor.toString());
            }
        }
        return sumaTotal;
    }

}
