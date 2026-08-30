package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.DescuentoEmpleado;
import com.Modelo.DescuentoFrecuente;
import com.Modelo.DescuentoOrden;
import com.Modelo.DetalleOrden;
import com.Modelo.Platillo;
import com.Vista.DetalleOrdenVista;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class DescuentoOrdenControlador {

    private List<DetalleOrden> lineasOrden = new ArrayList<>();
    private DetalleOrdenVista vista;
    private Platillo modelo;

    public DescuentoOrdenControlador() {
    }

    public DescuentoOrdenControlador(DetalleOrdenVista vista, Platillo modelo) {
        this.vista = vista;
        this.modelo = modelo;

        vista.getRbtnEmpleado().addActionListener(e -> aplicarDescuento());
        vista.getRbntFrecuente().addActionListener(e -> aplicarDescuento());
        vista.getRbtNoaplica().addActionListener(e -> aplicarDescuento());
    }

    public void agregarOrdenDetalleTabla() {
        int cantidad = vista.getSpnnCantidad();
        Categoria categoria = vista.getCategoriaSeleccionada();
        Platillo platillo = vista.getPlatilloSeleccionado();

        int stockDisponible = platillo.getCantidad();
        if (cantidad > stockDisponible) {
            JOptionPane.showMessageDialog(null,
                    "La cantidad solicitada (" + cantidad + ") supera el stock disponible (" + stockDisponible + ")", "Stock Insuficiente", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (cantidad > 0) {

            String nombre = platillo.getNombre();
            double precio = platillo.getPrecio();
            double subtotal = cantidad * precio;

            int sigNum = vista.getModelo().getRowCount() + 1;
            vista.agregarFilaTabla(sigNum, nombre, precio, cantidad, subtotal, categoria.getNombre());

            DetalleOrden linea = new DetalleOrden();
            linea.setCantidad(cantidad);
            linea.setSubtotal(subtotal);
            linea.setProducto(platillo);
            lineasOrden.add(linea);

            aplicarDescuento();
            vista.setSpnnCantidad(1);
        }
    }

    public void aplicarDescuento() {
        double subtotal = calcularSubtotal();

        DescuentoOrden descuento = null;
        if (vista.getRbtnEmpleado().isSelected()) {
            descuento = new DescuentoEmpleado();
        } else if (vista.getRbntFrecuente().isSelected()) {
            descuento = new DescuentoFrecuente();
        }

        double montodescuento;
        if (descuento != null) {
            descuento.calcularDescuento(subtotal);
            montodescuento = descuento.getMontoDescuento();
        } else {
            montodescuento = 0.0;
        }
        double total = subtotal - montodescuento;

        vista.setTxtDescuento(String.format("%.2f", montodescuento));
        vista.setTxtSubtotal(subtotal);
        vista.setTxtTotal(String.format("%.2f", total));
    }

    public List<DetalleOrden> getLineasOrden() {
        return lineasOrden;
    }

    public void limpiarLineasOrden() {
        lineasOrden.clear();
    }

    private double calcularSubtotal() {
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
