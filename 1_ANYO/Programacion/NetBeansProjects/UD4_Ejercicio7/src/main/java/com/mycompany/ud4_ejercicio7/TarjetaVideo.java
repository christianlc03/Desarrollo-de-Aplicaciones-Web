/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ud4_ejercicio7;

/**
 *
 * @author Usuario25
 */
public class TarjetaVideo extends Dispositivos {
    
    //VARIABLES
    
    private int numOperTexto, numOperEntero;

    //METODOS
    
    public void muestra(int elem) {
        numOperEntero++;
        System.out.println(elem);
    }

    public void muestra(String texto) {
        numOperTexto++;
        System.out.println(texto);
    }

    @Override
    public void encender() {
        super.encender();
        numOperTexto = 0;
        numOperEntero = 0;
    }
}
