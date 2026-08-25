/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.Modelo;

import com.Controlador.ConexionBDD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Categoria {
   private int idCate;
   private String nombre;

    public Categoria() {
    }

    public Categoria(int idCate, String nombre) {
        this.idCate = idCate;
        this.nombre = nombre;
    }

    public int getIdCate() {
        return idCate;
    }

    public void setIdCate(int idCate) {
        this.idCate = idCate;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
   
    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();
    PreparedStatement ejecutar;
    ResultSet resultado;
 
    public ArrayList<Categoria> obtenerCategorias() {
        ArrayList<Categoria> lregistros = new ArrayList<>();
        String sentenciaSQL = "{call sp_ObtenerCategoria()}";
        
        try (CallableStatement ejecuta = conectado.prepareCall(sentenciaSQL)){
            ResultSet res = ejecuta.executeQuery();
 
            while (res.next()) {
                Categoria c = new Categoria();
                c.setIdCate(res.getInt("idCateg"));
                c.setNombre(res.getString("nombre_cate"));
                lregistros.add(c);
            }
            res.close();
            ejecuta.close();
            conectado.close();
        
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;
    }
}
