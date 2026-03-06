package service;

import model.Producto;
import java.util.ArrayList;
import java.util.List;

public class InventarioService {

    private List<Producto> productos = new ArrayList<>();

    public void agregarProducto(String nombre, int cantidad){

        Producto producto = new Producto(nombre, cantidad);
        productos.add(producto);

        System.out.println("Producto agregado correctamente.");
    }

    public void mostrarInventario(){

        System.out.println("===== INVENTARIO =====");

        for(Producto p : productos){

            System.out.println(
                    "Producto: " + p.getNombre() +
                            " | Cantidad: " + p.getCantidad()
            );
        }
    }

    public List<Producto> getProductos(){
        return productos;
    }
}