package com.Modelo;

import com.Controlador.ConexionBDD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class Mesa {

    private int idMesa;
    private int numeroMesa;
    private String capacidad;

    public Mesa() {
    }

    public Mesa(int idMesa, int numeroMesa, String capacidad) {
        this.idMesa = idMesa;
        this.numeroMesa = numeroMesa;
        this.capacidad = capacidad;
    }

    public int getIdMesa() {
        return idMesa;
    }

    public void setIdMesa(int idMesa) {
        this.idMesa = idMesa;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(int numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    @Override
    public String toString() {
        return "mesa: "+numeroMesa ;
    }

    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();
    PreparedStatement ejecutar;
    ResultSet resultado;

    public ArrayList<Mesa> obtenerMesas() {
        ArrayList<Mesa> lMesa = new ArrayList<>();
        String sentenciaSQL = "{call sp_ObtenerMesas()}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                Mesa m = new Mesa();
                m.setIdMesa(res.getInt("id_mesa"));
                m.setNumeroMesa(res.getInt("numero_mesa"));
                m.setCapacidad(res.getString("capacidad"));
                lMesa.add(m);
            }
            res.close();
            ejecutar.close();

            return lMesa;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lMesa;
    }

}
