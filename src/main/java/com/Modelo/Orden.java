package com.Modelo;

import com.Controlador.ConexionBDD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JOptionPane;

public class Orden {

    private int idOrden;
    private String estado;
    private LocalDate fecha;
    private double subtotal;
    private String tipoDescuento;
    private double montoDescuento;
    private double total;
    private Usuario mesero;
    private Mesa mesa;

    // private List<DetalleOrden> detalle;
    public Orden() {
    }

    public Orden(int idOrden, String estado, LocalDate fecha, double subtotal, String tipoDescuento, double montoDescuento, double total, Mesa mesa, Usuario mesero) {
        this.idOrden = idOrden;
        this.estado = estado;
        this.fecha = fecha;
        this.subtotal = subtotal;
        this.tipoDescuento = tipoDescuento;
        this.montoDescuento = montoDescuento;
        this.total = total;
        this.mesa = mesa;
        this.mesero = mesero;
        //this.detalle = detalle;
    }

    public int getIdOrden() {
        return idOrden;
    }

    public void setIdOrden(int idOrden) {
        this.idOrden = idOrden;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }

    public String getTipoDescuento() {
        return tipoDescuento;
    }

    public void setTipoDescuento(String tipoDescuento) {
        this.tipoDescuento = tipoDescuento;
    }

    public double getMontoDescuento() {
        return montoDescuento;
    }

    public void setMontoDescuento(double montoDescuento) {
        this.montoDescuento = montoDescuento;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Mesa getMesa() {
        return mesa;
    }

    public void setMesa(Mesa mesa) {
        this.mesa = mesa;
    }

    public Usuario getMesero() {
        return mesero;
    }

    public void setMesero(Usuario mesero) {
        this.mesero = mesero;
    }

//    public List<DetalleOrden> getDetalle() {
//        return detalle;
//    }
//
//    public void setDetalle(List<DetalleOrden> detalle) {
//        this.detalle = detalle;
//    }
    
    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();
    PreparedStatement ejecutar;
    ResultSet resultado;

    public int insertarOrdenSP(Orden orden) {
        int idOrdenGenerado = -1;
        String sentenciaSQL = "{call sp_insertarOrden(?, ?, ?, ?, ?, ?, ?, ?)}";

        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            // 1. Parámetros de entrada (IN)
            ejecutar.setString(1, orden.getEstado());
            ejecutar.setDouble(2, orden.getSubtotal());
            ejecutar.setString(3, orden.getTipoDescuento());
            ejecutar.setDouble(4, orden.getMontoDescuento());
            ejecutar.setDouble(5, orden.getTotal());
            ejecutar.setInt(6, orden.getMesero().getIdEmpleado());
            ejecutar.setInt(7, orden.getMesa().getIdMesa());

            // 2. Parámetro de salida (OUT) para obtener la clave primaria (p_idOrden)
            ejecutar.registerOutParameter(8, java.sql.Types.INTEGER);

            // 3. Ejecutar el Stored Procedure
            ejecutar.execute();

            // 4. Recuperar la Primary Key recién insertada
            idOrdenGenerado = ejecutar.getInt(8);

            if (idOrdenGenerado > 0) {
                JOptionPane.showMessageDialog(null, "Orden registrada con éxito");
            } else {
                JOptionPane.showMessageDialog(null, "La Orden no pudo ser creada, revise los datos ingresados.");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al registrar la Orden. Comuníquese con el administrador.");
            System.out.println("Error SQL en insertarOrdenSP: " + e.getMessage());
        }

        return idOrdenGenerado;
    }

}
