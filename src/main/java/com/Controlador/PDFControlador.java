package com.Controlador;

import com.Modelo.PDF;
import com.Vista.DetalleOrdenVista;
import java.util.ArrayList;

public class PDFControlador {

    private PDF pdf;
    private DetalleOrdenVista vista;

    public PDFControlador() {
    }

    public PDFControlador(PDF pdf, DetalleOrdenVista vista) {
        this.pdf = pdf;
        this.vista = vista;
    }

    public void guardarPDF() {
        DetalleOrdenControlador dc = new DetalleOrdenControlador(vista);
        ArrayList<String[]> detalle = dc.obtenerListaDetalles();

        // 1. Obtener la mesa y el estado desde la vista
        String numeroMesa = String.valueOf(vista.getMesaSeleccionada());
        String estadoPedido = (String) (vista.getCmbEstado());
        
        // Obtener la nota de preparación desde la vista (suponiendo que el getter existe)
        String notaPreparacion = vista.getTxtaNotasPre(); 
        if (notaPreparacion == null || notaPreparacion.trim().isEmpty()) {
            notaPreparacion = "Sin observaciones";
        }

        StringBuilder reporte = new StringBuilder();

        // 2. Encabezado con los datos de la orden
        reporte.append("-----------------------------------------------------------------------\n");
        reporte.append(String.format(" N° MESA: %-20s ESTADO: %-20s\n", numeroMesa, estadoPedido));
        reporte.append("-----------------------------------------------------------------------\n\n");

        reporte.append("LISTA DE DETALLES DE ORDEN\n\n");

        // 3. Encabezados de columna con espacios amplios
        reporte.append(String.format("%-25s | %-10s | %-8s | %-10s\n", "PRODUCTO", "PRECIO", "CANTIDAD", "SUBTOTAL"));
        reporte.append("-----------------------------------------------------------------------\n");

        // 4. Filas del detalle formateadas
        for (String[] orden : detalle) {
            String producto = orden[0];
            String precio = String.format("$%.2f", Double.valueOf(orden[1].replace(",", ".")));
            String cantidad = orden[2];
            String subtotal = String.format("$%.2f", Double.valueOf(orden[3].replace(",", ".")));

            reporte.append(String.format("%-25s | %-10s | %-8s | %-10s\n",
                    producto, precio, cantidad, subtotal));
        }

        // 5. Pie de página: Captura directa de los totales calculados en la Vista
        reporte.append("-----------------------------------------------------------------------\n");
        reporte.append(" NOTA DE PREPARACIÓN:\n ");
        reporte.append(notaPreparacion).append("\n");
        
        String subtotalVista = vista.getTxtSubtotal();
        String descuentoVista = vista.getTxtDescuento();
        String totalVista = vista.getTxtTotal();

        reporte.append("-----------------------------------------------------------------------\n");
        reporte.append(String.format("%-48s SUB-TOTAL: %-10s\n", "", subtotalVista.contains("$") ? subtotalVista : "$" + subtotalVista));
        reporte.append(String.format("%-48s DESCUENTO: %-10s\n", "", descuentoVista.contains("$") ? descuentoVista : "$" + descuentoVista));
        reporte.append(String.format("%-48s TOTAL:     %-10s\n", "", totalVista.contains("$") ? totalVista : "$" + totalVista));
        reporte.append("-----------------------------------------------------------------------\n");

        // 6. Enviar al PDF
        if (this.pdf == null) {
            this.pdf = new PDF();
        }
        pdf.btnPDFActionPerformed(reporte.toString());
    }
}
