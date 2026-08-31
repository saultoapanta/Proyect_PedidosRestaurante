package com.Controlador;

import com.Modelo.DetalleOrden;
import com.Modelo.Mesa;
import com.Modelo.Orden;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import java.util.List;
import javax.swing.JOptionPane;

public class OrdenControlador {

    private Orden modelo;
    private DetalleOrdenVista vista;
    private DescuentoOrdenControlador controlDetalle;

    public OrdenControlador() {
    }

    public OrdenControlador(Orden modelo, DetalleOrdenVista vista, DescuentoOrdenControlador controlDetalle) {
        this.modelo = modelo;
        this.vista = vista;
        this.controlDetalle = controlDetalle;
    }

    // Guarda solo la cabecera de la orden y devuelve el id generado
    // (o -1 si algo falló / faltó validar).
    public int guardarOrden() {
        Mesa mesa = vista.getMesaSeleccionada();
        Usuario mesero = vista.getUsuarioLogueado();

        String tipoDescuento = "No Aplica";
        if (vista.getRbtnEmpleado().isSelected()) {
            tipoDescuento = "Empleado";
        } else if (vista.getRbntFrecuente().isSelected()) {
            tipoDescuento = "Frecuente";
        } else if (vista.getRbtNoaplica().isSelected()) {
            tipoDescuento = "No Aplica";
        }

        String estadoSeleccionado = (String) vista.getCmbEstado();

        if (mesa == null) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar una mesa.");
            return -1;
        }
        
        if (vista.getModelo().getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "Agregue al menos un producto antes de guardar.-------------");
            return -1;
        }

        List<DetalleOrden> lineas = controlDetalle.getLineasOrden();
        if (lineas.isEmpty()) {
            System.out.println("--------------"+controlDetalle.getLineasOrden());
            JOptionPane.showMessageDialog(null, "Agregue al menos un producto antes de guardar.************");
            return -1;
        }

        double subtotal = Double.parseDouble(vista.getTxtSubtotal().replace(",", "."));
        double montoDescuento = Double.parseDouble(vista.getTxtDescuento().replace(",", "."));
        double total = Double.parseDouble(vista.getTxtTotal().replace(",", "."));

        modelo.setEstado(estadoSeleccionado);
        modelo.setSubtotal(subtotal);
        modelo.setTipoDescuento(tipoDescuento);
        modelo.setMontoDescuento(montoDescuento);
        modelo.setTotal(total);
        modelo.setMesero(mesero);
        modelo.setMesa(mesa);

        int idOrdenGenerado = modelo.insertarOrdenSP(modelo);

        if (idOrdenGenerado > 0) {
            modelo.setIdOrden(idOrdenGenerado);
        }
        return idOrdenGenerado;
    }

    public Orden getModelo() {
        return modelo;
    }

}
