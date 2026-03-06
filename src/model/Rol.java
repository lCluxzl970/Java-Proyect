package model;

import java.util.Set;

public enum Rol {

    JEFE(Set.of(Permiso.values())),

    JEFE_ALMACEN(Set.of(
            Permiso.GESTIONAR_INVENTARIO,
            Permiso.VER_INVENTARIO
    )),

    VENDEDOR_CAJA(Set.of(
            Permiso.REGISTRAR_INGRESO,
            Permiso.VER_INVENTARIO
    )),

    CONTADOR(Set.of(
            Permiso.VER_DASHBOARD,
            Permiso.REGISTRAR_INGRESO,
            Permiso.REGISTRAR_GASTO,
            Permiso.VER_HISTORIAL
    ));

    private final Set<Permiso> permisos;

    Rol(Set<Permiso> permisos){
        this.permisos = permisos;
    }

    public boolean tienePermiso(Permiso permiso){
        return permisos.contains(permiso);
    }
}