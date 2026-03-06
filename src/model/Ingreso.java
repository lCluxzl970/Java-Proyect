package model;

public class Ingreso extends Transaccion {

    public Ingreso(double monto,
                   String descripcion,
                   Usuario usuario){

        super(monto, descripcion, usuario);
    }

    @Override
    public String mostrarDetalle(){
        return "Ingreso $" + monto +
                " | Usuario: " + usuario.getUsername() +
                " | Fecha: " + fecha +
                " | Concepto: " + descripcion;
    }
}