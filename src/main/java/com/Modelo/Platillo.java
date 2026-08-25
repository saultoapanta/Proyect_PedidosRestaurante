package com.Modelo;

import com.Controlador.ConexionBDD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Platillo {

    private int idPlatillo;
    private String nombre;
    private double precio;
    private int cantidad;
    private Categoria categoria;

    public Platillo() {
    }

    public Platillo(int idPlatillo, String nombre, double precio, int cantidad, Categoria categoria ) {
        this.idPlatillo = idPlatillo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    public int getIdPlatillo() {
        return idPlatillo;
    }

    public void setIdPlatillo(int idPlatillo) {
        this.idPlatillo = idPlatillo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
    
       public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "nombre: " + nombre + " precio: " + precio + "cantidad: "+ cantidad;
    }
    
    
    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();
   
    ResultSet resultado;
    
     public int insertarPatilloSP(Platillo p,int idCategoria) {
        int idGenerado = -1;
        String sentenciaSQL = "{call sp_InsertarPlatillos(?,?,?,?,?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)){
            
            ejecutar.setString(1, p.getNombre());
            ejecutar.setDouble(2, p.getPrecio());
            ejecutar.setInt(3, p.getCantidad()); 
            ejecutar.setInt(4, idCategoria);
            
            ejecutar.registerOutParameter(5, Types.INTEGER);
            
            ejecutar.execute();
            
            //Recuperar la Primary Key recién insertada
            idGenerado = ejecutar.getInt(5);
            
            if (idGenerado > -1) {
                System.out.println("Platillo registrado con exito");
                ejecutar.close();
            } else {
                System.out.println("El platillo no ha sido registrado,"
                        + " revise que los datos ingresados sean correctos");
            }
            //conectado.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Comuniquese con el Administrador para solicitar ayuda");
            System.out.println("---------------" + e);
        }
        return idGenerado;
    }
    
     
     public ArrayList<String[]> obtenerPlatillo() {
        ArrayList<String[]> lPlatillo = new ArrayList<>();
        String sentenciaSQL = "{call sp_ObtenerPlatillos()}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)){
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] lisProductos = new String[5];
                lisProductos[0] = res.getInt("idplatillo")+"";
                lisProductos[1] = res.getString("nombre");
                lisProductos[2] = res.getDouble("precio")+"";
                lisProductos[3] = res.getInt("cantidad")+"";
                lisProductos[4] = res.getInt("idcateg")+"";
                lPlatillo.add(lisProductos);
            }
            res.close();
            ejecutar.close();
           
            return lPlatillo;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lPlatillo;
    }

     
    //platillos por categoria 
     public ArrayList<Platillo> PlatillosCategoria(int idCateg) {
    ArrayList<Platillo> lista = new ArrayList<>();
    String sentenciaSQL = "{call sp_ObtenerPlatillosCate(?)}";
    ConexionBDD conexion = new ConexionBDD();
    try {
        CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL);
        ejecutar.setInt(1, idCateg);
        ResultSet res = ejecutar.executeQuery();

        while (res.next()) {
            Platillo p = new Platillo();
            p.setIdPlatillo(res.getInt("idplatillo"));
            p.setNombre(res.getString("nombre"));
            p.setPrecio(res.getDouble("precio"));
            lista.add(p);
        }
        res.close();
        ejecutar.close();
        conectado.close();
    } catch (SQLException e) {
        System.out.println("Error al obtener platillos: " + e.getMessage());
    }

    return lista;
}
}
