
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
    
    public void guardarPDF(){
        DetalleOrdenControlador dc = new  DetalleOrdenControlador(vista);
        ArrayList<String[]> detalle = dc.obtenerListaDetalles();

        StringBuilder reporte = new StringBuilder();
        reporte.append("LISTA DE DETALLES DE ORDEN\n\n");
        reporte.append(String.format("%-15s | %-15s | %-10s | %-10s\n", "PRODUCTO", "PRECIO", "CANTIDAD", "SUBTOTAL"));
        reporte.append("-------------------------------------------------------------\n");
        for (String[] orden : detalle) {
            // Formateo correcto de 4 cadenas de texto
            reporte.append(String.format("%-15s | %-15s | %-10s | %-10s\n",
                    orden[0], orden[1], orden[2], orden[3]));
        }

        PDF pdf = new PDF();
        pdf.btnPDFActionPerformed(reporte.toString());
    }
}
