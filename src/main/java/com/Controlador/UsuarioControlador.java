package com.Controlador;

import com.Modelo.Mesa;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import com.Vista.InicioSesionVista;
import java.awt.Menu;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class UsuarioControlador {

    private Usuario modelo;
    private InicioSesionVista vista;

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
            modelo.setNombre(user);
            modelo.setClave(clave);
            int estado = modelo.comprobarCredencialesSp();
            if (estado == 1) {
                Menu m = new Menu();
                m.setVisible(true);
                vista.dispose();
            } else if (estado == 0) {
                JOptionPane.showMessageDialog(null, "CREDENCIALES INCORRECTAS");
            }

        }

    }

    public void iniciar() {
        vista.getjButton1().addActionListener(e -> acceder());
        vista.setVisible(true);
    }

}
