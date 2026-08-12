package com.Modelo;

public class Platillo {

    private int idPlatillo;
    private String nombre;
    private double precio;
    private boolean disponible;

    public Platillo() {
    }

    public Platillo(int idPlatillo, String nombre, double precio, boolean disponible) {
        this.idPlatillo = idPlatillo;
        this.nombre = nombre;
        this.precio = precio;
        this.disponible = disponible;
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

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "nombre: " + nombre + " precio: " + precio;
    }

    
}
