package com.Modelo;

import com.Controlador.ConexionBDD;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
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
    private String estado;
    private Categoria categoria;

    public Platillo() {
    }

    public Platillo(int idPlatillo, String nombre, double precio, int cantidad, String estado, Categoria categoria) {
        this.idPlatillo = idPlatillo;
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.estado = estado;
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

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return nombre;
    }

    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();

    ResultSet resultado;

    public int insertarPatilloSP(Platillo p, int idCategoria) {
        int idGenerado = -1;
        String sentenciaSQL = "{call sp_InsertarPlatillos(?,?,?,?,?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {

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
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] lisProductos = new String[6];
                lisProductos[0] = res.getInt("idplatillo") + "";
                lisProductos[1] = res.getString("nombre");
                lisProductos[2] = res.getDouble("precio") + "";
                lisProductos[3] = res.getInt("cantidad") + "";
                lisProductos[4] = res.getString("nombre_cate");
                lisProductos[5] = res.getString("estado");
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

    public ArrayList<Platillo> PlatillosCategorias(int idCateg) {
        ArrayList<Platillo> lista = new ArrayList<>();
        String sentenciaSQL = "{call sp_ObtenerPlatillosCate(?)}";
        try (CallableStatement ejecutar = conectado.prepareCall(sentenciaSQL)) {
            ejecutar.setInt(1, idCateg);
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                Platillo p = new Platillo();
                p.setIdPlatillo(res.getInt("idPlatillo"));
                p.setNombre(res.getString("nombre"));
                p.setPrecio(res.getDouble("precio"));
                p.setCantidad(res.getInt("cantidad"));
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener platillos: " + e.getMessage());
        }
        return lista;
    }

    public boolean actualizarPlatillo() {
        boolean actualizado = false;
        String sentenciaSQL = "{call sp_ActualizarPlatillo(?,?,?,?,?,?)}";
        try (CallableStatement ejecut = conectado.prepareCall(sentenciaSQL)) {

            ejecut.setInt(1, idPlatillo);
            ejecut.setString(2, nombre);
            ejecut.setDouble(3, precio);
            ejecut.setInt(4, cantidad);
            ejecut.setInt(5, categoria.getIdCate());
            ejecut.registerOutParameter(6, java.sql.Types.INTEGER);
            ejecut.execute();

            int filasAfectadas = ejecut.getInt(6);
            actualizado = filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar" + e);
        }
        return actualizado;
    }

    public boolean modificarEstado(int idPlatillo, String estado) {
        boolean actualizado = false;
        String sentenciaSQL = "{call sp_EstadoPlatillo(?,?,?)}";
        try (CallableStatement ejecut = conectado.prepareCall(sentenciaSQL)) {
            ejecut.setInt(1, idPlatillo);
            ejecut.setString(2, estado);
            ejecut.registerOutParameter(3, java.sql.Types.INTEGER);
            ejecut.execute();

            int filasAfectadas = ejecut.getInt(3);
            actualizado = filasAfectadas > 0;

            System.out.println("actualizado correctamente ");
        } catch (SQLException e) {
            System.out.println("Error al modificar el estado " + e);
        }
        return actualizado;

    }
    

    // Método para consultar el SP de reportes 
    public ArrayList<String[]> obtenerReporteVentasSP(Date fechaInicio, int idEmpleado, int idPlatillo) {
        ArrayList<String[]> lista = new ArrayList<>();
        String sql = "{call sp_reportesVentaPlatillo(?, ?, ?)}";

        try (CallableStatement cs = conectado.prepareCall(sql)) {

            cs.setDate(1, fechaInicio);
            cs.setInt(2, idEmpleado);
            cs.setInt(3, idPlatillo);

            try (ResultSet rs = cs.executeQuery()) {
                while (rs.next()) {
                    String[] fila = new String[7];
                    fila[0] = rs.getString("fecha_inicio");
                    fila[1] = rs.getString("fecha_fin");
                    fila[2] = String.valueOf(rs.getInt("idEmpleado"));
                    fila[3] = rs.getString("mesero");
                    fila[4] = rs.getString("platillo");
                    fila[5] = String.valueOf(rs.getInt("cantidad_total"));
                    fila[6] = String.valueOf(rs.getDouble("total_ventas"));

                    lista.add(fila);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al ejecutar sp_reportesVentaPlatillo: " + e.getMessage());
        }

        return lista;
    }

}
