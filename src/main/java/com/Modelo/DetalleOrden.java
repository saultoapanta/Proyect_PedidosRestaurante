
package com.Modelo;

import com.Controlador.ConexionBDD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;
import javax.swing.JOptionPane;

public class DetalleOrden {
    private int idDetalle;
    private int cantidad;
    private double subtotal;
    private String notasPreparacion;
    private Orden id_orden;
    private Platillo producto;
    

    public DetalleOrden() {
    }

    public DetalleOrden(int idDetalle, int cantidad, double subtotal, String notasPreparacion, Orden id_orden, Platillo producto) {
        this.idDetalle = idDetalle;
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.notasPreparacion = notasPreparacion;
        this.id_orden = id_orden;
        this.producto = producto;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public String getNotasPreparacion() {
        return notasPreparacion;
    }

    public void setNotasPreparacion(String notasPreparacion) {
        this.notasPreparacion = notasPreparacion;
    }

    public Orden getId_orden() {
        return id_orden;
    }

    public void setId_orden(Orden id_orden) {
        this.id_orden = id_orden;
    }

    public Platillo getProducto() {
        return producto;
    }

    public void setProducto(Platillo producto) {
        this.producto = producto;
    }
    
    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();

    public int insertarDetalleOrdenSP(DetalleOrden d, int idOrden) {
        int idGenerado = -1;
        String sentenciaSQL = "{call sp_InsertarDetalleOrden(?,?,?,?,?,?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {

            ejecutar.setInt(1, d.getCantidad());
            ejecutar.setDouble(2, d.getSubtotal());
            ejecutar.setString(3, d.getNotasPreparacion());
            ejecutar.setInt(4, idOrden);
            ejecutar.setInt(5, d.getProducto().getIdPlatillo());
            ejecutar.registerOutParameter(6, Types.INTEGER);

            ejecutar.execute();
            idGenerado = ejecutar.getInt(6);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Comuniquese con el Administrador para solicitar ayuda");
            System.out.println("Error al guardar el detalle de la orden: " + e);
        }
        return idGenerado;
    }
    
    
}
