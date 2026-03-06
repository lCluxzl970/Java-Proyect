package service;

import model.*;

import java.util.ArrayList;

public class FinanzasService {

    private Empresa empresa;
    private AuthService authService;
    private ArrayList<Transaccion> listaTransacciones = new ArrayList<>();

    public FinanzasService(Empresa empresa,
                           AuthService authService){

        this.empresa = empresa;
        this.authService = authService;
    }

    public void agregarIngreso(double monto, String descripcion){

        Usuario usuario = authService.getUsuarioActivo();

        Ingreso ingreso =
                new Ingreso(monto, descripcion, usuario);

        empresa.agregarSaldo(monto);
        listaTransacciones.add(ingreso);

        System.out.println("Ingreso registrado.");
    }

    public void agregarGasto(double monto, String descripcion){

        Usuario usuario = authService.getUsuarioActivo();

        if(empresa.reducirSaldo(monto)){

            Gasto gasto =
                    new Gasto(monto, descripcion, usuario);

            listaTransacciones.add(gasto);
            System.out.println("Gasto registrado.");

        }else{
            System.out.println("Saldo insuficiente.");
        }
    }

    public void mostrarTransacciones(){

        System.out.println("\n--- TRANSACCIONES ---");

        for(Transaccion t : listaTransacciones){
            System.out.println(t.mostrarDetalle());
        }
    }

    public double getSaldoActual(){
        return empresa.getSaldo();
    }
}