package com.Modelo;

public abstract class DescuentoOrden {

    private double porcentaje;
    private double montoDescuento;

    public DescuentoOrden() {
    }

    public DescuentoOrden(double porcentaje) {
        this.porcentaje = porcentaje;
        
    }

    public double getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public double getMontoDescuento() {
        return montoDescuento;
    }

    public void setMontoDescuento(double montoDescuento) {
        this.montoDescuento = montoDescuento;
    }

    @Override
    public String toString() {
        return "porcentaje :" + porcentaje;
    }

    public void calcularDescuento(double subtotal) {
    }
}
