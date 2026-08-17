
package com.Modelo;

import com.Controlador.ConexionBDD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Mesero {
    private int idEmpleado;
    private String nombre;
    private String rol;
    private String Usuario;
    private String clave;

    public Mesero() {
    }

    public Mesero(int idEmpleado, String nombre, String rol, String Usuario, String clave) {
        this.idEmpleado = idEmpleado;
        this.nombre = nombre;
        this.rol = rol;
        this.Usuario = Usuario;
        this.clave = clave;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getUsuario() {
        return Usuario;
    }

    public void setUsuario(String Usuario) {
        this.Usuario = Usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    @Override
    public String toString() {
        return "Mesero{" + "nombre=" + nombre + ", rol=" + rol + ", Usuario=" + Usuario + ", clave=" + clave + '}';
    }
    
    
    
    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();
    PreparedStatement ejecutar;
    ResultSet resultado;
 
    public ArrayList<Mesero> obtenerMesero() {
        ArrayList<Mesero> lregistros = new ArrayList<>();
        try {
            String sentenciaSQL = "SELECT * FROM empleado";
            ejecutar = conectado.prepareStatement(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();
 
            while (res.next()) {
                Mesero m = new Mesero();
                m.setIdEmpleado(res.getInt("idEmpleado"));
                m.setNombre(res.getString("nombre"));
                m.setRol(res.getString("rol"));
                m.setUsuario(res.getString("Usuario"));
                m.setClave(res.getString("clave"));
                lregistros.add(m);
            }
            res.close();
            ejecutar.close();
            conectado.close();
 
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;
    }
}
