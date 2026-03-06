package report;

import model.Ingreso;
import model.Gasto;
import java.util.List;

public class ReporteFinanzas {

    public void mostrarResumenFinanciero(List<Ingreso> ingresos, List<Gasto> gastos){

        double totalIngresos = 0;
        double totalGastos = 0;

        for(Ingreso i : ingresos){
            totalIngresos += i.getMonto();
        }

        for(Gasto g : gastos){
            totalGastos += g.getMonto();
        }

        double balance = totalIngresos - totalGastos;

        System.out.println("===== REPORTE FINANCIERO =====");
        System.out.println("Total ingresos: $" + totalIngresos);
        System.out.println("Total gastos: $" + totalGastos);
        System.out.println("Balance: $" + balance);
    }
}