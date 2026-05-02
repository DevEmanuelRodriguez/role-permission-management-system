
package com.mycompany.loginusario.logica;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Entity;
/*import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;*/
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;


@Entity
public class User implements Serializable {
    @Id
   // @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id;
    @Basic
    private String name;
    private String password;
    
    @ManyToOne
    @JoinColumn(name="fk_rol")//Debemos poner el nombre la columna donde se unira con el Id de rol 
    private Rol unRol;
   
    public User() {
    }

    public User(int id, String name, String password, Rol unRol) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.unRol = unRol;
    }

    public Rol getUnRol() {
        return unRol;
    }

    public void setUnRol(Rol unRol) {
        this.unRol = unRol;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{" + "id=" + id + ", name=" + name + ", password=" + password + ", unRol=" + unRol + '}';
    }

   
    
   
    
}
