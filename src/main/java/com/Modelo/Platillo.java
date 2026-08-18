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

    public Platillo(int idPlatillo, String nombre, double precio, int cantidad, Categoria categoria, PreparedStatement ejecutar, ResultSet resultado) {
        this.idPlatillo = idPlatillo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
        this.ejecutar = ejecutar;
        this.resultado = resultado;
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
    PreparedStatement ejecutar;
    ResultSet resultado;
    
     public int insertarPatilloSP(Platillo p,int idCategoria) {
        int idGenerado = -1;
        String sentenciaSQL = "{call sp_InsertarPlatillos(?,?,?,?,?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)){
            
            ejecutar.setString(1, p.getNombre());
            ejecutar.setDouble(2, precio);
            ejecutar.setInt(3, cantidad); 
            ejecutar.setInt(4, idCategoria);
            
            // parametro de salida idPlatillo 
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
    

}
