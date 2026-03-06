package ui;

import model.*;
import service.*;
import report.*;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {


    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        AuthService authService = new AuthService();

        System.out.println("===== LOGIN =====");

        System.out.print("Usuario: ");
        String user = scan.nextLine();

        System.out.print("Password: ");
        String pass = scan.nextLine();

        if(!authService.login(user, pass)){
            System.out.println("Credenciales incorrectas.");
            return;
        }

        Usuario usuario = authService.getUsuarioActivo();

        Empresa empresa = new Empresa(50000);

        FinanzasService finanzas =
                new FinanzasService(empresa, authService);

        InventarioService inventario =
                new InventarioService();

        // REPORTES
        ReporteInventario reporteInventario =
                new ReporteInventario();

        ReporteVentas reporteVentas =
                new ReporteVentas();

        ReporteFinanzas reporteFinanzas =
                new ReporteFinanzas();

        int opcion = 0;

        while(opcion != 99){

            try {

                System.out.println("\n===== MENU =====");

                if(usuario.getRol()
                        .tienePermiso(Permiso.REGISTRAR_INGRESO))
                    System.out.println("1. Registrar Ingreso");

                if(usuario.getRol()
                        .tienePermiso(Permiso.REGISTRAR_GASTO))
                    System.out.println("2. Registrar Gasto");

                if(usuario.getRol()
                        .tienePermiso(Permiso.VER_HISTORIAL))
                    System.out.println("3. Ver Historial");

                if(usuario.getRol()
                        .tienePermiso(Permiso.VER_INVENTARIO))
                    System.out.println("4. Ver Inventario");

                if(usuario.getRol()
                        .tienePermiso(Permiso.GESTIONAR_INVENTARIO))
                    System.out.println("5. Agregar Producto");

                System.out.println("6. Reportes");

                System.out.println("99. Salir");

                System.out.print("Seleccione opcion: ");
                opcion = scan.nextInt();
                scan.nextLine();

                switch(opcion){

                    case 1:
                        System.out.print("Monto: ");
                        double montoI = scan.nextDouble();
                        scan.nextLine();

                        System.out.print("Descripcion: ");
                        String descI = scan.nextLine();

                        finanzas.agregarIngreso(montoI, descI);
                        break;

                    case 2:
                        System.out.print("Monto: ");
                        double montoG = scan.nextDouble();
                        scan.nextLine();

                        System.out.print("Descripcion: ");
                        String descG = scan.nextLine();

                        finanzas.agregarGasto(montoG, descG);
                        break;

                    case 3:
                        finanzas.mostrarTransacciones();
                        break;

                    case 4:
                        inventario.mostrarInventario();
                        break;

                    case 5:
                        System.out.print("Nombre producto: ");
                        String nombre = scan.nextLine();

                        System.out.print("Cantidad: ");
                        int cantidad = scan.nextInt();

                        inventario.agregarProducto(nombre, cantidad);
                        break;

                    case 6:

                        System.out.println("\n===== REPORTES =====");
                        System.out.println("1. Reporte Inventario");
                        System.out.println("2. Productos Bajo Stock");

                        int r = scan.nextInt();
                        scan.nextLine();

                        switch(r){

                            case 1:
                                reporteInventario.mostrarInventario(
                                        inventario.getProductos());
                                break;

                            case 2:
                                reporteInventario.productosBajoStock(
                                        inventario.getProductos());
                                break;

                            default:
                                System.out.println("Opcion invalida");
                        }

                        break;

                    case 99:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opcion invalida.");
                }

            } catch (InputMismatchException e){

                System.out.println("⚠ Entrada invalida. Intente nuevamente.");
                scan.nextLine();

            } catch (Exception e){

                System.out.println("⚠ Error controlado: "
                        + e.getMessage());
            }
        }

        scan.close();
    }


}
