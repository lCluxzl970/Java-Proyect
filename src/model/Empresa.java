package model;

public class Empresa {

    private double saldo;

    public Empresa(double saldo){
        this.saldo = saldo;
    }

    public double getSaldo(){
        return saldo;
    }

    public void agregarSaldo(double monto){
        saldo += monto;
    }

    public boolean reducirSaldo(double monto){
        if(saldo >= monto){
            saldo -= monto;
            return true;
        }
        return false;
    }
}