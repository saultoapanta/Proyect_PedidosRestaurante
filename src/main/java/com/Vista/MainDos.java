package com.Vista;

import com.Controlador.CategoriaControlador;
import com.Controlador.DetalleOrdenControlador;
import com.Controlador.MesaControlador;
import com.Controlador.UsuarioControlador;
import com.Modelo.Categoria;
import com.Modelo.Mesa;
import com.Modelo.Platillo;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;

public class MainDos {

    public static void main(String[] args) {
        
        //Usuario modeloUsuario = new Usuario();
        //UsuarioControlador controlUsuario = new UsuarioControlador(modeloUsuario, vista);
        Mesa modelo = new Mesa();
        Platillo platilloMod = new Platillo();
        Categoria modeloCate = new Categoria();
        DetalleOrdenVista vista = new DetalleOrdenVista();
        
        MesaControlador controlMesa = new MesaControlador(modelo, vista);
        CategoriaControlador controlCate = new CategoriaControlador(modeloCate, vista);
        DetalleOrdenControlador controlDet = new DetalleOrdenControlador(vista, platilloMod);
        vista.setControlador(controlDet);
        controlMesa.cargarFecha();
        
        vista.setVisible(true);
    }
}
