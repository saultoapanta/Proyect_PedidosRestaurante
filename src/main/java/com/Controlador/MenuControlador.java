
package com.Controlador;

import com.Vista.MenuVista;
import com.Vista.PlatilloVista;

public class MenuControlador {
    private MenuVista vistam;

    public MenuControlador() {
    }

    public MenuControlador(MenuVista vistam) {
        this.vistam = vistam;
    }
    
    public void gestionProducto(){
        PlatilloVista pv = new PlatilloVista();
        pv.setVisible(true);
        vistam.dispose();
    }
    public void iniciar(){
        vistam.getBntGestionProducto().addActionListener(e->gestionProducto());
        vistam.setVisible(true);
    }
}
