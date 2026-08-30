package com.Controlador;

import com.Modelo.Mesa;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import com.Vista.InicioSesionVista;
import java.awt.Menu;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import com.Controlador.OrdenControlador;

public class UsuarioControlador {

    private Usuario modelo;
    private InicioSesionVista vista;
    private DetalleOrdenVista vistaorden;
    private OrdenControlador ordenControlador;
    ArrayList<Usuario> lista;

    public UsuarioControlador() {
    }

    public UsuarioControlador(Usuario modelo, InicioSesionVista vista, DetalleOrdenVista vistaorden, OrdenControlador ordenControlador) {
        this.modelo = modelo;
        this.vista = vista;
        this.vistaorden = vistaorden;
        this.ordenControlador = ordenControlador;
    }

    private void acceder() {
        String user = vista.getTxtUsuario();
        String clave = vista.getPswContraseña();

        if (!user.isEmpty() && !clave.isEmpty()) {
            modelo.setUsuario(user);
            modelo.setClave(clave);
            int estado = modelo.comprobarCredencialesSp();
            
            if (estado == 1) {
                Usuario usurioLogueado = buscarId(modelo.getIdEmpleado());

                if(usurioLogueado != null){
                vistaorden.setTxtNombre(usurioLogueado.getNombre()); // se guarda el nombre 
                
                if (ordenControlador != null) {
                        ordenControlador.setMeseroLogueado(usurioLogueado);
                    }
                //vistaorden.setUsuarioLogueado(usurioLogueado); //se guarda el id 
                vistaorden.setVisible(true);
                vista.dispose();
                }
                
                //vistaorden.dispose();
                System.out.println("ACCESO CORRECTO");
                vista.dispose();
            } else if (estado == 0) {
                JOptionPane.showMessageDialog(null, "CREDENCIALES INCORRECTAS");
            }
        }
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
