package com.Vista;

import com.Controlador.CategoriaControlador;
import com.Controlador.MesaControlador;
import com.Controlador.UsuarioControlador;
import com.Modelo.Categoria;
import com.Modelo.Mesa;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;

public class MainDos {

    public static void main(String[] args) {
        Mesa modelo = new Mesa();
        Usuario modeloUsuario = new Usuario();
        Categoria modeloCate = new Categoria();
        DetalleOrdenVista vista = new DetalleOrdenVista();
        
        MesaControlador controlMesa = new MesaControlador(modelo, vista);
        UsuarioControlador controlUsuario = new UsuarioControlador(modeloUsuario, vista);
        CategoriaControlador controlCate = new CategoriaControlador(modeloCate, vista);

        controlMesa.cargarFecha();
        
    }
}
