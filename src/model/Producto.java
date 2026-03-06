package model;

public class Producto {

    private String nombre;
    private int cantidad;

    public Producto(String nombre, int cantidad){
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    // GETTERS
    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    // SETTERS
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    // Comportamiento básico del modelo
    public void aumentarStock(int cantidad){
        this.cantidad += cantidad;
    }

    public boolean reducirStock(int cantidad){
        if(this.cantidad >= cantidad){
            this.cantidad -= cantidad;
            return true;
        }
        return false;
    }
}