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

public class Usuario {

    private int idEmpleado;
    private String nombre;
    private String rol;
    private String Usuario;
    private String clave;

    public Usuario() {
    }

    public Usuario(int idEmpleado, String nombre, String rol, String Usuario, String clave) {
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
        return "nombre :" + nombre + ", rol :" + rol;
    }

    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();
    PreparedStatement ejecutar;
    ResultSet resultado;

    public ArrayList<Usuario> obtenerEmpleado() {
        ArrayList<Usuario> lregistros = new ArrayList<>();
        String sentenciaSQL = "{call sp_ObtenerUsuario()}";
        try (CallableStatement ejecuta = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecuta.executeQuery();

            while (res.next()) {
                Usuario m = new Usuario();
                m.setIdEmpleado(res.getInt("idEmpleado"));
                m.setNombre(res.getString("nombre"));
                m.setRol(res.getString("rol"));
                m.setUsuario(res.getString("usuario"));
                m.setClave(res.getString("clave"));
                lregistros.add(m);
            }
            res.close();
            ejecuta.close();
            

        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;
    }

    public int comprobarCredencialesSp() {
        boolean esvalido = false;
        String sentenciaSQL = "{call sp_validar_login(?, ?, ?, ?, ?, ?)}";

        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {

            ejecutar.setString(1, getUsuario());
            ejecutar.setString(2, getClave());

            ejecutar.registerOutParameter(3, Types.VARCHAR);
            ejecutar.registerOutParameter(4, Types.BOOLEAN);
            ejecutar.registerOutParameter(5, Types.VARCHAR);
            ejecutar.registerOutParameter(6, Types.INTEGER);

            // 3. Ejecutar el Stored Procedure
            ejecutar.execute();

            // 4. Recuperar la Primary Key recién insertada
            String mensaje = ejecutar.getString(3);
            boolean esValido = ejecutar.getBoolean(4);
            String rol = ejecutar.getString(5);
            int idUsuario = ejecutar.getInt(6);
            

            if (esValido) {
                this.setIdEmpleado(idUsuario);
                this.setRol(rol);
                System.out.println("Login OK.");
                return 1;
            } else {
                JOptionPane.showMessageDialog(null, mensaje);
                return 0;
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Comuníquese con el Administrador para solicitar ayuda.");
            System.err.println("Error en el conector MySQL JDBC: " + e.getMessage());
        }

        return 0;
    }
}
