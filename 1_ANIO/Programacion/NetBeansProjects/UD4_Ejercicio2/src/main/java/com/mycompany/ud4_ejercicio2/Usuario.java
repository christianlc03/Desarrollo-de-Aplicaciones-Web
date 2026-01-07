/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio2;

/**
 *
 * @author Usuario25
 */
public class Usuario {
    //VARIABLES
    private String nombre, password;
    private Cliente cliente;
    
    //METODOS
    public Usuario(String nombre, String pass, Cliente cli){
        if(cli == null){
            System.out.println("Error: este usuario NO tiene un cliente asociado");
            this.nombre = "error";
            this.password = "error";
        }else{
            this.nombre = nombre;
            this.password = pass;
            this.cliente = cli; 
        }
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    
    
}
