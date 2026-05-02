
package com.mycompany.loginusario.persistencia;

import com.mycompany.loginusario.logica.Rol;
import com.mycompany.loginusario.logica.User;
import com.mycompany.loginusario.persistencia.exceptions.NonexistentEntityException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ControladoraPersistencia {
    UserJpaController userJpa = new UserJpaController();
    RolJpaController rolJpa = new RolJpaController();

    public List<User> traerUsuarios() {
         List<User> listaUsuario=userJpa.findUserEntities();
         return listaUsuario;
    }

    public List<Rol> traerRoles() {
        return rolJpa.findRolEntities();       

    }

    public void crearUsuario(User usu) {
        userJpa.create(usu);
    }

    public void borrarUsurio(int id_usuario) {
        try {
            userJpa.destroy(id_usuario);
        } catch (NonexistentEntityException ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public User traerUser(int id_usuario) {
        return userJpa.findUser(id_usuario);
    }

    public void editarUsuario(User usu) {
        try {
            userJpa.edit(usu);
        } catch (Exception ex) {
            Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
        
}
