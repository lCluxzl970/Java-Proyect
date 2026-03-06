package report;

import model.Producto;
import java.util.List;

public class ReporteInventario {

    public void mostrarInventario(List<Producto> productos){

        System.out.println("===== REPORTE DE INVENTARIO =====");

        for(Producto p : productos){

            System.out.println(
                    "Producto: " + p.getNombre() +
                            " | Cantidad: " + p.getCantidad()
            );
        }
    }

    public void productosBajoStock(List<Producto> productos){

        System.out.println("===== PRODUCTOS CON BAJO STOCK =====");

        for(Producto p : productos){

            if(p.getCantidad() < 5){

                System.out.println(
                        "Producto: " + p.getNombre() +
                                " | Cantidad: " + p.getCantidad()
                );
            }
        }
    }
}