
package com.mycompany.loginusario.logica;

import com.mycompany.loginusario.persistencia.ControladoraPersistencia;
import java.util.List;

public class ControladoraLogica {
    ControladoraPersistencia controlPersis =null;
    public ControladoraLogica() {
         controlPersis = new ControladoraPersistencia();
    }
      
    public User validarUsuario(String usuario, String contrasenia) {
        User usr = null;
        //String msj= "";
        List<User>listadoUsuarios = controlPersis.traerUsuarios();
        for (User usu : listadoUsuarios) {
           // System.out.println("Usuario:"+usu.getName());
            
            if(usu.getName().equals(usuario))
                if(usu.getPassword().equals(contrasenia)){
                    
                    //System.out.println("Usuario dentro de if:"+usu.getName());
                //return msj="Usuario y contraseña correctos. bienvenido/a";
                usr=usu;
                return usr;
                }
                else{
               //return  msj="Contraseña incorrecta";
               
                return usr;
            }
            else{
              // msj="Usuario incorrecto";
             
                 usr=null;            
            }
        }
       // return msj;//return del utlimo else
       
                return usr;
    }  
    public List<User> traerUsuarios() {
       return controlPersis.traerUsuarios();
    }

    public List<Rol> traerRoles() {
        return controlPersis.traerRoles();
        
    }

    public void crearUsuario(String usuario, String contra, String rolRecibido) {
        //Creamos un objeto Usuario para poder caragarle los datos 
        User usu = new User();
        usu.setName(usuario);
        usu.setPassword(contra);
        
        
        //Para el rol debemos buscar con un objeto  ROL 
        Rol rolEncontrado = new Rol();
        rolEncontrado= this.traerRol(rolRecibido);
        if (rolEncontrado!=null) {
            usu.setUnRol(rolEncontrado);
        }     
        int id = this.buscarUltimaIdUsuarios();
        usu.setId((id+1));
        controlPersis.crearUsuario(usu);
    }

    private Rol traerRol(String rolRecibido) {
        List <Rol> listaRoles =controlPersis.traerRoles();
        //EN LA CONTROLADORA DE LOGICA SE DEBE PONER SIEMPRE TODO LO RELACIONADO A LA LOGICA
        for (Rol rol : listaRoles) {
            if (rol.getNombreRol().equals(rolRecibido)) {
                return rol;
            }
        }
        return null;
    }

    private int buscarUltimaIdUsuarios() {
        List<User> listaUsuarios = this.traerUsuarios();
        User usu = listaUsuarios.get(listaUsuarios.size()-1);
        return usu.getId();
         
    }

    public void borrarUsuario(int id_usuario) {
        
        controlPersis.borrarUsurio(id_usuario);
    }

    public User traerUser(int id_usuario) {
        return controlPersis.traerUser(id_usuario);

    }

    public void editarUsuario(User usu, String usuario, String contra, String rolRecibido) {
        usu.setName(usuario);
        usu.setPassword(contra);
        //buscar el rol en base al nombre
        //Para el rol debemos buscar con un objeto  ROL 
        Rol rolEncontrado = new Rol();
        rolEncontrado= this.traerRol(rolRecibido);
        if (rolEncontrado!=null) {
            usu.setUnRol(rolEncontrado);
        } 
        
        controlPersis.editarUsuario(usu);
        
    }
}
