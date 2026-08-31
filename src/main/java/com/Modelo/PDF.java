package com.Modelo;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.JOptionPane;

public class PDF {

    public void btnPDFActionPerformed(String contenido) {//GEN-FIRST:event_btnPDFActionPerformed
        Document document = new Document();

        try {
            PdfWriter.getInstance(document, new FileOutputStream("OrdenDePedido" + ".pdf"));
            document.open();
            // Establecer márgenes y tamaño de página
            document.setMargins(50, 50, 50, 50);
            document.setPageSize(PageSize.A4);

            // Título del reporte
            Font fontTitulo = FontFactory.getFont(FontFactory.TIMES_ROMAN, 14, Font.BOLD, BaseColor.BLUE);
            Paragraph paragraph = new Paragraph("RESTAURANTE LA TABLITA ﷼\n"+"PEDIDO", fontTitulo);
            paragraph.setAlignment(Element.ALIGN_CENTER);
            document.add(paragraph);

            //(Fuente monoespaciada) para alinear las columnas de texto
            Font fontContenido = FontFactory.getFont(FontFactory.COURIER, 10, BaseColor.DARK_GRAY);

            Paragraph paragraph1 = new Paragraph(contenido, fontContenido);
            paragraph1.setSpacingBefore(15);
            paragraph1.setAlignment(Element.ALIGN_LEFT);

            // Añadir al documento 
            document.add(paragraph1);

            document.close();
            JOptionPane.showMessageDialog(null, "PDF generado correctamente.");
        } catch (DocumentException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error al generar el PDF: " + e.getMessage());
        }
    }
}
