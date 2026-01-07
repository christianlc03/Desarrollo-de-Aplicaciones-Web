/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u1.e2.bombilla;

/**
 *
 * @author Usuario25
 */
public class PruebaBombillaCondicional2 {
    public static void main(String[] args) {
        BombillaCondicional bc = new BombillaCondicional();
        
        //Encendemos y apagamos el objeto bc 10 veces hasta que se funda
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        bc.encender();
        bc.apagar();
        
        //Cuando se funda se apaga y se enciende otra vez y se nos debe mostrar los mensajes de advertencia
        bc.apagar();
        bc.encender();
        
        //Mostrar el texto
        System.out.println("La bombilla se ha encendido " + bc.getNumVecesEncendida() + " veces");
        
        //Se llama al metodo imprimeEstado.
        bc.imprimeEstado();
    }
}
