
package com.Modelo;


public abstract class DescuentoOrden {
   private double porcentaje; 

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

    @Override
    public String toString() {
        return "porcentaje :" + porcentaje;
    }
   
   public void calcularDescuento(double subtotal){}
}
