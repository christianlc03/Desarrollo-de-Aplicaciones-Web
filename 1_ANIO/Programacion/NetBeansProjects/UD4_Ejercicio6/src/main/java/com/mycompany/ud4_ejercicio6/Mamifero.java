/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio6;

/**
 *
 * @author Usuario25
 */
public class Mamifero {
    //VARIABLES
    
    private String nombre;
    private int anioNacimiento;
    
    //METODOS

    public void haceRuido(){
        System.out.println("No se que ruido hago. Puedo ser muchas cosas");
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getAnioNacimiento() {
        return anioNacimiento;
    }

    public void setAnioNacimiento(int anioNacimiento) {
        this.anioNacimiento = anioNacimiento;
    }
    
    
}
