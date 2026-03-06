package report;

import model.Transaccion;
import java.util.List;

public class ReporteVentas {

    public void mostrarVentas(List<Transaccion> transacciones){

        System.out.println("===== REPORTE DE VENTAS =====");

        double total = 0;

        for(Transaccion t : transacciones){

            System.out.println(
                    "Descripcion: " + t.getDescripcion() +
                            " | Monto: $" + t.getMonto() +
                            " | Usuario: " + t.getUsuario().getUsername() +
                            " | Fecha: " + t.getFecha()
            );

            total += t.getMonto();
        }

        System.out.println("Total de ventas: $" + total);
    }
}