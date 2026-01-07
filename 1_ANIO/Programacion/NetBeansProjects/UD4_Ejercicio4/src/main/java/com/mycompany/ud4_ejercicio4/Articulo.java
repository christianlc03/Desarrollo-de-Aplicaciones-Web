/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio4;

/**
 *
 * @author Usuario25
 */
public class Articulo {
    //VARIABLES
    private int codigo;
    private String nombre;
    private Dinero precio;
    
    //METODOS

    public Articulo(int codigo, String nombre, Dinero precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Dinero getPrecio() {
        return precio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(Dinero precio) {
        this.precio = precio;
    }
    
    public String toString(){
        return "Articulo: " + codigo + " / " + nombre + " / " + precio;
    }
}
