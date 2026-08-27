package com.Modelo;

import java.time.LocalDate;
import java.util.List;

public class Orden {

    private int idOrden;
    private String estado;
    private LocalDate fecha;
    private double subtotal;
    private String tipoDescuento;
    private double montoDescuento;
    private double total;
    private Mesa mesa;
    private Usuario mesero;
    private List<DetalleOrden> detalle;

    public Orden() {
    }

    public Orden(int idOrden, String estado, LocalDate fecha, double subtotal, String tipoDescuento, double montoDescuento, double total, Mesa mesa, Usuario mesero, List<DetalleOrden> detalle) {
        this.idOrden = idOrden;
        this.estado = estado;
        this.fecha = fecha;
        this.subtotal = subtotal;
        this.tipoDescuento = tipoDescuento;
        this.montoDescuento = montoDescuento;
        this.total = total;
        this.mesa = mesa;
        this.mesero = mesero;
        this.detalle = detalle;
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

    public List<DetalleOrden> getDetalle() {
        return detalle;
    }

    public void setDetalle(List<DetalleOrden> detalle) {
        this.detalle = detalle;
    }

}
