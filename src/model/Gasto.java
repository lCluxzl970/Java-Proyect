package model;

public class Gasto extends Transaccion {

    public Gasto(double monto,
                 String descripcion,
                 Usuario usuario){

        super(monto, descripcion, usuario);
    }

    @Override
    public String mostrarDetalle(){
        return "Gasto $" + monto +
                " | Usuario: " + usuario.getUsername() +
                " | Fecha: " + fecha +
                " | Concepto: " + descripcion;
    }
}