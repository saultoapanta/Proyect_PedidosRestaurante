
package com.Modelo;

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
    
    
    
    
}
