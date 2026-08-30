package com.Controlador;

import com.Modelo.Mesa;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import com.Vista.InicioSesionVista;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import com.Modelo.Categoria;
import com.Modelo.Orden;
import com.Modelo.Platillo;

public class UsuarioControlador {

    private Usuario modelo;
    private InicioSesionVista vista;
    ArrayList<Usuario> lista;

    public UsuarioControlador() {
    }

    public UsuarioControlador(Usuario modelo, InicioSesionVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    private void acceder() {
        String user = vista.getTxtUsuario();
        String clave = vista.getPswContraseña();

        if (!user.isEmpty() && !clave.isEmpty()) {
            modelo.setUsuario(user);
            modelo.setClave(clave);
            int estado = modelo.comprobarCredencialesSp();

            if (estado == 1) {
                Usuario usuarioLogueado = buscarId(modelo.getIdEmpleado());

                if (usuarioLogueado != null) {
                    System.out.println("ACCESO CORRECTO");
                    
                    // 1. Abrir la pantalla con todas las dependencias inicializadas dinámicamente
                    abrirPantallaPedido(usuarioLogueado);
                    
                    // 2. Cerrar la vista de Login
                    vista.dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Error al cargar la información del usuario.");
                }
            } else if (estado == 0) {
                JOptionPane.showMessageDialog(null, "CREDENCIALES INCORRECTAS");
            }
        }
    }

//        private void acceder(){
//        String user=vista.getTxtUsuario();
//        String clave=vista.getPswContraseña();
//        if(!user.isEmpty() && !clave.isEmpty()){
//            modelo.setNombre(user);
//            modelo.setClave(clave);
//            int estado=modelo.comprobarCredencialesSp();
//            if(estado==1){
//                Menu m=new Menu();
//                m.setVisible(true);
//                vista.dispose();
//            }else if(estado==0){
//                JOptionPane.showMessageDialog(null, "CREDENCIALES INCORRECTAS");
//            }
//        
//        }
//        
//    }
    private void abrirPantallaPedido(Usuario usuarioLogueado) {
        // 1. Instanciar la vista de la orden
        DetalleOrdenVista vistaOrden = new DetalleOrdenVista();

        // 2. Instanciar los modelos
        Mesa modeloMesa = new Mesa();
        Platillo modeloPlatillo = new Platillo();
        Categoria modeloCategoria = new Categoria();
        Orden modeloOrden = new Orden();

        // 3. Instanciar los controladores
        MesaControlador controlMesa = new MesaControlador(modeloMesa, vistaOrden);
        CategoriaControlador controlCategoria = new CategoriaControlador(modeloCategoria, vistaOrden);
        DescuentoOrdenControlador controlDetalle = new DescuentoOrdenControlador(vistaOrden, modeloPlatillo);
        OrdenControlador controlOrden = new OrdenControlador(modeloOrden, vistaOrden, controlDetalle);

        // 4. Inyectar la sesión del usuario directamente al controlador y la vista
        controlOrden.setMeseroLogueado(usuarioLogueado);
        vistaOrden.setTxtNombre(usuarioLogueado.getNombre());

        // 5. Configurar eventos y cargar datos iniciales
        vistaOrden.setControlador(controlDetalle);
        vistaOrden.getBtnMas().addActionListener(e -> controlDetalle.agregarOrdenDetalleTabla());
        vistaOrden.getBtnGuardar().addActionListener(e -> controlOrden.guardarOrden());

        controlMesa.cargarFecha();

        // 6. Hacer visible el pedido
        vistaOrden.setVisible(true);
    }

    private Usuario buscarId(int idEmpleado) {
        Usuario u = new Usuario();
        lista = u.obtenerEmpleado();
        for (Usuario emp : lista) {
            if (emp.getIdEmpleado() == idEmpleado) {
                return emp;
            }
        }
        return null;
    }

    public void iniciar() {
        vista.getBtnInicio().addActionListener(e -> acceder());
        vista.setVisible(true);

    }

}
