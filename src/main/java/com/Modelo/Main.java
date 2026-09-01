package com.Modelo;

import com.Controlador.ConexionBDD;
import com.Controlador.MenuControlador;
import com.Controlador.PlatilloControlador;
import com.Controlador.ReporteControlador;
import com.Controlador.UsuarioControlador;
import com.Vista.DetalleOrdenVista;
import com.Vista.InicioSesionVista;
import com.Vista.MenuVista;
import com.Vista.PlatilloVista;
import com.Vista.ReporteVista;

public class Main {

    public static void main(String[] args) {
        ConexionBDD cn = new ConexionBDD();
        cn.conectar();

//        MenuVista m = new MenuVista();
//        MenuControlador mc = new MenuControlador(m);
//        mc.iniciar();
//        
//        InicioSesionVista iv = new InicioSesionVista();
//        UsuarioControlador uc = new UsuarioControlador();
//        uc.iniciar();


        //Instanciar la vista de Login y el modelo
        InicioSesionVista iv = new InicioSesionVista();
        Usuario modeloUsuario = new Usuario();
        DetalleOrdenVista orden = new DetalleOrdenVista();

        UsuarioControlador uc = new UsuarioControlador(modeloUsuario, iv, orden);
        uc.iniciar();

//        Platillo modeloPlatillo = new Platillo();
//        ReporteVista vistaReporte = new ReporteVista();
//
//        ReporteControlador reporteControlador = new ReporteControlador(modeloPlatillo, vistaReporte);
//        reporteControlador.cargarProductos();
//        vistaReporte.setVisible(true);
    }
}
