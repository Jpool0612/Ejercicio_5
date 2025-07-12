/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controladores;

import java.util.ArrayList;

/**
 *
 * @author Jean Pool
 */
public class Contacto {
    
    private String Nombre;
    private int Telefono;
    private String Correo;
    private ArrayList<Contacto> contactos; //Arreglo Dicanimco

    public Contacto() {
        setNombre(Nombre);
        setTelefono(Telefono);
        setCorreo(Correo);
        this.contactos = new ArrayList<>() ;
    }
    
    //Registrar el Contacto
    public void registrarContacto(Contacto c){
        contactos.add(c);   

    }
    
    //Eliminar el contacto
    public void eliminarContacto (String Nombre){

        for(int i = 0; i < contactos.size(); i++){
            
            if( contactos.get(i).getNombre().equalsIgnoreCase(Nombre)){
                contactos.remove(i);
                break;
            }
            
    
    }
      
    }
    
    
    

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getTelefono() {
        return Telefono;
    }

    public void setTelefono(int Telefono) {
        this.Telefono = Telefono;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }
}
