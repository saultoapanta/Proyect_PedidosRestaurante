package com.Modelo;

public class DescuentoFrecuente extends DescuentoOrden {

    private static final double porcentajeFre = 10.0;
    
    public DescuentoFrecuente() {
        super(porcentajeFre);
    }

//    public DescuentoFrecuente(double porcentaje, double montoDescuento) {
//        super(porcentaje, montoDescuento);
//    }
    
    @Override
    public void calcularDescuento(double subtotal) {
        double monto = subtotal * (getPorcentaje()/100.0);
        setMontoDescuento(monto);

    }

}
