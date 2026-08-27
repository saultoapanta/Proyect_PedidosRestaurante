
package com.Modelo;

public class DescuentoEmpleado extends DescuentoOrden{
    
    private static final double porcentajeEmp = 15.0;

    public DescuentoEmpleado() {
        super(porcentajeEmp);
    }

//    public DescuentoEmpleado(double porcentaje, double montoDescuento) {
//        super(porcentaje, montoDescuento);
//    }

    @Override
    public void calcularDescuento(double subtotal) {
        double monto = subtotal * (getPorcentaje()/100.0);
        setMontoDescuento(monto);
    
    }
    
}
