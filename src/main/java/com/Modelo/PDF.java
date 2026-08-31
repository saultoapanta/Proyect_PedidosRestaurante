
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
            // Establecer márgenes
            document.setMargins(50, 50, 50, 50);

            // Establecer tamaño de página
            document.setPageSize(PageSize.A4);
            // Crear una fuente con estilo y tamaño específicos
            Font font = FontFactory.getFont(FontFactory.TIMES_ROMAN, 14, BaseColor.BLUE);

            // Crear un párrafo con la fuente especificada
            Paragraph paragraph = new Paragraph("REPORTE DE ORDEN PEDIDO", font);
            paragraph.setAlignment(Element.ALIGN_CENTER);
            document.add(paragraph);
            Font font1 = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.DARK_GRAY);
            // Añadir espaciado antes del párrafo
            Paragraph paragraph1 = new Paragraph(contenido, font1);
            paragraph1.setSpacingBefore(10);
            paragraph1.setAlignment(Element.ALIGN_LEFT);
            //Añado al documento 
            document.add(paragraph1);

            document.close();
            JOptionPane.showMessageDialog(null, "PDF generado correctamente.");
        } catch (DocumentException | IOException e) {
            JOptionPane.showMessageDialog(null, "Error al generar el PDF: " + e.getMessage());
        }
    }
}
