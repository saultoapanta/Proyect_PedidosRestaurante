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

    private Usuario meseroLogueado;

    public void setMeseroLogueado(Usuario usuario) {
        this.meseroLogueado = usuario;
    }

    public Usuario getMeseroLogueado() {
        return this.meseroLogueado;
    }

    public OrdenControlador() {
    }

    public OrdenControlador(Orden modelo, DetalleOrdenVista vista, DescuentoOrdenControlador controlDetalle) {
        this.modelo = modelo;
        this.vista = vista;
        this.controlDetalle = controlDetalle;
    }

    public void guardarOrden() {
        Mesa mesa = vista.getMesaSeleccionada();

        // Intentar obtener el mesero desde la sesión del controlador primero
        Usuario mesero = (this.meseroLogueado != null) ? this.meseroLogueado : vista.getUsuarioLogueado();

        String tipoDescuento = "No Aplica";
        if (vista.getRbtnEmpleado().isSelected()) {
            tipoDescuento = "Empleado";
        } else if (vista.getRbntFrecuente().isSelected()) {
            tipoDescuento = "Frecuente";
        } else if (vista.getRbtNoaplica().isSelected()) {
            tipoDescuento = "No Aplica";
        }

        String Estado = (String) vista.getCmbEstado();

        String subtotalTx = vista.getTxtSubtotal();
        String descuentoTx = vista.getTxtDescuento();
        String totalTx = vista.getTxtTotal();

        //List<DetalleOrden> lineas = controlDetalle.getLineasOrden();
        if (vista.getModelo().getRowCount() > 0 && mesa != null && mesero != null) {

            double subtotal = Double.parseDouble(subtotalTx.replace(",", "."));
            double montoDescuento = Double.parseDouble(descuentoTx.replace(",", "."));
            double total = Double.parseDouble(totalTx.replace(",", "."));

            List<DetalleOrden> lineas = controlDetalle.getLineasOrden();
            if (lineas.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Agregue al menos un producto antes de guardar.");
                return;
            }

            //guardamos la cabecera de la orden 
            modelo.setEstado(Estado);
            modelo.setSubtotal(subtotal);
            modelo.setTipoDescuento(tipoDescuento);
            modelo.setMontoDescuento(montoDescuento);
            modelo.setTotal(total);
            modelo.setMesero(mesero);
            modelo.setMesa(mesa);

            int idOrdenGenerado = modelo.insertarOrdenSP(modelo);
            if (idOrdenGenerado > 0) {// insertarOrdenSP ya muestra su propio mensaje de error
            }

            //Guardar cada línea del detalle, referenciando la orden recién creada
            String notas = vista.getTblaDetalleProd();
            DetalleOrden detalleModelo = new DetalleOrden();

            for (DetalleOrden linea : lineas) {
                linea.setNotasPreparacion(notas);
                detalleModelo.insertarDetalleOrdenSP(linea, idOrdenGenerado);
            }

            //vista.limpiarTabla();
            controlDetalle.limpiarLineasOrden();
            vista.setTxtDescuento("0.000");
            vista.setTxtTotal("0.000");
            vista.setSpnnCantidad(1);

        } else {
            JOptionPane.showMessageDialog(null, "ERROR, no se pudo guardar en la BDD");
        }
    }

    public void iniciar() {
        vista.getBtnGuardar().addActionListener(e -> guardarOrden());
        vista.setVisible(true);
    }

}
