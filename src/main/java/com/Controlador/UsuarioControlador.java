
package com.Controlador;

import com.Modelo.Mesa;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;
import java.util.ArrayList;

public class UsuarioControlador {
    private Usuario modelo;
    private DetalleOrdenVista vista;

    public UsuarioControlador() {
    }

    public UsuarioControlador(Usuario modelo, DetalleOrdenVista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    
//  public void cargarMesero() {
//        Usuario u = new Usuario();
//        ArrayList<Usuario> mesero = u.obtenerEmpleado();
//        vista.cargarMesero(mesero);
//        
//    }
}
