package com.Modelo;

import com.Controlador.CategoriaControlador;
import com.Controlador.ConexionBDD;
import com.Controlador.DescuentoOrdenControlador;
import com.Controlador.MenuControlador;
import com.Controlador.MesaControlador;
import com.Controlador.OrdenControlador;
import com.Controlador.PlatilloControlador;
import com.Controlador.UsuarioControlador;
import com.Vista.DetalleOrdenVista;
import com.Vista.InicioSesionVista;
import com.Vista.MenuVista;
import com.Vista.PlatilloVista;

public class Main {

    public static void main(String[] args) {
//        ConexionBDD cn = new ConexionBDD();
//        cn.conectar();  
//
//        
//        InicioSesionVista inicio = new InicioSesionVista();
//        DetalleOrdenVista vistaOrden = new DetalleOrdenVista();
// 
//        // Se arma toda la pantalla de Pedido de una vez (aunque todavía no
//        // sea visible), para que ya esté lista en cuanto el login tenga éxito.
//        Mesa modeloMesa = new Mesa();
//        Platillo modeloPlatillo = new Platillo();
//        Categoria modeloCategoria = new Categoria();
//        Orden modeloOrden = new Orden();
// 
//        MesaControlador controlMesa = new MesaControlador(modeloMesa, vistaOrden);
//        CategoriaControlador controlCategoria = new CategoriaControlador(modeloCategoria, vistaOrden);
//        DescuentoOrdenControlador controlDetalle = new DescuentoOrdenControlador(vistaOrden, modeloPlatillo);
//        OrdenControlador controlOrden = new OrdenControlador(modeloOrden, vistaOrden, controlDetalle);
// 
//        vistaOrden.setControlador(controlDetalle);
//        vistaOrden.getBtnMas().addActionListener(e -> controlDetalle.agregarOrdenDetalleTabla());
//        vistaOrden.getBtnGuardar().addActionListener(e -> controlOrden.guardarOrden());
//        controlMesa.cargarFecha();
// 
//        // Login: valida credenciales y, si son correctas, muestra vistaOrden
//        // ya con el nombre del usuario logueado capturado en el textfield.
//        Usuario modeloUsuario = new Usuario();
//        UsuarioControlador controlUsuario = new UsuarioControlador(modeloUsuario, inicio, vistaOrden,controlOrden);
//        controlUsuario.iniciar();
        
        
        
        InicioSesionVista vistaLogin = new InicioSesionVista();
        Usuario modeloUsuario = new Usuario();
        
        UsuarioControlador controlUsuario = new UsuarioControlador(modeloUsuario, vistaLogin);
        controlUsuario.iniciar();
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
//        MenuVista m = new MenuVista();
//        MenuControlador mc = new MenuControlador(m);
//        mc.iniciar();
        
//        InicioSesionVista inicio = new InicioSesionVista();
//        Usuario modelo = new Usuario();
//        UsuarioControlador usuario = new UsuarioControlador(modelo, inicio);
//        usuario.iniciar();
    }
}
