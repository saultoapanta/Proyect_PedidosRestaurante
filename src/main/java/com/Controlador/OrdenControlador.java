package com.Controlador;

import com.Modelo.Mesa;
import com.Modelo.Orden;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import javax.swing.JOptionPane;

public class OrdenControlador {

    private Orden modelo;
    private DetalleOrdenVista vista;

    public OrdenControlador() {
    }

    public OrdenControlador(Orden modelo, DetalleOrdenVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void guardarOrden() {
        Mesa mesa = vista.getMesaSeleccionada();
        
        //Usuario empleado = vista.getEmpleadoSeleccionado();
        
        String tipoDescuento = "No Aplica";
        if (vista.getRbtnEmpleado().isSelected()) {
            tipoDescuento = "Empleado";
        } else if (vista.getRbntFrecuente().isSelected()) {
            tipoDescuento = "Frecuente";
        } else if (vista.getRbtNoaplica().isSelected()){
            tipoDescuento = "No Aplica";
        }
        
        String opcion = "";
        if (vista.getCmbEstado().equals("Mesa")){
            System.out.println("------------"+vista.getCmbEstado());
            
        }

        String subtotalTx = vista.getTxtSubtotal();
        String descuentoTx = vista.getTxtDescuento();
        String totalTx = vista.getTxtTotal();
        
        if (vista.getModelo().getRowCount() > 0 && mesa != null) {

            double subtotal = Double.parseDouble(subtotalTx);
            double montoDescuento = Double.parseDouble(descuentoTx);
            double total = Double.parseDouble(totalTx);
            
            modelo.setEstado("Mesa"); 
            modelo.setSubtotal(subtotal);
            modelo.setTipoDescuento(tipoDescuento);
            modelo.setMontoDescuento(montoDescuento);
            modelo.setTotal(total);
            //modelo.setEmpleado(empleado);
            modelo.setMesa(mesa);

            int idOrdenGenerado = modelo.insertarOrdenSP(modelo);


            if (idOrdenGenerado > 0) {


//                vista.limpiarTabla();
//                vista.setTxtSubtotal("0.00");
                vista.setTxtDescuento("0.000");
                vista.setTxtTotal("0.000");
                vista.setSpnnCantidad(1);
            }
        } else {
            JOptionPane.showMessageDialog(null, "ERROR, no se pudo guardar en la BDD");
        }
    }

}
