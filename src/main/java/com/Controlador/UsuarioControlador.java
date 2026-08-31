package com.Controlador;

import com.Modelo.Categoria;
import com.Modelo.DetalleOrden;
import com.Modelo.Mesa;
import com.Modelo.Orden;
import com.Modelo.PDF;
import com.Modelo.Platillo;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import com.Vista.InicioSesionVista;
import com.Vista.MenuVista;
import java.awt.Menu;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuarioControlador {

    private Usuario modelo;
    private InicioSesionVista vista;
    private DetalleOrdenVista ordenVista;

    public UsuarioControlador() {
    }

    public UsuarioControlador(Usuario modelo, InicioSesionVista vista, DetalleOrdenVista ordenVista) {
        this.modelo = modelo;
        this.vista = vista;
        this.ordenVista = ordenVista;
    }

//    private void acceder() {
//        String user = vista.getTxtUsuario();
//        String clave = vista.getPswContraseña();
//        if (!user.isEmpty() && !clave.isEmpty()) {
//            modelo.setNombre(user);
//            modelo.setClave(clave);
//            int estado = modelo.comprobarCredencialesSp();
//            if (estado == 1) {
    ////                MenuVista m = new MenuVista();
////                m.setVisible(true);
//                vista.dispose();
//                ordenVista.setVisible(true);
//            } else if (estado == 0) {
//                JOptionPane.showMessageDialog(null, "CREDENCIALES INCORRECTAS");
//            }
//        }
//    }

    
    private void acceder() {
        String user = vista.getTxtUsuario();
        String clave = vista.getPswContraseña();

        if (!user.isEmpty() && !clave.isEmpty()) {
            modelo.setUsuario(user);
            modelo.setClave(clave);

            int estado = modelo.comprobarCredencialesSp();
            if (estado == 1) {
                Usuario usuarioLogueado = buscarId(modelo.getIdEmpleado());
                if (usuarioLogueado == null) {
                    JOptionPane.showMessageDialog(null, "Error al recuperar los datos del usuario.");
                    return;
                }
                ordenVista.setTxtNombre(usuarioLogueado.getNombre());
                ordenVista.setUsuarioLogueado(usuarioLogueado);

                String rol = usuarioLogueado.getRol();
                if (rol != null && rol.equalsIgnoreCase("admin")) {
                    abrirMenuAdmin(usuarioLogueado);
                } else {
                    tomarOrden(usuarioLogueado);
                }
                vista.dispose();
            } else if (estado == 0) {
                vista.setTxtUsuario("");
                vista.setPswContraseña("");
                JOptionPane.showMessageDialog(null, "CREDENCIALES INCORRECTAS, VERIFIQUE NUEVAMENTE");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Debe ingresar usuario y contraseña.");
        }
    }

    private Usuario buscarId(int idEmpleado) {
        Usuario u = new Usuario();
        ArrayList<Usuario> lista = u.obtenerEmpleado();
        if (lista != null) {
            for (Usuario emp : lista) {
                if (emp.getIdEmpleado() == idEmpleado) {
                    return emp;
                }
            }
        }
        return null;
    }

    public void tomarOrden(Usuario usuarioLogueado) {
        Mesa modelom = new Mesa();
        Platillo platilloMod = new Platillo();
        Categoria modeloCate = new Categoria();
        Orden modeloOrden = new Orden();

        MesaControlador controlMesa = new MesaControlador(modelom, ordenVista);
        CategoriaControlador controlCate = new CategoriaControlador(modeloCate, ordenVista);
        DescuentoOrdenControlador controlDet = new DescuentoOrdenControlador(ordenVista, platilloMod);
        OrdenControlador controlOrden = new OrdenControlador(modeloOrden, ordenVista,controlDet);
        DetalleOrdenControlador controlDetalleOrden = new DetalleOrdenControlador(ordenVista);
        PDFControlador controlPdf = new PDFControlador(new PDF(), ordenVista);

        ordenVista.setControlador(controlDet);
        ordenVista.getBtnMas().addActionListener(e -> controlDet.agregarOrdenDetalleTabla());

        ordenVista.getBtnGuardar().addActionListener(e -> {
            int idOrdenGenerado = controlOrden.guardarOrden();

            if (idOrdenGenerado > 0) {
                List<DetalleOrden> lineas = controlDet.getLineasOrden();
                String notas = ordenVista.getTblaDetalleProd();

                controlDetalleOrden.guardarDetalles(lineas, idOrdenGenerado, notas);

                controlPdf.guardarPDF(); // se genera solo aquí, tras guardar exitosamente

                ordenVista.setTxtSubtotal(0.0);
                ordenVista.setTxtDescuento("0.00");
                ordenVista.setTxtTotal("0.00");
                ordenVista.setSpnnCantidad(1);
            }
        });

        controlMesa.cargarFecha();

        ordenVista.setVisible(true);

    }

    private void abrirMenuAdmin(Usuario usuarioLogueado) {
        MenuVista menu = new MenuVista();
        MenuControlador controlMenu = new MenuControlador(menu, usuarioLogueado);
        controlMenu.iniciar();
    }

    public void iniciar() {
        vista.getBtnInicio().addActionListener(e -> acceder());
        vista.setVisible(true);
    }

}
