package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.DetalleOrden;
import com.Modelo.Mesa;
import com.Modelo.Orden;
import com.Modelo.PDF;
import com.Modelo.Platillo;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import com.Vista.MenuVista;
import com.Vista.PlatilloVista;
import java.util.List;

public class MenuControlador {

    private MenuVista vistam;
    private Usuario usuarioLogueado;

    public MenuControlador() {
    }

    public MenuControlador(MenuVista vistam) {
        this.vistam = vistam;
    }

    public MenuControlador(MenuVista vistam, Usuario usuarioLogueado) {
        this.vistam = vistam;
        this.usuarioLogueado = usuarioLogueado;
    }

    public void gestionProducto() {
        Platillo modelo = new Platillo();
        PlatilloVista vista = new PlatilloVista();
        PlatilloControlador control = new PlatilloControlador(modelo, vista);
        control.iniciar();

        vista.setVisible(true);
        this.vistam.dispose();
    }

  public void tomarOrden() {
        Mesa modelom = new Mesa();
        Platillo platilloMod = new Platillo();
        Categoria modeloCate = new Categoria();
        Orden modeloOrden = new Orden();
 
        DetalleOrdenVista vista = new DetalleOrdenVista();
 
        if (usuarioLogueado != null) {
            vista.setTxtNombre(usuarioLogueado.getNombre());
            vista.setUsuarioLogueado(usuarioLogueado);
        }
 
        MesaControlador controlMesa = new MesaControlador(modelom, vista);
        CategoriaControlador controlCate = new CategoriaControlador(modeloCate, vista);
        DescuentoOrdenControlador controlDet = new DescuentoOrdenControlador(vista, platilloMod);
        OrdenControlador controlOrden = new OrdenControlador(modeloOrden, vista,controlDet);
        DetalleOrdenControlador controlDetalleOrden = new DetalleOrdenControlador(vista);
        PDFControlador controlPdf = new PDFControlador(new PDF(), vista);
 
        vista.setControlador(controlDet);
        vista.getBtnMas().addActionListener(e -> controlDet.agregarOrdenDetalleTabla());
 
        vista.getBtnGuardar().addActionListener(e -> {
            int idOrdenGenerado = controlOrden.guardarOrden();
 
            if (idOrdenGenerado > 0) {
                List<DetalleOrden> lineas = controlDet.getLineasOrden();
                String notas = vista.getTblaDetalleProd();
 
                controlDetalleOrden.guardarDetalles(lineas, idOrdenGenerado, notas);
 
                controlPdf.guardarPDF();
                vista.setTxtSubtotal(0.0);
                vista.setTxtDescuento("0.00");
                vista.setTxtTotal("0.00");
                vista.setSpnnCantidad(1);
            }
        });
 
        controlMesa.cargarFecha();
 
        vista.setVisible(true);
        this.vistam.dispose();
    }

    public void salir() {
        vistam.setVisible(false);
    }

    public void iniciar() {
        vistam.getBntGestionProducto().addActionListener(e -> gestionProducto());
        vistam.getBtnTomarOrden().addActionListener(e -> tomarOrden());
        vistam.getBtnSalir().addActionListener(e -> salir());
        vistam.setVisible(true);
    }
}
