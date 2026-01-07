/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio2;

/**
 *
 * @author Usuario25
 */
public class Cliente {
    
    //VARIABLES
    private String nombre, dni, direccionPostal, email;
    private Usuario usuario;
    
    //METODOS
    public Cliente (String nombre, String dni, Usuario usu){
        if(usu == null){
            System.out.println("Advertencia: cliente creado sin usuario asociado");
        }
        this.nombre = nombre;
        this.dni = dni;    
        this.usuario = usu;
        
    }
    
    public Cliente(String nombre, String dni){
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getDireccionPostal() {
        return direccionPostal;
    }

    public void setDireccionPostal(String direccionPostal) {
        this.direccionPostal = direccionPostal;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
    
    
}
