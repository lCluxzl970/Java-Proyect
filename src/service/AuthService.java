package service;

import model.Usuario;
import model.Rol;

import java.util.ArrayList;

public class AuthService {

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private Usuario usuarioActivo;

    public AuthService(){

        usuarios.add(new Usuario("jefe","1234",Rol.JEFE));
        usuarios.add(new Usuario("almacen","1234",Rol.JEFE_ALMACEN));
        usuarios.add(new Usuario("caja","1234",Rol.VENDEDOR_CAJA));
        usuarios.add(new Usuario("contador","1234",Rol.CONTADOR));
    }

    public boolean login(String username, String password){

        for(Usuario u : usuarios){
            if(u.getUsername().equals(username)
                    && u.getPassword().equals(password)){

                usuarioActivo = u;
                return true;
            }
        }
        return false;
    }

    public Usuario getUsuarioActivo(){
        return usuarioActivo;
    }
}