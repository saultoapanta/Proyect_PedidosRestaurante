package com.Vista;

import com.Controlador.CategoriaControlador;
import com.Controlador.DescuentoOrdenControlador;
import com.Controlador.MesaControlador;
import com.Controlador.OrdenControlador;
import com.Controlador.UsuarioControlador;
import com.Modelo.Categoria;
import com.Modelo.DetalleOrden;
import com.Modelo.Mesa;
import com.Modelo.Platillo;
import com.Modelo.Usuario;
import com.Vista.DetalleOrdenVista;

public class MainGeneral {

    public static void main(String[] args) {
        
        //Usuario modeloUsuario = new Usuario();
        //UsuarioControlador controlUsuario = new UsuarioControlador(modeloUsuario, vista);
        // OrdenControlador orden = new OrdenControlador(modelo, vista);
        
        
        Mesa modelom = new Mesa();
        Platillo platilloMod = new Platillo();
        Categoria modeloCate = new Categoria();
        DetalleOrden modelo = new DetalleOrden();
        
        
        DetalleOrdenVista vista = new DetalleOrdenVista();
        
        MesaControlador controlMesa = new MesaControlador(modelom, vista);
        CategoriaControlador controlCate = new CategoriaControlador(modeloCate, vista);
        DescuentoOrdenControlador controlDet = new DescuentoOrdenControlador(vista, platilloMod);
        
        vista.setControlador(controlDet);
        vista.getBtnMas().addActionListener(e -> controlDet.agregarOrdenDetalleTabla());
        controlMesa.cargarFecha();
        vista.setVisible(true);
    }
}
