/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.u1.e2.bombilla;

/**
 *
 * @author Usuario25
 */
public class PruebaBombillaCondicional {
    public static void main(String[] args) {
        BombillaCondicional bc = new BombillaCondicional();
        
        bc.setMarca("Philips");
        bc.setPotencia(100);
        
        bc.encender();
        bc.apagar();
        bc.apagar();
        
        bc.encender();
        bc.encender();
        
        bc.apagar();
        bc.imprimeEstado();
        System.out.println("La bombilla se ha encendido " + bc.getNumVecesEncendida() + " veces.");
    }
}
