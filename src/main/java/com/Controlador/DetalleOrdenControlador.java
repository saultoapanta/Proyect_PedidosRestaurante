
package com.Controlador;

import com.Modelo.DetalleOrden;
import com.Modelo.Orden;
import com.Modelo.Platillo;
import com.Vista.DetalleOrdenVista;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class DetalleOrdenControlador {
   
    private DetalleOrdenVista vista;

    public DetalleOrdenControlador() {
    }

    public DetalleOrdenControlador(DetalleOrdenVista vista) {
        this.vista = vista;
    }
    
    // Guarda todas las líneas de la orden en la BDD, referenciando el
    // idOrden ya generado por OrdenControlador, y aplicando la misma
    // nota de preparación a cada línea.
    public void guardarDetalles( int idOrden, String notas) {
        DefaultTableModel modeloTabla = vista.getModelo();
        DetalleOrden detalleModelo = new DetalleOrden();
 
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            int idPlatillo = Integer.parseInt(modeloTabla.getValueAt(i, 0).toString());
            int cantidad = Integer.parseInt(modeloTabla.getValueAt(i, 3).toString());
            double subtotal = Double.parseDouble(modeloTabla.getValueAt(i, 4).toString().replace(",", "."));
 
            Platillo platillo = new Platillo();
            platillo.setIdPlatillo(idPlatillo);
 
            DetalleOrden linea = new DetalleOrden();
            linea.setProducto(platillo);
            linea.setCantidad(cantidad);
            linea.setSubtotal(subtotal);
            linea.setNotasPreparacion(notas);
 
            detalleModelo.insertarDetalleOrdenSP(linea, idOrden);
        }
    }

    public ArrayList<String[]> obtenerListaDetalles() {
        ArrayList<String[]> listaDetalles = new ArrayList<>();

        if (vista != null && vista.getModelo() != null) {
            DefaultTableModel modeloTabla = (DefaultTableModel) vista.getModelo();

            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                String[] fila = new String[4];
                fila[0] = modeloTabla.getValueAt(i, 1).toString(); // Nombre / ID Producto
                fila[1] = modeloTabla.getValueAt(i, 2).toString(); // Precio
                fila[2] = modeloTabla.getValueAt(i, 3).toString(); // Cantidad
                fila[3] = modeloTabla.getValueAt(i, 4).toString(); // Subtotal

                listaDetalles.add(fila);
            }
        }
        return listaDetalles;
    }
}






