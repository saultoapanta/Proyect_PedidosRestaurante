package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.Platillo;
import com.Modelo.Usuario;
import com.Vista.MenuVista;
import com.Vista.ReporteVista;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Color;
import java.awt.Font;
import java.awt.Paint;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.CategoryAxis;
import org.jfree.chart.axis.CategoryLabelPositions;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

  

    public class ReporteControlador implements ActionListener {

        private Platillo modelo;
        private Usuario usuario;
        private ReporteVista vista;
        private MenuVista menuvista;

        public ReporteControlador() {
        }

        public ReporteControlador(Platillo modelo, ReporteVista vista) {
            this.modelo = modelo;
            this.vista = vista;
            this.usuario = new Usuario();

            this.vista.getBtnBuscar().addActionListener((ActionListener) this);
            this.vista.getBtnVolver().addActionListener(e -> volver());
            this.vista.getBtnLimpiar().addActionListener(e -> this.vista.limpiarCampos());

            cargarMeseros();
        }

        public void cargarProductos() {
            vista.getCmbxProducto().removeAllItems();
            vista.getCmbxProducto().addItem("TODOS");

            ArrayList<String[]> lista = modelo.obtenerPlatillo();
            for (String[] fila : lista) {
                vista.getCmbxProducto().addItem(fila[1]);
            }
        }

        public void cargarMeseros() {
            vista.getCmbxUsuario().removeAllItems();
            vista.getCmbxUsuario().addItem("TODOS");

            ArrayList<Usuario> lista = usuario.obtenerEmpleado();
            for (Usuario u : lista) {
                vista.getCmbxUsuario().addItem(u.getNombre());
            }
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == vista.getBtnBuscar()) {
                generarReporte();
            }
        }

        public void generarReporte() {
            Date fechaInicio = vista.getFechaInicio();
            Date fechaFin = vista.getFechaFin(); // Se obtiene la fecha fin de la vista

            // 1. Validar fechas de entrada
            if (fechaInicio == null || fechaFin == null) {
                JOptionPane.showMessageDialog(
                        vista,
                        "Por favor ingrese fechas válidas en el formato YYYY-MM-DD para Inicio y Fin.",
                        "Fechas Inválidas",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // Validar que la fecha de inicio no sea posterior a la fecha de fin
            if (fechaInicio.after(fechaFin)) {
                JOptionPane.showMessageDialog(
                        vista,
                        "La fecha de inicio no puede ser posterior a la fecha de fin.",
                        "Rango Inválido",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            // VALIDACIÓN DE FECHA FUTURA (No permitir fechaFin mayor a hoy)
            java.sql.Date fechaHoy = new java.sql.Date(System.currentTimeMillis());
            if (fechaFin.after(fechaHoy)) {
                JOptionPane.showMessageDialog(
                        vista,
                        "La fecha fin no puede ser mayor a la fecha actual (" + fechaHoy.toString() + ").",
                        "Fecha Futura No Permitida",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            int idEmpleado = vista.getMeseroSeleccionadoIndex();
            int idPlatillo = vista.getProductoSeleccionadoIndex();

            // 2. Consultar Stored Procedure
            ArrayList<String[]> listaReporte = modelo.obtenerReporteVentasSP(fechaInicio, idEmpleado, idPlatillo);

            // 3. Validar resultados vacíos
            if (listaReporte == null || listaReporte.isEmpty()) {
                if (idEmpleado > 0) {
                    JOptionPane.showMessageDialog(
                            vista,
                            "El mesero seleccionado no tiene platillos vendidos ni productos a su cargo en este periodo.",
                            "Sin Ventas Registradas",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            vista,
                            "No se encontraron ventas registradas desde la fecha seleccionada.",
                            "Sin Resultados",
                            JOptionPane.INFORMATION_MESSAGE
                    );
                }
                return;
            }

            // 4. Crear el gráfico JFreeChart
            JFreeChart grafico = crearGraficoVentas(listaReporte);

            // 5. Previsualizar gráfico en la ventana flotante de Swing
            vista.mostrarGraficoSwing(grafico);

            // 6. Exportar reporte PDF con tabla e imagen del gráfico
            generarPDFReporte(listaReporte, grafico, fechaInicio, fechaFin);
        }

        // GENERAR GRÁFICO INCLUYENDO NOMBRE DEL MESERO EN LA ETIQUETA
        private JFreeChart crearGraficoVentas(ArrayList<String[]> lista) {
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();

            double maxVal = Double.MIN_VALUE;
            double minVal = Double.MAX_VALUE;

            for (String[] fila : lista) {
                String platillo = fila[4];
                try {
                    double totalVentas = Double.parseDouble(fila[6]);
                    dataset.addValue(totalVentas, "Ventas ($)", platillo);

                    if (totalVentas > maxVal) {
                        maxVal = totalVentas;
                    }
                    if (totalVentas < minVal) {
                        minVal = totalVentas;
                    }
                } catch (NumberFormatException ignored) {
                }
            }

            JFreeChart grafico = ChartFactory.createBarChart(
                    "Total de Ventas por Platillo",
                    "Platillo",
                    "Monto Recaudado ($)",
                    dataset,
                    PlotOrientation.VERTICAL,
                    false,
                    true,
                    false
            );

            CategoryPlot plot = grafico.getCategoryPlot();

            // Aplicar el CustomBarRenderer definido abajo
            CustomBarRenderer renderer = new CustomBarRenderer(minVal, maxVal);
            plot.setRenderer(renderer);

            CategoryAxis domainAxis = plot.getDomainAxis();
            domainAxis.setCategoryLabelPositions(CategoryLabelPositions.UP_45);

            return grafico;
        }
    


// Clase auxiliar del renderizador colocada al final del mismo archivo del Controlador
    class CustomBarRenderer extends BarRenderer {

        private final double maxValor;
        private final double minValor;

        public CustomBarRenderer(double minValor, double maxValor) {
            this.minValor = minValor;
            this.maxValor = maxValor;
        }

        @Override
    public Paint getItemPaint(int row, int column) {
        // En JFreeChart, getPlot().getDataset() obtiene el dataset asignado
        if (getPlot() == null || getPlot().getDataset() == null) {
            return super.getItemPaint(row, column);
        }

        Number value = getPlot().getDataset().getValue(row, column);
        if (value == null) {
            return super.getItemPaint(row, column);
        }

        double val = value.doubleValue();
        double rango = maxValor - minValor;

        if (rango == 0) {
            return new Color(46, 204, 113);
        }

        double umbralAlto = minValor + (rango * 0.66);
        double umbralMedio = minValor + (rango * 0.33);

        if (val >= umbralAlto) {
            return new Color(46, 204, 113);  // Verde
        } else if (val >= umbralMedio) {
            return new Color(241, 196, 15);  // Amarillo
        } else {
            return new Color(231, 76, 60);   // Rojo
        }
    }
    }

    // EXPORTAR A PDF USANDO ITEXT
    public void generarPDFReporte(ArrayList<String[]> listaReporte, JFreeChart grafico, Date fechaInicio, Date fechaFin) {
        Document documento = new Document();

        try {
            String rutaArchivo = "Reporte_Ventas_" + System.currentTimeMillis() + ".pdf";
            PdfWriter.getInstance(documento, new FileOutputStream(rutaArchivo));
            documento.open();

            // Agregar Encabezado y Tabla de datos
            agregarEncabezadoYTabla(documento, listaReporte, fechaInicio, fechaFin);

            // Insertar gráfico estadístico en el PDF
            agregarGraficoPDF(documento, grafico);

            documento.close();
            JOptionPane.showMessageDialog(
                    vista,
                    "¡Reporte y PDF generados con éxito!\nUbicación: " + new File(rutaArchivo).getAbsolutePath(),
                    "Proceso Exitoso",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (DocumentException | IOException e) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Error al generar el documento PDF: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void agregarEncabezadoYTabla(Document documento, ArrayList<String[]> lista, Date fechaInicio, Date fechaFin) throws DocumentException {
        com.itextpdf.text.Font fuenteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK);
        Paragraph titulo = new Paragraph("RESTAURANTE LA TABLITA\nREPORTE DE VENTAS POR PLATILLO", fuenteTitulo);
        titulo.setAlignment(Element.ALIGN_CENTER);
        documento.add(titulo);
        documento.add(new Paragraph(" "));

        String fInicio = (fechaInicio != null) ? fechaInicio.toString() : "N/A";
        String fFin = (fechaFin != null) ? fechaFin.toString() : "N/A";

        com.itextpdf.text.Font fuenteInfo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BaseColor.BLACK);
        documento.add(new Paragraph("Rango del Reporte: Desde " + fInicio + " Hasta " + fFin, fuenteInfo));
        documento.add(new Paragraph(" "));

        PdfPTable pdfTable = new PdfPTable(4);
        pdfTable.setWidthPercentage(100);

        String[] encabezados = {"Mesero", "Platillo", "Cantidad Vendida", "Total ($)"};
        for (String col : encabezados) {
            PdfPCell cell = new PdfPCell(new Phrase(col, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, BaseColor.BLACK)));
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
            cell.setHorizontalAlignment(Element.ALIGN_CENTER);
            pdfTable.addCell(cell);
        }

        double totalGeneral = 0.0;
        int cantidadGeneral = 0;

        for (String[] fila : lista) {
            pdfTable.addCell(new Phrase(fila[3], FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.BLACK)));
            pdfTable.addCell(new Phrase(fila[4], FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.BLACK)));

            PdfPCell cantCell = new PdfPCell(new Phrase(fila[5], FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.BLACK)));
            cantCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            pdfTable.addCell(cantCell);

            PdfPCell totalCell = new PdfPCell(new Phrase("$" + fila[6], FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.BLACK)));
            totalCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            pdfTable.addCell(totalCell);

            try {
                cantidadGeneral += Integer.parseInt(fila[5]);
                totalGeneral += Double.parseDouble(fila[6]);
            } catch (NumberFormatException ignored) {
            }
        }

        documento.add(pdfTable);
        documento.add(new Paragraph(" "));

        com.itextpdf.text.Font fuenteTotal = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK);
        Paragraph resumen = new Paragraph(String.format("Unidades Totales: %d  |  TOTAL RECAUDADO: $%.2f", cantidadGeneral, totalGeneral), fuenteTotal);
        resumen.setAlignment(Element.ALIGN_RIGHT);
        documento.add(resumen);
    }

    private void agregarGraficoPDF(Document documento, JFreeChart chart) throws DocumentException, IOException {
        if (chart != null) {
            BufferedImage bufferedImage = chart.createBufferedImage(500, 300);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(bufferedImage, "png", baos);

            Image imagenGrafico = Image.getInstance(baos.toByteArray());
            imagenGrafico.setAlignment(Element.ALIGN_CENTER);
            imagenGrafico.scaleToFit(460, 260);

            Paragraph subtitulo = new Paragraph("Representación Gráfica de Ventas", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.BLACK));
            subtitulo.setAlignment(Element.ALIGN_CENTER);

            documento.add(new Paragraph(" "));
            documento.add(subtitulo);
            documento.add(new Paragraph(" "));
            documento.add(imagenGrafico);
        }
    }

    public void setMenuVista(MenuVista menuvista) {
        this.menuvista = menuvista;
    }

    public void volver() {
        menuvista.setVisible(true);
        vista.dispose();
    }
}

