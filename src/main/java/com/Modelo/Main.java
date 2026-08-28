package com.Modelo;

import com.Controlador.ConexionBDD;
import com.Controlador.MenuControlador;
import com.Controlador.PlatilloControlador;
import com.Vista.MenuVista;
import com.Vista.PlatilloVista;

public class Main {

    public static void main(String[] args) {
        ConexionBDD cn = new ConexionBDD();
        cn.conectar();  

        MenuVista m = new MenuVista();
        MenuControlador mc = new MenuControlador(m);
        mc.iniciar();
    }
}
