package model;

import java.time.LocalDateTime;

public abstract class Transaccion {

    protected double monto;
    protected String descripcion;
    protected LocalDateTime fecha;
    protected Usuario usuario;

    public Transaccion(double monto,
                       String descripcion,
                       Usuario usuario){

        this.monto = monto;
        this.descripcion = descripcion;
        this.usuario = usuario;
        this.fecha = LocalDateTime.now(); // fecha automática
    }

    public double getMonto(){
        return monto;
    }

    public Usuario getUsuario(){
        return usuario;
    }

    public LocalDateTime getFecha(){
        return fecha;
    }

    public String getDescripcion(){
        return descripcion;
    }

    public abstract String mostrarDetalle();
}